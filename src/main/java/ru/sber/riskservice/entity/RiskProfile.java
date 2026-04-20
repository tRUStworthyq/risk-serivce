package ru.sber.riskservice.entity;

import jakarta.persistence.*;
import lombok.*;
import ru.sber.riskservice.entity.enums.CreditHistory;

@Entity
@Table(name = "risk_profile")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RiskProfile {

    @Id
    private String inn;

    @Enumerated(EnumType.STRING)
    @Column(name = "credit_history")
    private CreditHistory creditHistory;
}
