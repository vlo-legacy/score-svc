package vn.f19.truecaller.service;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.config.RabbitMQConfig;
import vn.f19.truecaller.constant.OtpMethod;
import vn.f19.truecaller.dto.OtpEvent;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.dto.req.PhoneReqDto;
import vn.f19.truecaller.entity.Score;
import vn.f19.truecaller.repository.ScoreRepository;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScoreService {

    private final ScoreRepository repository;
    private final AmqpTemplate amqpTemplate;

    @Transactional
    public ResponseDto getScore(@Valid PhoneReqDto dto) {
        Optional<Score> score = repository.findByPhone(dto.getPhone());
        OtpMethod requiredOtpMethod = score.map(Score::getOtpMethod)
                .orElse(OtpMethod.SMS);
        if (score.isEmpty()) {
            Score newScore = new Score(dto.getPhone(), requiredOtpMethod);
            repository.save(newScore);
        }
        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY,
                new OtpEvent(dto.getPhone(), requiredOtpMethod));
        return new ResponseDto(requiredOtpMethod);
    }
}
