package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.OtpStep;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreEvent {
    private String phone;
    private String transactionId;
    private OtpStep step;
    private Integer retryCount = 0;
}
