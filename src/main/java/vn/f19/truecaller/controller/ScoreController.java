package vn.f19.truecaller.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.dto.ResponseDto;
import vn.f19.truecaller.dto.req.PhoneReqDto;
import vn.f19.truecaller.service.ScoreService;

@RestController
@RequestMapping("/v1/scores")
@RequiredArgsConstructor
public class ScoreController {

    private final ScoreService service;

    @GetMapping
    public ResponseEntity<ResponseDto> getScore(@Valid @RequestBody PhoneReqDto dto) {
        return ResponseEntity.ok(service.getScore(dto));
    }
}