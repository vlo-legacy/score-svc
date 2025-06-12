package vn.f19.vlo.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.vlo.app.common.enums.OtpMethod;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OtpDto {
    private String transactionId;
    private OtpMethod otpMethod;
}
