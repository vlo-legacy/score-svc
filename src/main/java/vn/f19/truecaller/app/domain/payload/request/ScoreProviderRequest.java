package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ScoreProviderRequest extends PhoneRequest {

    @NotBlank(message = "Mã giao dịch không được để trống")
    private String transactionId;

    private Double score;

    private Integer level;
}
