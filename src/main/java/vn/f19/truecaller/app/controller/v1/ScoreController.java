package vn.f19.truecaller.app.controller.v1;

import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.common.contraints.phonenumber.PhoneNumberConstraint;
import vn.f19.truecaller.app.common.enums.OtpStep;
import vn.f19.truecaller.app.domain.payload.request.OtpCheckRequest;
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
    public BaseResponse<?> getScore(@RequestParam @PhoneNumberConstraint String phone,
                                    @RequestParam(required = false)
                                    @Size(max = 200, message = "Họ tên không được dài quá 200 ký tự") String fullName,
                                    @RequestParam OtpStep step,
                                    @RequestParam Integer retryCount
    ) {
        return BaseResponse.ok(service.getScore(new PhoneRequest(phone, fullName), step, retryCount));
    }

    @GetMapping("/otp-check")
    public BaseResponse<?> checkOtp(@Validated @ModelAttribute OtpCheckRequest request) {
        log.info("Request POST /scores/otp-check: {}", request);
        var response = service.checkOtp(request);
        log.info("Response POST /scores/otp-check: {}", response);
        return BaseResponse.ok(response);

    }
}