INSERT INTO books (title, author) VALUES
('Winnie-the-Pooh', 'Alan Alexander Milne'),
('Mumintrollen', 'Tove Jansson'),
('Pippi Långstrump', 'Astrid Lindgren'),
('Crime And Punishment', 'Feodor Dostoyevsky'),
('Ulysses', 'James Joyce'),
('Lord of the Rings', 'J. R. R. Tolkien');

INSERT INTO users (name, email) VALUES
('Robert Clay Allison', 'allison@west.com'),
('Cullen Baker', 'baker@cindy.com'),
('Charlie Bowdre', 'bowdre@shoot.it'),
('George Contant', 'gcontant@gmail.com'),
('Jonathan R. Davis', 'jdavis@ring.by'),
('Wyatt Earp', 'wearp@preaw.com'),
('Robert Woodson Hite', 'rwhite@bb.com');

INSERT INTO loans (user_id, book_id, taken_date, last_prolong_date, return_date) VALUES
(1, 3, '2000-05-18', NULL, NULL),
(2, 1, '2015-08-20', NULL, '2015-09-20'),
(2, 2, '2015-08-20', '2025-11-15', NULL),
(3, 1, '2025-11-10', NULL, NULL);

INSERT INTO fines (loan_id, issue_date, paid_date) VALUES
(1, '2000-06-19', '2000-07-01'),
(1, '2000-07-19', NULL);