package vn.f19.truecaller.app.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.client.scoreprovider.ScoreProviderService;
import vn.f19.truecaller.app.common.enums.OtpMethod;
import vn.f19.truecaller.app.common.enums.OtpStep;
import vn.f19.truecaller.app.common.enums.ScoreTransactionStatus;
import vn.f19.truecaller.app.domain.dto.ScoreEvent;
import vn.f19.truecaller.app.domain.entity.ScoreTransaction;
import vn.f19.truecaller.app.domain.event.OtpRequiredEvent;
import vn.f19.truecaller.app.domain.event.ScoreCalculatedEvent;
import vn.f19.truecaller.app.domain.payload.request.PhoneRequest;
import vn.f19.truecaller.app.domain.payload.request.ScoreProviderRequest;
import vn.f19.truecaller.app.repository.ScoreTransactionRepository;
import vn.f19.truecaller.fw.config.RabbitMQConfig;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.fw.web.rest.error.NotFoundException;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ScoreService {

    private final ScoreTransactionRepository transactionRepository;
    private final ScoreProviderService scoreProviderService;
    private final ScoreCalculationApplicationService scoreCalculationService;
    private final AmqpTemplate amqpTemplate;

    @Transactional
    public BaseResponse<Boolean> getScore(PhoneRequest phoneReqDto, OtpStep step, Integer retryCount) {
        String phone = phoneReqDto.getPhone();
        String transactionId = UUID.randomUUID().toString();
        if (retryCount == null) {
            retryCount = 0;
        }

        // Create transaction
        ScoreTransaction scoreTransaction = new ScoreTransaction();
        scoreTransaction.setPhone(phone);
        scoreTransaction.setTransactionId(transactionId);
        transactionRepository.save(scoreTransaction);

        // Send score calculation request
        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.SCORE_ROUTING_KEY,
                new ScoreEvent(phone, transactionId, step, retryCount));

        // Create OTP required event
        OtpRequiredEvent otpEvent = new OtpRequiredEvent(
                phone,
                null,
                transactionId,
                step,
                null, // OTP method will be determined after score calculation
                retryCount
        );
        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.USER_OTP_CREATE, otpEvent);

        return BaseResponse.ok(true);
    }

    public void sendReqScore(ScoreEvent event) throws InterruptedException {
        ScoreTransaction scoreTransaction = transactionRepository.findByTransactionId(event.getTransactionId())
                .orElseThrow(() -> new NotFoundException("Transaction not found"));

        scoreTransaction.setStatus(ScoreTransactionStatus.SENT);
        transactionRepository.save(scoreTransaction);

        Thread.sleep(1000);
        new Thread(() -> scoreProviderService.getScore(event)).start();
    }

    public String receiveScore(ScoreProviderRequest dto) {
        ScoreTransaction scoreTransaction = transactionRepository.findByTransactionId(dto.getTransactionId())
                .orElseThrow(() -> new NotFoundException("Transaction not found"));

        // Calculate score and get spam level
        ScoreCalculatedEvent scoreEvent = scoreCalculationService.calculateScore(dto.getPhone(), dto.getScore());

        // Update transaction
        scoreTransaction.setScore(dto.getScore());
        scoreTransaction.setLevel(dto.getLevel());
        scoreTransaction.setStatus(ScoreTransactionStatus.RECEIVED);
        transactionRepository.save(scoreTransaction);

        // Send OTP required event with updated information
        OtpRequiredEvent otpEvent = new OtpRequiredEvent(
                dto.getPhone(),
                null,
                dto.getTransactionId(),
                null,
                scoreEvent.getSpamLevel().getOtpMethod(),
                0
        );
        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.USER_OTP_SEND, otpEvent);

        return "OK";
    }
}
