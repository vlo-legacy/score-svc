package vn.f19.truecaller.dto.req;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import vn.f19.truecaller.constant.OtpMethod;

@Data
@Builder
public class ScoreProviderReqDto extends PhoneReqDto {

    @NotBlank(message = "Mã giao dịch không được để trống")
    private String transactionId;

    private Double score;

    private Integer level;
}
