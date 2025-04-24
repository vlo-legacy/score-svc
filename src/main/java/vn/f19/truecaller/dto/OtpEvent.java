package vn.f19.truecaller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.constant.OtpMethod;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtpEvent {
    private String phone;
    private OtpMethod otpMethod;
    private Integer retryCount;
}
