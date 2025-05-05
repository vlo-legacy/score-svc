package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtpEvent {
    private String phone;
    private String otpMethod;
    private Integer retryCount;
}
