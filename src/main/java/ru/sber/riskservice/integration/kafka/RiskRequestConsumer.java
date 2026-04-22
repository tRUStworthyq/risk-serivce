package ru.sber.riskservice.integration.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Component;
import ru.sber.messages.RiskRequestMessage;
import ru.sber.messages.RiskResponseMessage;
import ru.sber.riskservice.service.RiskProfileService;

import java.nio.charset.StandardCharsets;


@Component
@RequiredArgsConstructor
@Slf4j
public class RiskRequestConsumer {

    private final RiskProfileService riskProfileService;
    private final String RISK_RESPONSES_TOPIC = "risk-responses";
    private final String RISK_REQUESTS_TOPIC = "risk-requests";

    @KafkaListener(topics = RISK_REQUESTS_TOPIC)
    @SendTo(RISK_RESPONSES_TOPIC)
    public RiskResponseMessage processRequest(@Payload RiskRequestMessage request, @Header(KafkaHeaders.CORRELATION_ID) byte[] correlationId) {
        String correlationIdStr = correlationId != null ? new String(correlationId, StandardCharsets.UTF_8) : "null";

        log.info("Received request for INN: " + request.inn() + ", correlationId: " + correlationIdStr);

        return riskProfileService.getCreditHistoryByInn(request.inn());
    }
}
