package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.OtpStep;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtpEvent {
    private String phone;
    private OtpStep step;
    private String otpMethod;
    private Integer retryCount;
    private String transactionId;
}
