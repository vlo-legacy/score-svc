package vn.f19.truecaller.dto;

import lombok.Builder;
import lombok.Data;
import vn.f19.truecaller.constant.OtpMethod;
import vn.f19.truecaller.dto.req.PhoneReqDto;

@Data
@Builder
public class ScoreProviderDto extends PhoneReqDto {
    private String transactionId;
    private OtpMethod otpMethod;
}
