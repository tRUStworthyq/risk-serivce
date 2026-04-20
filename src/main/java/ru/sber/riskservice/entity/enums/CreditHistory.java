package ru.sber.riskservice.entity.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum CreditHistory {
    GOOD("Хорошая"),
    BAD("Плохая");

    private final String dbValue;

    public static CreditHistory fromDbValue(String dbValue) {
        for (CreditHistory ch: values()) {
            if (ch.dbValue.equals(dbValue)) return ch;
        }
        throw new IllegalArgumentException("Unknown value: " + dbValue);
    }
}
