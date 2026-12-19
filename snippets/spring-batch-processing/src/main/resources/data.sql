
INSERT INTO bank_transfer
(id, source_account, destination_account, amount, status, created_at)
VALUES
    (1, 'ACC001', 'ACC002', 1500.00, 'PENDING', CURRENT_TIMESTAMP);

INSERT INTO bank_transfer
(id, source_account, destination_account, amount, status, created_at)
VALUES
    (2, 'ACC003', 'ACC004', 2500.00, 'PENDING', CURRENT_TIMESTAMP);

INSERT INTO bank_transfer
(id, source_account, destination_account, amount, status, created_at)
VALUES
    (3, 'ACC005', 'ACC006', -500.00, 'PENDING', CURRENT_TIMESTAMP);

INSERT INTO bank_transfer
(id, source_account, destination_account, amount, status, created_at)
VALUES
    (4, 'ACC007', 'ACC007', 800.00, 'PENDING', CURRENT_TIMESTAMP);

INSERT INTO bank_transfer
(id, source_account, destination_account, amount, status, created_at)
VALUES
    (5, 'ACC008', 'ACC009', 3000.00, 'PROCESSED', CURRENT_TIMESTAMP);
