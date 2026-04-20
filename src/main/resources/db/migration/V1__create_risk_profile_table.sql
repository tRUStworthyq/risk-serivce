CREATE TABLE risk_profile (
    inn VARCHAR(12) PRIMARY KEY,
    credit_history VARCHAR(7) NOT NULL,
    CONSTRAINT inn_format_check CHECK (inn ~ '^\d{10}$|^\d{12}$'),
    CONSTRAINT credit_history_values CHECK (credit_history IN ('Хорошая', 'Плохая'))
);