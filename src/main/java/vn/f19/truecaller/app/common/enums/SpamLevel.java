package vn.f19.truecaller.app.common.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum SpamLevel {

    NORMAL(0, OtpMethod.SMS, 70), MID(1, OtpMethod.VOICE, 40), HIGH(2, OtpMethod.USER_SEND_SMS, 0);

    private final int level;
    private final OtpMethod otpMethod;
    private final int minScore;

}
