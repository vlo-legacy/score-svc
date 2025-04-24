package vn.f19.truecaller.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.config.RabbitMQConfig;
import vn.f19.truecaller.constant.OtpMethod;
import vn.f19.truecaller.constant.OtpStep;
import vn.f19.truecaller.constant.SpamLevel;
import vn.f19.truecaller.dto.OtpEvent;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.entity.Score;
import vn.f19.truecaller.repository.ScoreRepository;

import java.util.Arrays;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ScoreService {

    private final ScoreRepository repository;
    private final AmqpTemplate amqpTemplate;

    @Transactional
    public ResponseDto getScore(String phone, OtpStep step, Integer retryCount) {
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
        Score saveScore = score.orElse(new Score(phone));
        double calScore = saveScore.getScore() - (retryCount * 20);
        saveScore.setScore(calScore);
        saveScore.setLevel(Arrays.stream(SpamLevel.values())
                .filter(el -> el.getMinScore() > calScore)
                .findFirst()
                .orElse(SpamLevel.NORMAL).getLevel());
        repository.save(saveScore);
        amqpTemplate.convertAndSend(RabbitMQConfig.EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY,
                new OtpEvent(phone, requiredOtpMethod, retryCount));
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
}
