CREATE TABLE `authorities` (
                               `username` varchar(100) NOT NULL,
                               `role` varchar(100) NOT NULL,
                               PRIMARY KEY (`username`,`role`),
                               CONSTRAINT `fk_authorities_users` FOREIGN KEY (`username`) REFERENCES `users` (`username`) ON DELETE CASCADE ON UPDATE CASCADE
) ENGINE=InnoDB;
