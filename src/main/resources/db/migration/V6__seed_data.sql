INSERT INTO books
(id, price, author, title)
VALUES(1, 25.99, 'Robert C. Martin', 'Clean Code');
INSERT INTO books
(id, price, author, title)
VALUES(2, 39.5, 'Joshua Bloch', 'Effective Java');
INSERT INTO books
(id, price, author, title)
VALUES(3, 39.5, 'Joshua Bloch', 'Effective Java');
INSERT INTO books
(id, price, author, title)
VALUES(4, 42.0, 'Erich Gamma', 'Design Patterns');
INSERT INTO books
(id, price, author, title)
VALUES(5, 29.75, 'Kathy Sierra and Bert Bates', 'Head First Java');


INSERT INTO members
(id, email, name, phone_number)
VALUES(1, 'ahmad.khaled@example.com', 'Ahmad Khaled', '+962791234566');
INSERT INTO members
(id, email, name, phone_number)
VALUES(2, 'sarah.johnson@example.com', 'Sarah Johnson', '+962791234567');
INSERT INTO members
(id, email, name, phone_number)
VALUES(3, 'michael.brown@example.com', 'Michael Brown', '+962792345670');
INSERT INTO members
(id, email, name, phone_number)
VALUES(4, 'emily.davis@example.com', 'Emily Davis', '+962793456789');
INSERT INTO members
(id, email, name, phone_number)
VALUES(5, 'david.wilson@example.com', 'David Wilson', '+962794567890');



INSERT INTO loans
(book_id, due_date, id, loan_date, member_id, return_date)
VALUES(1, '2026-12-01', 1, '2026-11-17', 1, NULL);
INSERT INTO loans
(book_id, due_date, id, loan_date, member_id, return_date)
VALUES(2, '2026-11-24', 2, '2026-11-10', 2, NULL);
INSERT INTO loans
(book_id, due_date, id, loan_date, member_id, return_date)
VALUES(3, '2026-11-19', 3, '2026-11-05', 3, '2026-11-15');
INSERT INTO loans
(book_id, due_date, id, loan_date, member_id, return_date)
VALUES(4, '2026-11-15', 4, '2026-11-01', 4, '2026-11-14');
INSERT INTO loans
(book_id, due_date, id, loan_date, member_id, return_date)
VALUES(5, '2026-12-01', 5, '2026-11-17', 1, NULL);



INSERT INTO users
(username, pw, active)
VALUES('john', '{bcrypt}$2a$12$fC5mHSxXU7I9nj6wrWrPoeAJzItV.7SCoDa0/XjRZ3nKvLKZu.oxW', 1);
INSERT INTO users
(username, pw, active)
VALUES('mary', '{bcrypt}$2a$12$fC5mHSxXU7I9nj6wrWrPoeAJzItV.7SCoDa0/XjRZ3nKvLKZu.oxW', 1);
INSERT INTO users
(username, pw, active)
VALUES('susan', '{bcrypt}$2a$12$fC5mHSxXU7I9nj6wrWrPoeAJzItV.7SCoDa0/XjRZ3nKvLKZu.oxW', 1);




INSERT INTO authorities
(username, `role`)
VALUES('john', 'ROLE_EMPLOYEE');
INSERT INTO authorities
(username, `role`)
VALUES('mary', 'ROLE_EMPLOYEE');
INSERT INTO authorities
(username, `role`)
VALUES('susan', 'ROLE_EMPLOYEE');
INSERT INTO authorities
(username, `role`)
VALUES('mary', 'ROLE_MANAGER');
INSERT INTO authorities
(username, `role`)
VALUES('susan', 'ROLE_MANAGER');
INSERT INTO authorities
(username, `role`)
VALUES('susan', 'ROLE_ADMIN');
