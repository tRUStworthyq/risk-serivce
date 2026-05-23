CREATE OR REPLACE VIEW vw_risk_profile AS
    SELECT inn, credit_history FROM risk_profile;
