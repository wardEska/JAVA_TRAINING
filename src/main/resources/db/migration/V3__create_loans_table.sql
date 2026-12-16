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