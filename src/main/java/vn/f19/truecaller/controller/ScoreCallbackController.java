package vn.f19.truecaller.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.dto.req.ScoreProviderReqDto;
import vn.f19.truecaller.service.ScoreService;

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