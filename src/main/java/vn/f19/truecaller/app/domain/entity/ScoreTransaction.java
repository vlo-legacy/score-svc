package vn.f19.truecaller.app.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import vn.f19.truecaller.app.common.enums.ScoreTransactionStatus;

import java.util.UUID;

@Setter
@Getter
@Table(name = "score_transactions")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ScoreTransaction extends Audit {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "phone", nullable = false, updatable = false, length = 12)
    private String phone;

    @Column(name = "full_name", nullable = false, updatable = false)
    private String fullName;

    private Double score;
    private Integer level;

    @Column(nullable = false, updatable = false)
    private String transactionId;

    @Column(nullable = false, updatable = false)
    private ScoreTransactionStatus status = ScoreTransactionStatus.QUEUE;
}