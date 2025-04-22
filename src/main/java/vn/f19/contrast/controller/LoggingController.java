package vn.f19.contrast.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.contrast.dto.ResponseDto;

@RestController
@RequestMapping("/v1/logging")
public class LoggingController {

    @GetMapping
    public ResponseEntity<ResponseDto> search() {
        return ResponseEntity.ok().build();
    }
}