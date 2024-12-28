-- Start a transaction
START TRANSACTION;

-- Disable foreign key checks for table creation
SET FOREIGN_KEY_CHECKS = 0;

-- Drop existing tables if they exist
DROP TABLE IF EXISTS jpa_achievements;
DROP TABLE IF EXISTS player_game;
DROP TABLE IF EXISTS player;
DROP TABLE IF EXISTS jpa_user_shopping_activity;
DROP TABLE IF EXISTS jpa_users;
DROP TABLE IF EXISTS jpa_user_friendship_activity;
DROP TABLE IF EXISTS jpa_achievements;
DROP TABLE IF EXISTS game;
DROP TABLE IF EXISTS jpa_game;


DROP TABLE IF EXISTS jpa_user_achievement_activity;

CREATE TABLE jpa_user_achievement_activity (
                                               activity_id VARCHAR(36) NOT NULL PRIMARY KEY,
                                               ach_id VARCHAR(36) NOT NULL,
                                               ach_name VARCHAR(255) NOT NULL,
                                               game_name VARCHAR(255) NOT NULL,
                                               image_url VARCHAR(255),
                                               is_locked BOOLEAN NOT NULL DEFAULT TRUE,
                                               ach_points INT NOT NULL,
                                               timestamp DATETIME(6) NOT NULL,
                                               player_id VARCHAR(36) NOT NULL
);

-- Drop the 'jpa_achievements' table if it exists

-- Create the 'jpa_achievements' table
CREATE TABLE jpa_achievements (
                                  id VARCHAR(36) NOT NULL PRIMARY KEY, -- UUID as VARCHAR(36) for the primary key
                                  game_id VARCHAR(36) NOT NULL,       -- UUID as VARCHAR(36) for the game ID
                                  game_name VARCHAR(255) NOT NULL,    -- Game name with a max length of 255 characters
                                  name VARCHAR(255) NOT NULL,         -- Achievement name with a max length of 255 characters
                                  description VARCHAR(255) NOT NULL,  -- Short description with a max length of 255 characters
                                  criteria LONGTEXT NOT NULL,         -- Long text field for criteria (JSON or other data)
                                  reward_points INT NOT NULL          -- Integer field for reward points
);



-- Create the 'player' table
CREATE TABLE player
(
    id       VARCHAR(36) NOT NULL PRIMARY KEY,
    username VARCHAR(255) NULL
);

-- Create the 'jpa_user_shopping_activity' table
CREATE TABLE jpa_user_shopping_activity
(
    id          VARCHAR(36) NOT NULL PRIMARY KEY,
    age_limit   INT          NULL,
    date        DATETIME(6)  NULL,
    description VARCHAR(255) NULL,
    game_id     VARCHAR(36)  NOT NULL,
    game_name   VARCHAR(255) NULL,
    genre       VARCHAR(255) NULL,
    price       DOUBLE       NULL,
    user_id     VARCHAR(36)  NULL
);

-- Create the 'jpa_users' table
CREATE TABLE jpa_users
(
    user_id      VARCHAR(36) NOT NULL PRIMARY KEY,
    birth_date   DATE        NULL,
    country      VARCHAR(255) NULL,
    email        VARCHAR(255) NULL,
    first_name   VARCHAR(255) NULL,
    games_lost   INT         NULL,
    games_played INT         NULL,
    games_won    INT         NULL,
    gender       VARCHAR(255) NULL,
    last_name    VARCHAR(255) NULL,
    rating       DOUBLE      NULL,
    username     VARCHAR(255) NOT NULL UNIQUE
);

-- Create the 'jpa_user_friendship_activity' table
CREATE TABLE jpa_user_friendship_activity
(
    id         VARCHAR(36) NOT NULL PRIMARY KEY,
    invitee_id VARCHAR(36) NULL,
    inviter_id VARCHAR(36) NULL,
    timestamp  DATETIME(6) NULL
);

-- Create the 'jpa_achievements' table

-- Create the 'game' table
CREATE TABLE game
(
    id          VARCHAR(36) NOT NULL PRIMARY KEY,
    game_name   VARCHAR(255) NULL,
    routing_key VARCHAR(255) NULL,
    url         VARCHAR(255) NULL
);

-- Create the 'player_game' table
CREATE TABLE player_game
(
    player_id VARCHAR(36) NOT NULL,
    game_id   VARCHAR(36) NOT NULL,
    PRIMARY KEY (player_id, game_id)
);

-- Create the 'jpa_game' table
CREATE TABLE jpa_game
(
    id           VARCHAR(36) NOT NULL PRIMARY KEY,
    age_limit    INT         NULL,
    price        DOUBLE      NULL,
    rating       DOUBLE      NULL,
    release_date DATE        NULL,
    description  VARCHAR(255) NULL,
    genre        VARCHAR(255) NULL,
    name         VARCHAR(255) NULL
);

-- Insert data into the tables
INSERT INTO player (id, username)
VALUES ('2132153f-7dd0-455a-a26c-963df4ea6ec0', 'hamed'),
       ('fc093084-4faa-40ea-9295-bf5ae4e6e092', 'nicolas');

INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name)
VALUES (12, 29.99, 4.5, '2022-10-15', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'A thrilling game of strategy and wit',
        'STRATEGY', 'BattleShip'),
       (0, 0.00, 5.0, '2024-01-01', '2b3c4d5e-6789-01ab-cdef-2345678901bc',
        'An introductory game to welcome new players into the gaming world', 'CASUAL', 'Hello World');

INSERT INTO jpa_users (user_id, birth_date, country, email, first_name, games_lost, games_played, games_won, gender,
                       last_name, rating, username)
VALUES ('2132153f-7dd0-455a-a26c-963df4ea6ec0', '1990-05-15', 'Iran', 'hamed@example.com', 'Hamed', 10, 50, 40, 'MALE',
        'Mahdavi', 4.5, 'hamed'),
       ('fc093084-4faa-40ea-9295-bf5ae4e6e092', '1985-08-20', 'Venezuela', 'nicolas@example.com', 'Nicolas', 20, 100,
        80, 'MALE', 'Lorenzo', 4.8, 'nicolas');

INSERT INTO jpa_user_shopping_activity (id, age_limit, date, description, game_id, game_name, genre, price, user_id)
VALUES ('a27675f4-4d08-490d-a3a6-45b179aedbb1', 12, '2022-11-01 12:00:00', 'Purchased BattleShip game', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip',
        'STRATEGY', 29.99, '2132153f-7dd0-455a-a26c-963df4ea6ec0'),
       ('b37885f4-6e09-4a9e-b5a7-55b189cdebc2', 12, '2022-11-01 12:05:00', 'Purchased BattleShip game', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip',
        'STRATEGY', 29.99, 'fc093084-4faa-40ea-9295-bf5ae4e6e092');

INSERT INTO jpa_user_friendship_activity (id, invitee_id, inviter_id, timestamp)
VALUES ('a1b2c3d4-e5f6-7890-abcd-1234567890ab', '2132153f-7dd0-455a-a26c-963df4ea6ec0',
        'fc093084-4faa-40ea-9295-bf5ae4e6e092', '2024-12-26 12:00:00'),
       ('b2c3d4e5-f6a7-8901-cdef-2345678901bc', 'fc093084-4faa-40ea-9295-bf5ae4e6e092',
        '2132153f-7dd0-455a-a26c-963df4ea6ec0', '2024-12-26 12:05:00');

INSERT INTO jpa_achievements (id, game_id, game_name, name, description, criteria, reward_points)
VALUES ('a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'First Victory',
        'Win your first game of Battleship.',
        '{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":0},{"key":"hits","operator":">=","value":1},{"key":"duration","operator":"<=","value":300}]}',
        10);

INSERT INTO game (id, game_name, routing_key, url)
VALUES ('1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'battleship.routing.key',
        'https://example.com/battleship');

INSERT INTO player_game (player_id, game_id)
VALUES ('2132153f-7dd0-455a-a26c-963df4ea6ec0', '1a2b3c4d-5678-90ab-cdef-1234567890ab'),
       ('fc093084-4faa-40ea-9295-bf5ae4e6e092', '1a2b3c4d-5678-90ab-cdef-1234567890ab');

-- Re-enable foreign key checks
SET FOREIGN_KEY_CHECKS = 1;

-- Commit the transaction
COMMIT;
