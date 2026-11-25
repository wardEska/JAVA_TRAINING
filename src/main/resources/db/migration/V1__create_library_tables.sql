-- Initial schema: books, members, loans.
-- Mirrors the JPA entities in com.lev2.entity (table names from
-- com.lev2.helper.table.names.TableNames).

CREATE TABLE books
(
    id     INT          NOT NULL AUTO_INCREMENT,
    title  VARCHAR(255),
    author VARCHAR(255),
    price  DOUBLE       NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB;

CREATE TABLE members
(
    id           INT NOT NULL AUTO_INCREMENT,
    name         VARCHAR(255),
    email        VARCHAR(255),
    phone_number VARCHAR(255),
    PRIMARY KEY (id)
) ENGINE = InnoDB;

CREATE TABLE loans
(
    id          INT NOT NULL AUTO_INCREMENT,
    loan_date   DATE,
    due_date    DATE,
    return_date DATE,
    book_id     INT NOT NULL,
    member_id   INT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_loans_book FOREIGN KEY (book_id) REFERENCES books (id),
    CONSTRAINT fk_loans_member FOREIGN KEY (member_id) REFERENCES members (id)
) ENGINE = InnoDB;
