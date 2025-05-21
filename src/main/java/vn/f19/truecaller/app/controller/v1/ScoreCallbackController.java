package vn.f19.truecaller.app.controller.v1;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.app.domain.payload.request.ScoreProviderRequest;
import vn.f19.truecaller.app.service.ScoreService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

@Slf4j
@RestController
@RequestMapping("/v1/external/scores")
@RequiredArgsConstructor
public class ScoreCallbackController {

    private final ScoreService service;

    @PostMapping
    public BaseResponse<?> receiveScore(@Valid @RequestBody ScoreProviderRequest request) {
        log.info("Request POST /v1/external/scores: {}", request);
        var response = service.receiveScore(request);
        log.info("Response POST /v1/external/scores: {}", response);
        return BaseResponse.ok(response);
    }
}