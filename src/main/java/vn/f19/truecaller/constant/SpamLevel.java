package vn.f19.truecaller.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SpamLevel {

    NORMAL(0, OtpMethod.SMS), MID(1, OtpMethod.VOICE), HIGH(2, OtpMethod.USER_SEND_SMS);

    private final int level;
    private final OtpMethod otpMethod;

}
