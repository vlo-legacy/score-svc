package vn.f19.truecaller.app.controller.v1;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.app.common.enums.OtpStep;
import vn.f19.truecaller.fw.web.rest.base.ResponseDto;
import vn.f19.truecaller.app.domain.payload.request.PhoneReqDto;
import vn.f19.truecaller.app.service.ScoreService;

@RestController
@RequestMapping("/v1/scores")
@RequiredArgsConstructor
@Validated
public class ScoreController {

    private final ScoreService service;

    @GetMapping
    public ResponseEntity<ResponseDto> getScore(@RequestParam
                                                @NotBlank(message = "Số điện thoại không được để trống")
                                                @Size(max = 12, message = "Số điện thoại không được dài quá 12 ký tự")
                                                @Pattern(
                                                        regexp = "^(0|\\+84)(3[2-9]|5[6|8|9]|7[0|6-9]|8[1-6|8|9]|9[0-9])\\d{7}$",
                                                        message = "Số điện thoại không hợp lệ"
                                                ) String phone,
                                                @RequestParam(required = false)
                                                @Size(max = 200, message = "Họ tên không được dài quá 200 ký tự") String fullName,
                                                @RequestParam OtpStep step,
                                                @RequestParam Integer retryCount
                                                ) {
        return ResponseEntity.ok(service.getScore(new PhoneReqDto(phone, fullName), step, retryCount));
    }
}