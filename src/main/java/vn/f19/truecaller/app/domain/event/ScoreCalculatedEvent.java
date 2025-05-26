package vn.f19.truecaller.app.domain.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.SpamLevel;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScoreCalculatedEvent {
    private String phone;
    private String fullName;
    private String transactionId;
    private double score;
    private SpamLevel spamLevel;
} 