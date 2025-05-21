package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import vn.f19.truecaller.app.common.contraints.phonenumber.PhoneNumberConstraint;
import vn.f19.truecaller.app.common.enums.OtpStep;

@Data
public class OtpCheckRequest {
    @NotNull
    @PhoneNumberConstraint
    private String phone;

    @NotNull
    private OtpStep step;

    @NotNull
    private Integer retryCount;
}
