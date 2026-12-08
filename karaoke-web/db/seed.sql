INSERT IGNORE INTO room (id, code, name, price, occupied) VALUES
    (UUID(), 'P101', 'Phòng Thường 1', 120000, FALSE),
    (UUID(), 'P102', 'Phòng Thường 2', 120000, TRUE),
    (UUID(), 'P201', 'Phòng VIP 1',    250000, TRUE),
    (UUID(), 'P202', 'Phòng VIP 2',    250000, FALSE),
    (UUID(), 'P301', 'Phòng Party',    400000, FALSE);

INSERT IGNORE INTO booking (id, code, room_code, customer_name, date, time) VALUES
    (UUID(), 'HD001', 'P201', 'Nguyễn Văn An', CURDATE(), '19:30:00'),
    (UUID(), 'HD002', 'P102', 'Trần Thị Bình', CURDATE(), '20:00:00');

INSERT IGNORE INTO menu_item(id, code, name, price) VALUES
    (UUID(), 'MN001', 'Bia SaiGon', 15000),
    (UUID(), 'MN002', 'Bia 333', 18000);

INSERT IGNORE INTO employee(id, code, name, phone, position, salary) VALUES
    (UUID(), 'NV001', 'Nhân viên 1', '0123456789', 'Quản lý', 1000000),
    (UUID(), 'NV002', 'Nhân viên 2', '0123456789', 'Phục vụ', 1000000);
    