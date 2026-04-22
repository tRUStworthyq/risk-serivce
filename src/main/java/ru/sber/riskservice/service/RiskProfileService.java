package ru.sber.riskservice.service;

import ru.sber.messages.RiskResponseMessage;

public interface RiskProfileService {
    RiskResponseMessage getCreditHistoryByInn(String inn);

}
