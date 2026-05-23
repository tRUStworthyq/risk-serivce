package ru.sber.riskservice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Subselect;
import org.hibernate.annotations.Synchronize;
import ru.sber.riskservice.entity.converter.CreditHistoryConverter;
import ru.sber.riskservice.entity.enums.CreditHistory;

@Entity
@Immutable
@Subselect("SELECT inn, credit_history FROM vw_risk_profile")
@Synchronize("risk_profile")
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