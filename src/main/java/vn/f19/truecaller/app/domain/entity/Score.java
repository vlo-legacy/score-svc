package vn.f19.truecaller.app.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Setter
@Getter
@Table(name = "scores")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Score extends Audit {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(columnDefinition = "UUID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "phone", nullable = false, updatable = false, length = 12)
    private String phone;

    private double score = 100;
    private int level = 0;

    public Score(String phone) {
        this.phone = phone;
    }
}