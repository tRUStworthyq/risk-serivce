INSERT INTO risk_profile (inn, credit_history)
VALUES
    ('1234567890',   'Хорошая'),
    ('098765432109', 'Плохая'),
    ('1122334455',   'Хорошая')
ON CONFLICT (inn) DO NOTHING;