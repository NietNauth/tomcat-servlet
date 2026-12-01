INSERT IGNORE INTO room (id, code, name, price, occupied) VALUES
    (UUID(), 'P101', 'Phòng Thường 1', 120000, FALSE),
    (UUID(), 'P102', 'Phòng Thường 2', 120000, TRUE),
    (UUID(), 'P201', 'Phòng VIP 1',    250000, TRUE),
    (UUID(), 'P202', 'Phòng VIP 2',    250000, FALSE),
    (UUID(), 'P301', 'Phòng Party',    400000, FALSE);

INSERT IGNORE INTO booking (id, code, room_code, customer_code, date, time) VALUES
    (UUID(), 'HD001', 'P201', 'KH001', CURDATE(), '19:30:00'),
    (UUID(), 'HD002', 'P102', 'KH002', CURDATE(), '20:00:00');
