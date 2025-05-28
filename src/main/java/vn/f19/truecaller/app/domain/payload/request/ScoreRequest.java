package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.OtpStep;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreRequest {
    @NotNull(message = "Phone cannot be null")
    private String phone;
    
    @NotNull(message = "Step cannot be null")
    private OtpStep step;
    
    private Integer retryCount = 0;

    @NotNull(message = "Transaction ID cannot be null")
    private String transactionId;
} 