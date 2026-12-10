CREATE TABLE IF NOT EXISTS employee (
    id       CHAR(36)     PRIMARY KEY,
    code     VARCHAR(10)  NOT NULL UNIQUE,
    name     VARCHAR(100) NOT NULL,
    phone    VARCHAR(15)  NOT NULL,
    position VARCHAR(50)  NOT NULL,
    salary   BIGINT       NOT NULL,
    created_at DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6)
) CHARACTER SET utf8mb4;
