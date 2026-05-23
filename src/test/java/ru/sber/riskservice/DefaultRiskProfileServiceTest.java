package ru.sber.riskservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.sber.messages.RiskResponseMessage;
import ru.sber.riskservice.entity.RiskProfile;
import ru.sber.riskservice.entity.enums.CreditHistory;
import ru.sber.riskservice.repository.RiskProfileRepository;
import ru.sber.riskservice.service.impl.DefaultRiskProfileService;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DefaultRiskProfileServiceTest {

    @Mock
    private RiskProfileRepository riskProfileRepository;

    @InjectMocks
    private DefaultRiskProfileService riskProfileService;

    private RiskProfile testProfile;

    @BeforeEach
    void setUp() {
        testProfile = RiskProfile.builder()
                .inn("1234567890")
                .creditHistory(CreditHistory.GOOD)
                .build();
    }

    @Test
    void getCreditHistoryByInn_ShouldReturnResponse_WhenProfileExists() {
        when(riskProfileRepository.findById("1234567890")).thenReturn(Optional.of(testProfile));

        RiskResponseMessage result = riskProfileService.getCreditHistoryByInn("1234567890");

        assertThat(result.inn()).isEqualTo("1234567890");
        assertThat(result.creditHistory()).isEqualTo("Хорошая");
    }

    @Test
    void getCreditHistoryByInn_ShouldReturnDefault_WhenProfileNotFound() {
        when(riskProfileRepository.findById("000000000000")).thenReturn(Optional.empty());

        RiskResponseMessage result = riskProfileService.getCreditHistoryByInn("000000000000");

        assertThat(result.inn()).isEqualTo("000000000000");
        assertThat(result.creditHistory()).isEqualTo("НЕИЗВЕСТНО");
    }
}
