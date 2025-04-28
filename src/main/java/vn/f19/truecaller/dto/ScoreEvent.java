package vn.f19.truecaller.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreEvent {
    private String phone;
    private String fullName;
    private String transactionId;
}
