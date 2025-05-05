package vn.f19.truecaller.app.controller.v1;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.fw.web.rest.base.ResponseDto;
import vn.f19.truecaller.app.domain.payload.request.ScoreProviderReqDto;
import vn.f19.truecaller.app.service.ScoreService;

@RestController
@RequestMapping("/v1/external/scores")
@RequiredArgsConstructor
public class ScoreCallbackController {

    private final ScoreService service;

    @PostMapping
    public ResponseEntity<ResponseDto> receiveScore(@Valid @RequestBody ScoreProviderReqDto dto) {
        return ResponseEntity.ok(service.receiveScore(dto));
    }
}