-- Creates the risk_profile table owned by deal-service in production.
-- Needed in tests because deal-service migrations do not run here.
CREATE TABLE risk_profile (
    inn            VARCHAR(12) PRIMARY KEY,
    credit_history VARCHAR(10) NOT NULL,
    CONSTRAINT rp_inn_format_check CHECK (inn ~ '^\d{10}$|^\d{12}$'),
    CONSTRAINT credit_history_values CHECK (credit_history IN ('Хорошая', 'Плохая'))
);
