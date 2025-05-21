package vn.f19.truecaller.app.client.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import vn.f19.truecaller.app.domain.dto.ActionLogDto;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    @Value("${kafka.topic.action-log:True-Action-Log}")
    private String actionLogTopic;

    public void sendActionLog(ActionLogDto dto) {
        String message = null;
        try {
            message = objectMapper.writeValueAsString(dto);
        } catch (JsonProcessingException e) {
            log.error(e.getMessage(), e);
        }
        kafkaTemplate.send(actionLogTopic, dto.getUserId(), message);
    }
}

