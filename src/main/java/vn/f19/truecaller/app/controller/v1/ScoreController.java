package vn.f19.truecaller.app.controller.v1;

import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.app.common.contraints.phonenumber.PhoneNumberConstraint;
import vn.f19.truecaller.app.common.enums.OtpStep;
import vn.f19.truecaller.app.domain.dto.ScoreDto;
import vn.f19.truecaller.app.domain.payload.request.PhoneRequest;
import vn.f19.truecaller.app.service.ScoreService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

@Slf4j
@RestController
@RequestMapping("/v1/scores")
@RequiredArgsConstructor
@Validated
public class ScoreController {

    private final ScoreService service;

    @GetMapping
    public BaseResponse<?> getScore(@RequestParam
                                    @PhoneNumberConstraint String phone,
                                    @RequestParam(required = false)
                                    @Size(max = 200) String fullName,
                                    @RequestParam OtpStep step,
                                    @RequestParam Integer retryCount
    ) {
        ScoreDto scoreDto = new ScoreDto(new PhoneRequest(phone, fullName), step, retryCount);
        log.info("Request POST /scores: {}", scoreDto);
        var response = service.getScore(scoreDto);
        log.info("Response POST /scores: {}", response);
        return BaseResponse.ok(response);
    }
}