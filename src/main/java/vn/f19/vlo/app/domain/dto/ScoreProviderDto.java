package vn.f19.vlo.app.domain.dto;

import lombok.Builder;
import lombok.Data;
import vn.f19.vlo.app.common.enums.OtpMethod;
import vn.f19.vlo.app.domain.payload.request.PhoneRequest;

@Data
@Builder
public class ScoreProviderDto extends PhoneRequest {
    private String transactionId;
    private OtpMethod otpMethod;
}
