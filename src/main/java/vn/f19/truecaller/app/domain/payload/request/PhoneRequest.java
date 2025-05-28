package vn.f19.truecaller.app.domain.payload.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.contraints.phonenumber.PhoneNumberConstraint;
import vn.f19.truecaller.app.common.enums.OtpStep;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhoneRequest {

    @PhoneNumberConstraint
    private String phone;

    private String fullName;

    private String transactionId;

    private OtpStep step;
}
