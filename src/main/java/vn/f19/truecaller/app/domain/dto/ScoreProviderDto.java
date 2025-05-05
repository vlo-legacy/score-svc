package vn.f19.truecaller.app.domain.dto;

import lombok.Builder;
import lombok.Data;
import vn.f19.truecaller.app.common.enums.OtpMethod;
import vn.f19.truecaller.app.domain.payload.request.PhoneReqDto;

@Data
@Builder
public class ScoreProviderDto extends PhoneReqDto {
    private String transactionId;
    private OtpMethod otpMethod;
}
