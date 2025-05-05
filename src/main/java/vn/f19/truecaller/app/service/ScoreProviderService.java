package vn.f19.truecaller.app.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import vn.f19.truecaller.fw.web.rest.base.ResponseDto;
import vn.f19.truecaller.app.domain.dto.ScoreEvent;

@Slf4j
@Service
public class ScoreProviderService {

    //    @Qualifier("scoreServiceClient")
    private final WebClient webClient;

    public ScoreProviderService(WebClient webClient) {
        this.webClient = webClient;
    }

    public void getScore(ScoreEvent scoreEvent) {
        webClient.post()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/external/scores")
                        .build()
                )
                .bodyValue(scoreEvent)
                .retrieve()
                .bodyToMono(ResponseDto.class)
                .block();
    }
}