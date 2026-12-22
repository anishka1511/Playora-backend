CREATE TABLE spaces(
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    venue_id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    sport_id BIGINT NOT NULL,
    capacity INT,
    price_per_hour DECIMAL(10,2) NOT NULL,


    CONSTRAINT fk_spaces_venue
       FOREIGN KEY (venue_id)
       REFERENCES venues(id)
       ON DELETE CASCADE,

    CONSTRAINT fk_spaces_sport
       FOREIGN KEY (sport_id)
       REFERENCES sports(id),

    INDEX idx_spaces_venue_id(venue_id),
    INDEX idx_spaces_sport_id(sport_id)


);