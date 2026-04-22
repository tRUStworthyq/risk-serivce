package ru.sber.riskservice.entity;

import jakarta.persistence.*;
import lombok.*;
import ru.sber.riskservice.entity.converter.CreditHistoryConverter;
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

    @Convert(converter = CreditHistoryConverter.class)
    @Column(name = "credit_history")
    private CreditHistory creditHistory;
}
