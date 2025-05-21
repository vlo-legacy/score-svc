package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.contraints.phonenumber.PhoneNumberConstraint;
import vn.f19.truecaller.app.common.enums.OtpStep;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OtpCheckRequest extends PhoneRequest {

    @NotNull
    private OtpStep step;

    @NotNull
    private Integer retryCount;
}
