package ru.sber.riskservice;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;
import ru.sber.riskservice.entity.RiskProfile;
import ru.sber.riskservice.entity.enums.CreditHistory;
import ru.sber.riskservice.repository.RiskProfileRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import(TestcontainersConfiguration.class)
public class RiskProfileRepositoryTest {

    @Autowired
    private RiskProfileRepository riskProfileRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @BeforeEach
    void setUp() {
        jdbcTemplate.update("INSERT INTO vw_risk_profile(inn, credit_history) VALUES(?,?)",
                "1234567890", "Хорошая");
    }

    @AfterEach
    void tearDown() {
        jdbcTemplate.update("DELETE FROM vw_risk_profile WHERE inn = ?", "1234567890");
    }

    @Test
    void shouldFindById() {
        Optional<RiskProfile> found = riskProfileRepository.findById("1234567890");

        assertThat(found).isPresent();
        assertThat(found.get().getCreditHistory()).isEqualTo(CreditHistory.GOOD);
    }
}
