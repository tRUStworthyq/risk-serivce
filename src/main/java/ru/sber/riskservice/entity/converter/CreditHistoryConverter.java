package ru.sber.riskservice.entity.converter;

import jakarta.persistence.AttributeConverter;
import ru.sber.riskservice.entity.enums.CreditHistory;

public class CreditHistoryConverter implements AttributeConverter<CreditHistory, String> {
    @Override
    public String convertToDatabaseColumn(CreditHistory attribute) {
        return attribute == null ? null : attribute.getDbValue();
    }

    @Override
    public CreditHistory convertToEntityAttribute(String dbData) {
        return dbData == null ? null : CreditHistory.fromDbValue(dbData);
    }
}
