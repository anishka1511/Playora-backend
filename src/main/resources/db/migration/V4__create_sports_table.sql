CREATE TABLE sports(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR (100) NOT NULL UNIQUE
);

INSERT INTO sports(name) VALUES
('Badminton'),
('Football'),
('Basketball'),
('Tennis'),
('Cricket'),
('Table Tennis');
