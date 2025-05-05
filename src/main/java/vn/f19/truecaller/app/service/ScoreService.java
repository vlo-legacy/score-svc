package vn.f19.truecaller.app.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.client.RabbitMQConfig;
import vn.f19.truecaller.app.common.enums.OtpMethod;
import vn.f19.truecaller.app.common.enums.OtpStep;
import vn.f19.truecaller.app.common.enums.ScoreTransactionStatus;
import vn.f19.truecaller.app.common.enums.SpamLevel;
import vn.f19.truecaller.app.domain.dto.OtpEvent;
import vn.f19.truecaller.fw.web.rest.base.ResponseDto;
import vn.f19.truecaller.app.domain.dto.ScoreEvent;
import vn.f19.truecaller.app.domain.payload.request.PhoneReqDto;
import vn.f19.truecaller.app.domain.payload.request.ScoreProviderReqDto;
import vn.f19.truecaller.app.domain.entity.Score;
import vn.f19.truecaller.app.domain.entity.ScoreTransaction;
import vn.f19.truecaller.fw.web.rest.errors.ResourceNotFoundException;
import vn.f19.truecaller.app.repository.ScoreRepository;
import vn.f19.truecaller.app.repository.ScoreTransactionRepository;

import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ScoreService {

    private final ScoreRepository repository;
    private final ScoreTransactionRepository transactionRepository;
    private final ScoreProviderService scoreProviderService;
    private final AmqpTemplate amqpTemplate;

    @Transactional
    public ResponseDto getScore(PhoneReqDto phoneReqDto, OtpStep step, Integer retryCount) {
        String phone = phoneReqDto.getPhone();
        String fullName = phoneReqDto.getFullName();
        String transactionId = UUID.randomUUID().toString();

        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.SCORE_ROUTING_KEY,
                new ScoreEvent(phone, fullName, transactionId));

        Optional<Score> score = repository.findByPhone(phone);
        OtpMethod requiredOtpMethod = score.map(e ->
                        Arrays.stream(SpamLevel.values())
                                .filter(el -> el.getLevel() == e.getLevel())
                                .findFirst()
                                .orElse(SpamLevel.NORMAL)
                                .getOtpMethod())
                .orElse(this.getDefaultOtpMethod(phone));
        if (retryCount > 2) {
            requiredOtpMethod = OtpMethod.USER_SEND_SMS;
        }

        ScoreTransaction scoreTransaction = new ScoreTransaction();
        scoreTransaction.setPhone(phone);
        scoreTransaction.setFullName(fullName);
        scoreTransaction.setTransactionId(transactionId);
        transactionRepository.save(scoreTransaction);

//        Score saveScore = score.orElse(new Score(phone));
//        double calScore = saveScore.getScore() - (retryCount * 20);
//        saveScore.setScore(calScore);
//        saveScore.setLevel(Arrays.stream(SpamLevel.values())
//                .filter(el -> el.getMinScore() > calScore)
//                .findFirst()
//                .orElse(SpamLevel.NORMAL).getLevel());
//        repository.save(saveScore);

//        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY,
//                new OtpEvent(phone, requiredOtpMethod, retryCount));
        return new ResponseDto(requiredOtpMethod);
    }

    private OtpMethod getDefaultOtpMethod(String phone) {
        // TODO update logic, fake to test
        if (StringUtils.isNotBlank(phone)) {
            if (phone.endsWith("49")) {
                return OtpMethod.VOICE;
            } else if (phone.endsWith("53")) {
                return OtpMethod.USER_SEND_SMS;
            }
        }
        return OtpMethod.SMS;
    }

    public void sendReqScore(ScoreEvent event) throws InterruptedException {
        ScoreTransaction scoreTransaction = transactionRepository.findByTransactionId(event.getTransactionId()).orElse(null);
        if (scoreTransaction != null) {
            scoreTransaction.setStatus(ScoreTransactionStatus.SENT);
            transactionRepository.save(scoreTransaction);
        }
        Thread.sleep(1000);
        new Thread(() -> scoreProviderService.getScore(event)).start();
    }

    public ResponseDto receiveScore(ScoreProviderReqDto dto) {
        ScoreTransaction scoreTransaction = transactionRepository.findByTransactionId(dto.getTransactionId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy transactionId!"));
//        if (!ScoreTransactionStatus.RECEIVED.equals(scoreTransaction.getStatus())) {
        scoreTransaction.setScore(dto.getScore());
        scoreTransaction.setLevel(dto.getLevel());
        scoreTransaction.setStatus(ScoreTransactionStatus.RECEIVED);
        transactionRepository.save(scoreTransaction);

        Optional<Score> score = repository.findByPhone(dto.getPhone());
        OtpMethod requiredOtpMethod = score.map(e ->
                        Arrays.stream(SpamLevel.values())
                                .filter(el -> el.getLevel() == e.getLevel())
                                .findFirst()
                                .orElse(SpamLevel.NORMAL)
                                .getOtpMethod())
                .orElse(this.getDefaultOtpMethod(dto.getPhone()));

        Score saveScore = score.orElse(new Score(dto.getPhone()));
        double calScore = saveScore.getScore() - (0);
        saveScore.setScore(calScore);
        saveScore.setLevel(Arrays.stream(SpamLevel.values())
                .filter(el -> el.getMinScore() > calScore)
                .findFirst()
                .orElse(SpamLevel.NORMAL).getLevel());
        repository.save(saveScore);

        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.OTP_ROUTING_KEY,
                new OtpEvent(dto.getPhone(), requiredOtpMethod.name(), 0));
//        }
        return new ResponseDto("OK");
    }
}
