CREATE TABLE `users` (
                         `username` varchar(100) NOT NULL,
                         `pw` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL,
                         `active` tinyint NOT NULL DEFAULT '1',
                         PRIMARY KEY (`username`)
) ENGINE=InnoDB;
