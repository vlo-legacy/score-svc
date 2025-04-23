package vn.f19.truecaller.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;
import vn.f19.truecaller.constant.OtpMethod;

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

    private OtpMethod otpMethod;

    public Score(String phone, OtpMethod requiredOtpMethod) {
        this.phone = phone;
        this.otpMethod = requiredOtpMethod;
    }
}