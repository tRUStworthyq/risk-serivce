package ru.sber.riskservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.sber.riskservice.entity.RiskProfile;

@Repository
public interface CreditHistoryRepository extends JpaRepository<RiskProfile, String> {
}
