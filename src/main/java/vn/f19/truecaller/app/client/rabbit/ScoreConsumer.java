package vn.f19.truecaller.app.client.rabbit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import vn.f19.truecaller.fw.config.RabbitMQConfig;
import vn.f19.truecaller.app.domain.dto.ScoreEvent;
import vn.f19.truecaller.app.service.ScoreService;

@Slf4j
@Component
@RequiredArgsConstructor
public class ScoreConsumer {

    private final ScoreService service;

    @RabbitListener(queues = RabbitMQConfig.SCORE_QUEUE)
    public void handleScoreEvent(ScoreEvent event) {
        log.info("Received score event: {}", event);
        try {
            service.sendReqScore(event);
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

}
