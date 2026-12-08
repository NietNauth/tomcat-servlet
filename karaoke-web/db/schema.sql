CREATE TABLE IF NOT EXISTS room (
    id       CHAR(36)     PRIMARY KEY,
    code     VARCHAR(10)  NOT NULL UNIQUE,
    name     VARCHAR(100) NOT NULL,
    price    BIGINT       NOT NULL,
    occupied BOOLEAN      NOT NULL DEFAULT FALSE
) CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS booking (
    id            CHAR(36)    PRIMARY KEY,
    code          VARCHAR(10) NOT NULL UNIQUE,
    room_code     VARCHAR(10) NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    date          DATE        NOT NULL,
    time          TIME        NOT NULL,
    FOREIGN KEY (room_code) REFERENCES room(code)
) CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS menu_item (
    id    CHAR(36)     PRIMARY KEY,
    code  VARCHAR(10)  NOT NULL UNIQUE,
    name  VARCHAR(100) NOT NULL,
    price BIGINT       NOT NULL
) CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS employee(
    id       CHAR(36)     PRIMARY KEY,
    code     VARCHAR(10)  NOT NULL UNIQUE,
    name     VARCHAR(100) NOT NULL,
    phone    VARCHAR(15)  NOT NULL,
    position VARCHAR(50)  NOT NULL,
    salary   BIGINT       NOT NULL
) CHARACTER SET utf8mb4;
    
    