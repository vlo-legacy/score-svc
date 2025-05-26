package vn.f19.truecaller.app.domain.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.OtpMethod;
import vn.f19.truecaller.app.common.enums.OtpStep;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OtpRequiredEvent {
    private String phone;
    private String fullName;
    private String transactionId;
    private OtpStep step;
    private OtpMethod otpMethod;
    private Integer retryCount = 0;
} 