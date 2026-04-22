package ru.sber.riskservice.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.sber.messages.RiskResponseMessage;
import ru.sber.riskservice.entity.RiskProfile;
import ru.sber.riskservice.repository.RiskProfileRepository;
import ru.sber.riskservice.service.RiskProfileService;

@Service
@RequiredArgsConstructor
public class DefaultRiskProfileService implements RiskProfileService {

    private final RiskProfileRepository riskProfileRepository;

    @Transactional(readOnly = true)
    @Override
    public RiskResponseMessage getCreditHistoryByInn(String inn) {
        return riskProfileRepository.findById(inn)
                .map(this::toResponse)
                .orElseGet(() -> createDefaultResponse(inn));
    }

    private RiskResponseMessage toResponse(RiskProfile riskProfile) {
        return RiskResponseMessage.builder()
                .inn(riskProfile.getInn())
                .creditHistory(riskProfile.getCreditHistory().getDbValue())
                .build();
    }

    private RiskResponseMessage createDefaultResponse(String inn) {
        return RiskResponseMessage.builder()
                .inn(inn)
                .creditHistory("НЕИЗВЕСТНО")
                .build();
    }
}
