CREATE TABLE books
(
    id     INT          NOT NULL AUTO_INCREMENT,
    title  VARCHAR(255),
    author VARCHAR(255),
    price  DOUBLE       NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;
