# # -- -- Begin a transaction with the correct syntax
# # BEGIN TRANSACTION MyTransaction;
# #
# # -- -- Disable foreign key checks
# # DECLARE @sql NVARCHAR(MAX);
# # SET @sql = N'';
# # --
# # -- Generate SQL to disable all constraints
# # SELECT @sql = @sql + 'ALTER TABLE ' + QUOTENAME(TABLE_SCHEMA) + '.' + QUOTENAME(TABLE_NAME) + ' NOCHECK CONSTRAINT ALL; '
# # FROM INFORMATION_SCHEMA.TABLES
# # WHERE TABLE_TYPE = 'BASE TABLE';
# # --
# # EXEC sp_executesql @sql;
# #
# # -- Drop and recreate tables
# # DROP TABLE IF EXISTS jpa_user_achievement_activity;
# # CREATE TABLE jpa_user_achievement_activity (
# #                                                activity_id VARCHAR(36) PRIMARY KEY,
# #                                                ach_id VARCHAR(36),
# #                                                ach_name VARCHAR(255),
# #                                                game_name VARCHAR(255),
# #                                                image_url VARCHAR(255),
# #                                                is_locked BIT DEFAULT 1, -- Use BIT for boolean values
# #                                                ach_points INT,
# #                                                timestamp DATETIME,
# #                                                player_id VARCHAR(36)
# # );
# #
# # DROP TABLE IF EXISTS jpa_achievements;
# # CREATE TABLE jpa_achievements (
# #                                   id VARCHAR(36) PRIMARY KEY,
# #                                   game_id VARCHAR(36),
# #                                   game_name VARCHAR(255),
# #                                   name VARCHAR(255),
# #                                   description VARCHAR(255),
# #                                   criteria TEXT,
# #                                   reward_points INT
# # );
# #
# #
# #
# # DROP TABLE IF EXISTS player;
# # CREATE TABLE player (
# #                         id VARCHAR(36) PRIMARY KEY,
# #                         username VARCHAR(255)
# # );
# #
# # DROP TABLE IF EXISTS jpa_user_shopping_activity;
# # CREATE TABLE jpa_user_shopping_activity (
# #                                             id VARCHAR(36) PRIMARY KEY,
# #                                             age_limit INT,
# #                                             date DATETIME,
# #                                             description VARCHAR(255),
# #                                             game_id VARCHAR(36),
# #                                             game_name VARCHAR(255),
# #                                             genre VARCHAR(255),
# #                                             price FLOAT,
# #                                             user_id VARCHAR(36),
# #                                             gameId VARCHAR(36)
# # );
# #
# # DROP TABLE IF EXISTS jpa_users;
# # CREATE TABLE jpa_users (
# #                            user_id VARCHAR(36) PRIMARY KEY,
# #                            birth_date DATE,
# #                            country VARCHAR(255),
# #                            email VARCHAR(255),
# #                            first_name VARCHAR(255),
# #                            games_lost INT,
# #                            games_played INT,
# #                            games_won INT,
# #                            gender VARCHAR(255),
# #                            last_name VARCHAR(255),
# #                            rating FLOAT,
# #                            username VARCHAR(255) UNIQUE
# # );
# #
# # DROP TABLE IF EXISTS jpa_user_friendship_activity;
# # CREATE TABLE jpa_user_friendship_activity (
# #                                               id VARCHAR(36) PRIMARY KEY,
# #                                               invitee_id VARCHAR(36),
# #                                               inviter_id VARCHAR(36),
# #                                               timestamp DATETIME
# # );
# #
# # DROP TABLE IF EXISTS game;
# # CREATE TABLE game (
# #                       id VARCHAR(36) PRIMARY KEY,
# #                       game_name VARCHAR(255),
# #                       routing_key VARCHAR(255),
# #                       url VARCHAR(255)
# # );
# #
# # DROP TABLE IF EXISTS player_game;
# # CREATE TABLE player_game (
# #                              player_id VARCHAR(36),
# #                              game_id VARCHAR(36),
# #                              PRIMARY KEY (player_id, game_id)
# # );
# #
# # DROP TABLE IF EXISTS jpa_game;
# # CREATE TABLE jpa_game (
# #                           id VARCHAR(36) PRIMARY KEY,
# #                           age_limit INT,
# #                           price FLOAT,
# #                           rating FLOAT,
# #                           release_date DATE,
# #                           description VARCHAR(255),
# #                           genre VARCHAR(255),
# #                           name VARCHAR(255),
# #                           url VARCHAR(255)
# # );
# #
# # DROP TABLE IF EXISTS jpa_achievement_minimal_in_user;
# # CREATE TABLE jpa_achievement_minimal_in_user (
# #                                                  id VARCHAR(36) PRIMARY KEY,
# #                                                  name VARCHAR(255),
# #                                                  game_name VARCHAR(255),
# #                                                  description VARCHAR(255),
# #                                                  points INT
# # );
# #
# # DROP TABLE IF EXISTS jpa_user_obtained_achievements_projection;
# # CREATE TABLE jpa_user_obtained_achievements_projection (
# #                                                            record_id VARCHAR(36) PRIMARY KEY,
# #                                                            user_id VARCHAR(36),
# #                                                            achievement_id VARCHAR(36),
# #                                                            game_id VARCHAR(36)
# # );
# #
# # DROP TABLE IF EXISTS jpa_responses;
# # CREATE TABLE jpa_responses (
# #                                id VARCHAR(36) PRIMARY KEY,
# #                                response TEXT,
# #                                response_time TIMESTAMP
# # );
# #
# # DROP TABLE IF EXISTS jpa_requests;
# # CREATE TABLE jpa_requests (
# #                               id VARCHAR(36) PRIMARY KEY,
# #                               question TEXT,
# #                               request_time TIMESTAMP
# # );
# #
# #
# #
# # -- Insert data into the 'player' table
# # INSERT INTO player (id, username)
# # VALUES
# #     ('2132153f-7dd0-455a-a26c-963df4ea6ec0', 'hamed'),
# #     ('fc093084-4faa-40ea-9295-bf5ae4e6e092', 'nicolas');
# #
# #
# # INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name, url)
# # VALUES
# #     (
# #         12,
# #         29.99,
# #         4.5,
# #         '2022-10-15',
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
# #         'A thrilling game of strategy and wit',
# #         'STRATEGY',
# #         'BattleShip',
# #         'https://gray-pond-06ad62603.4.azurestaticapps.net'
# #     );
# #
# # -- Insert data into the 'jpa_users' table
# # INSERT INTO jpa_users (
# #     user_id, birth_date, country, email, first_name, games_lost,games_played, games_won, gender, last_name, rating, username)
# # VALUES
# #     (
# #         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
# #         '1990-05-15',
# #         'Iran',
# #         'hamed@example.com',
# #         'Hamed',
# #         10,
# #         50,
# #         40,
# #         'MALE',
# #         'Mahdavi',
# #         4.5,
# #         'hamed'
# #     ),
# #     (
# #         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
# #         '1985-08-20',
# #         'Venezuela',
# #         'nicolas@example.com',
# #         'Nicolas',
# #         20,
# #         100,
# #         80,
# #         'MALE',
# #         'Lorenzo',
# #         4.8,
# #         'nicolas'
# #     );
# #
# #
# # -- Insert data into the 'jpa_user_shopping_activity' table
# # INSERT INTO jpa_user_shopping_activity (id, age_limit, date, description, game_id, game_name, genre, price, user_id)
# # VALUES
# #     (
# #         'a27675f4-4d08-490d-a3a6-45b179aedbb1',
# #         12,
# #         '2022-11-01 12:00:00',
# #         'Purchased BattleShip game',
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
# #         'BattleShip',
# #         'STRATEGY',
# #         29.99,
# #         '2132153f-7dd0-455a-a26c-963df4ea6ec0'
# #     ),
# #     (
# #         'b37885f4-6e09-4a9e-b5a7-55b189cdebc2',
# #         12,
# #         '2022-11-01 12:05:00',
# #         'Purchased BattleShip game',
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
# #         'BattleShip',
# #         'STRATEGY',
# #         29.99,
# #         'fc093084-4faa-40ea-9295-bf5ae4e6e092'
# #     );
# #
# # -- Insert data into the 'jpa_user_friendship_activity' table
# # INSERT INTO jpa_user_friendship_activity (id, invitee_id, inviter_id, timestamp)
# # VALUES
# #     (
# #         'a1b2c3d4-e5f6-7890-abcd-1234567890ab',
# #         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
# #         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
# #         '2024-12-26 12:00:00'
# #     ),
# #     (
# #         'b2c3d4e5-f6a7-8901-cdef-2345678901bc',
# #         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
# #         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
# #         '2024-12-26 12:05:00'
# #     );
# #
# # -- Insert data into the 'jpa_achievements' table
# # INSERT INTO jpa_achievements (
# #     id, game_id, game_name, name, description, criteria, reward_points
# # )
# # VALUES
# #     (
# #         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287',
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
# #         'BattleShip',
# #         'First Victory',
# #         'Win your first game of Battleship.',
# #         '{
# #             "criteria": [
# #                 {"key": "win", "operator": "==", "value": true},
# #                 {"key": "misses", "operator": "<=", "value": 0},
# #                 {"key": "hits", "operator": ">=", "value": 1},
# #                 {"key": "duration", "operator": "<=", "value": 300}
# #             ]
# #         }',
# #         10
# #     );
# #
# #
# # -- Insert data into the 'game' table
# # INSERT INTO game (id, game_name, routing_key, url)
# # VALUES
# #     (
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
# #         'BattleShip',
# #         'battleship',
# #         'https://gray-pond-06ad62603.4.azurestaticapps.net'
# #     );
# #
# # -- Insert data into the 'player_game' table
# # INSERT INTO player_game (player_id, game_id)
# # VALUES
# #     (
# #         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab'
# #     ),
# #     (
# #         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab'
# #     );
# #
# # INSERT INTO jpa_user_achievement_activity (activity_id, ach_id, ach_name, game_name, image_url, is_locked, ach_points, timestamp, player_id)
# # VALUES
# #     (
# #         '109130e4-8653-4451-9175-64a5860096a3',
# #         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
# #         'First Victory', -- Achievement Name
# #         'BattleShip', -- Game Name
# #         'https://example.com/first-victory.png', -- Image URL
# #         1, -- Is Locked
# #         10, -- Achievement Points
# #         '2024-12-26 12:00:00', -- Timestamp
# #         '2132153f-7dd0-455a-a26c-963df4ea6ec0' -- Player ID (Hamed)
# #     ),
# #     (
# #         '42aeddb3-84f7-4c3a-859a-e43ae1669304',
# #         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
# #         'First Victory', -- Achievement Name
# #         'BattleShip', -- Game Name
# #         'https://example.com/first-victory.png', -- Image URL
# #         1, -- Is Locked
# #         10, -- Achievement Points
# #         '2024-12-26 12:05:00', -- Timestamp
# #         'fc093084-4faa-40ea-9295-bf5ae4e6e092' -- Player ID (Nicolas)
# #     );
# #
# # INSERT INTO jpa_user_obtained_achievements_projection (record_id, user_id, achievement_id, game_id)
# # VALUES
# #     (
# #         'f46c4e27-d4fa-41d1-af6f-9ed60bfcca10', -- Record ID
# #         '2132153f-7dd0-455a-a26c-963df4ea6ec0', -- User ID (Hamed)
# #         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab'  -- Game ID
# #     ),
# #     (
# #         '05ca85c0-2d98-4212-8482-7539384b28ef', -- Record ID
# #         'fc093084-4faa-40ea-9295-bf5ae4e6e092', -- User ID (Nicolas)
# #         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
# #         '1a2b3c4d-5678-90ab-cdef-1234567890ab'  -- Game ID
# #     );
# #
# # INSERT INTO jpa_achievement_minimal_in_user (id, name, game_name, description, points)
# # VALUES
# #     (
# #         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- ID
# #         'First Victory', -- Name
# #         'BattleShip', -- Game Name
# #         'Win your first game of Battleship.', -- Description
# #         10 -- Points
# #     );
# #
# #
# # -- -- Re-enable foreign key checks
# # SET @sql = N'';
# # --
# # -- -- Generate SQL to enable all constraints
# # SELECT @sql = @sql + 'ALTER TABLE ' + QUOTENAME(TABLE_SCHEMA) + '.' + QUOTENAME(TABLE_NAME) + ' WITH CHECK CHECK CONSTRAINT ALL; '
# # FROM INFORMATION_SCHEMA.TABLES
# # WHERE TABLE_TYPE = 'BASE TABLE';
# # --
# # EXEC sp_executesql @sql;
# # --
# # -- -- Commit the transaction
# # COMMIT TRANSACTION MyTransaction;
# #
#
#
#
#
# START TRANSACTION;
#
# -- Temporarily disable foreign key checks so we can drop/truncate freely
# SET FOREIGN_KEY_CHECKS = 0;
#
# -- ----------------------------------------------------------------------------
# -- 1) Truncate and drop all tables if they exist
# -- ----------------------------------------------------------------------------
#
# -- player_game
# # TRUNCATE TABLE IF EXISTS `player_game`;
# DROP TABLE IF EXISTS `player_game`;
#
# -- player
# # TRUNCATE TABLE IF EXISTS `player`;
# DROP TABLE IF EXISTS `player`;
#
# -- jpa_users
# # TRUNCATE TABLE IF EXISTS `jpa_users`;
# DROP TABLE IF EXISTS `jpa_users`;
#
# -- jpa_user_shopping_activity
# # TRUNCATE TABLE IF EXISTS `jpa_user_shopping_activity`;
# DROP TABLE IF EXISTS `jpa_user_shopping_activity`;
#
# -- jpa_user_obtained_achievements_projection
# # TRUNCATE TABLE IF EXISTS `jpa_user_obtained_achievements_projection`;
# DROP TABLE IF EXISTS `jpa_user_obtained_achievements_projection`;
#
# -- jpa_user_friendship_activity
# # TRUNCATE TABLE IF EXISTS `jpa_user_friendship_activity`;
# DROP TABLE IF EXISTS `jpa_user_friendship_activity`;
#
# -- jpa_user_achievement_activity
# # TRUNCATE TABLE IF EXISTS `jpa_user_achievement_activity`;
# DROP TABLE IF EXISTS `jpa_user_achievement_activity`;
#
# -- jpa_responses
# # TRUNCATE TABLE IF EXISTS `jpa_responses`;
# DROP TABLE IF EXISTS `jpa_responses`;
#
# -- jpa_requests
# # TRUNCATE TABLE IF EXISTS `jpa_requests`;
# DROP TABLE IF EXISTS `jpa_requests`;
#
# -- jpa_games_in_achievement
# # TRUNCATE TABLE IF EXISTS `jpa_games_in_achievement`;
# DROP TABLE IF EXISTS `jpa_games_in_achievement`;
#
# -- jpa_game
# # TRUNCATE TABLE IF EXISTS `jpa_game`;
# DROP TABLE IF EXISTS `jpa_game`;
#
# -- jpa_achievements
# # TRUNCATE TABLE IF EXISTS `jpa_achievements`;
# DROP TABLE IF EXISTS `jpa_achievements`;
#
# -- jpa_achievement_minimal_in_user
# # TRUNCATE TABLE IF EXISTS `jpa_achievement_minimal_in_user`;
# DROP TABLE IF EXISTS `jpa_achievement_minimal_in_user`;
#
# -- game
# # TRUNCATE TABLE IF EXISTS `game`;
# DROP TABLE IF EXISTS `game`;
#
# -- Re-enable foreign key checks
# SET FOREIGN_KEY_CHECKS = 1;
#
# -- ----------------------------------------------------------------------------
# -- 2) Recreate all tables
# -- ----------------------------------------------------------------------------
#
# CREATE TABLE `game`(
#                        `id`         VARCHAR(36) NOT NULL,
#                        `game_name`  VARCHAR(255) NULL,
#                        `routing_key` VARCHAR(255) NULL,
#                        `url`        VARCHAR(255) NULL,
#                        PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_achievement_minimal_in_user`(
#                                                   `id`         VARCHAR(36) NOT NULL,
#                                                   `name`       VARCHAR(255) NULL,
#                                                   `game_name`  VARCHAR(255) NULL,
#                                                   `description` VARCHAR(255) NULL,
#                                                   `points`     INT NULL,
#                                                   PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_achievements`(
#                                    `id`            VARCHAR(36) NOT NULL,
#                                    `game_id`       VARCHAR(36) NULL,
#                                    `game_name`     VARCHAR(255) NULL,
#                                    `name`          VARCHAR(255) NULL,
#                                    `description`   VARCHAR(255) NULL,
#                                    `criteria`      TEXT NULL,
#                                    `reward_points` INT NULL,
#                                    PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_game`(
#                            `id`           VARCHAR(36) NOT NULL,
#                            `age_limit`    INT NULL,
#                            `price`        FLOAT NULL,
#                            `rating`       FLOAT NULL,
#                            `release_date` DATE NULL,
#                            `description`  VARCHAR(255) NULL,
#                            `genre`        VARCHAR(255) NULL,
#                            `name`         VARCHAR(255) NULL,
#                            `url`          VARCHAR(255) NULL,
#                            PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_games_in_achievement`(
#                                            `id`   VARCHAR(36) NOT NULL,
#                                            `name` VARCHAR(255) NOT NULL,
#                                            PRIMARY KEY (`id`),
#                                            UNIQUE KEY `UX_jpa_games_in_achievement_name` (`name`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_requests`(
#                                `id`           VARCHAR(36) NOT NULL,
#                                `question`     TEXT NULL,
#     -- Note: SQL Server [timestamp] is a row version. Here we assume a date/time.
#                                `request_time` TIMESTAMP NOT NULL,
#                                PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_responses`(
#                                 `id`           VARCHAR(36) NOT NULL,
#                                 `response`     TEXT NULL,
#                                 `response_time` TIMESTAMP NOT NULL,
#                                 PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_user_achievement_activity`(
#                                                 `activity_id` VARCHAR(36) NOT NULL,
#                                                 `ach_id`      VARCHAR(36) NULL,
#                                                 `ach_name`    VARCHAR(255) NULL,
#                                                 `game_name`   VARCHAR(255) NULL,
#                                                 `image_url`   VARCHAR(255) NULL,
#                                                 `is_locked`   BIT(1) DEFAULT b'1',
#                                                 `ach_points`  INT NULL,
#                                                 `timestamp`   DATETIME NULL,
#                                                 `player_id`   VARCHAR(36) NULL,
#                                                 PRIMARY KEY (`activity_id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_user_friendship_activity`(
#                                                `id`         VARCHAR(36) NOT NULL,
#                                                `invitee_id` VARCHAR(36) NULL,
#                                                `inviter_id` VARCHAR(36) NULL,
#                                                `timestamp`  DATETIME NULL,
#                                                PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_user_obtained_achievements_projection`(
#                                                             `record_id`      VARCHAR(36) NOT NULL,
#                                                             `user_id`        VARCHAR(36) NULL,
#                                                             `achievement_id` VARCHAR(36) NULL,
#                                                             `game_id`        VARCHAR(36) NULL,
#                                                             `game_name`      VARCHAR(255) NULL,
#                                                             PRIMARY KEY (`record_id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_user_shopping_activity`(
#                                              `id`          VARCHAR(36) NOT NULL,
#                                              `age_limit`   INT NULL,
#                                              `date`        DATETIME NULL,
#                                              `description` VARCHAR(255) NULL,
#                                              `game_id`     VARCHAR(36) NULL,
#                                              `game_name`   VARCHAR(255) NULL,
#                                              `genre`       VARCHAR(255) NULL,
#                                              `price`       FLOAT NULL,
#                                              `user_id`     VARCHAR(36) NULL,
#                                              `gameId`      VARCHAR(36) NULL,
#                                              PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `jpa_users`(
#                             `user_id`     VARCHAR(36) NOT NULL,
#                             `birth_date`  DATE NULL,
#                             `country`     VARCHAR(255) NULL,
#                             `email`       VARCHAR(255) NULL,
#                             `first_name`  VARCHAR(255) NULL,
#                             `games_lost`  INT NULL,
#                             `games_played` INT NULL,
#                             `games_won`   INT NULL,
#                             `gender`      VARCHAR(255) NULL,
#                             `last_name`   VARCHAR(255) NULL,
#                             `rating`      FLOAT NULL,
#                             `username`    VARCHAR(255) NULL,
#                             PRIMARY KEY (`user_id`),
#                             UNIQUE KEY `UX_jpa_users_username` (`username`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `player`(
#                          `id`       VARCHAR(36) NOT NULL,
#                          `username` VARCHAR(255) NULL,
#                          PRIMARY KEY (`id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# CREATE TABLE `player_game`(
#                               `player_id` VARCHAR(36) NOT NULL,
#                               `game_id`   VARCHAR(36) NOT NULL,
#                               PRIMARY KEY (`player_id`, `game_id`)
# ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
#
# COMMIT;
#
#
#
#
#
#
#
#
#
#
# -- Begin a transaction
# START TRANSACTION;
#
# -- -- Drop and recreate tables (commented out)
# -- DROP TABLE IF EXISTS jpa_user_achievement_activity;
# -- DROP TABLE IF EXISTS jpa_achievements;
# -- DROP TABLE IF EXISTS player;
# -- DROP TABLE IF EXISTS jpa_user_shopping_activity;
# -- DROP TABLE IF EXISTS jpa_users;
# -- DROP TABLE IF EXISTS jpa_user_friendship_activity;
# -- DROP TABLE IF EXISTS game;
# -- DROP TABLE IF EXISTS player_game;
# -- DROP TABLE IF EXISTS jpa_game;
# -- DROP TABLE IF EXISTS jpa_achievement_minimal_in_user;
# -- DROP TABLE IF EXISTS jpa_user_obtained_achievements_projection;
# -- DROP TABLE IF EXISTS jpa_responses;
# -- DROP TABLE IF EXISTS jpa_requests;
#
# -- Insert data into the 'player' table
# INSERT INTO player (id, username)
# VALUES('2132153f-7dd0-455a-a26c-963df4ea6ec0', 'hamed'), ('fc093084-4faa-40ea-9295-bf5ae4e6e092', 'nicolas');
#
# -- Insert data into the 'jpa_game' table
# INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name, url)
# VALUES
#     (
#         12,
#         29.99,
#         4.5,
#         '2022-10-15',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
#         'A thrilling game of strategy and wit',
#         'STRATEGY',
#         'BattleShip',
#         'https://gray-pond-06ad62603.4.azurestaticapps.net'
#     );
#
# -- Insert data into the 'jpa_users' table
# INSERT INTO jpa_users (user_id, birth_date, country, email, first_name, games_lost, games_played, games_won, gender, last_name, rating, username)
# VALUES
#     ('2132153f-7dd0-455a-a26c-963df4ea6ec0', '1990-05-15', 'Iran', 'hamed@example.com', 'Hamed', 10, 50, 40, 'MALE', 'Mahdavi', 4.5, 'hamed'),
#     ('fc093084-4faa-40ea-9295-bf5ae4e6e092', '1985-08-20', 'Venezuela', 'nicolas@example.com', 'Nicolas', 20, 100, 80, 'MALE', 'Lorenzo', 4.8, 'nicolas');
#
# -- Insert data into the 'jpa_user_shopping_activity' table
# INSERT INTO jpa_user_shopping_activity (id, age_limit, date, description, game_id, game_name, genre, price, user_id)
# VALUES
#     ('a27675f4-4d08-490d-a3a6-45b179aedbb1', 12, '2022-11-01 12:00:00', 'Purchased BattleShip game', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'STRATEGY', 29.99, '2132153f-7dd0-455a-a26c-963df4ea6ec0'),
#     ('b37885f4-6e09-4a9e-b5a7-55b189cdebc2', 12, '2022-11-01 12:05:00', 'Purchased BattleShip game', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'STRATEGY', 29.99, 'fc093084-4faa-40ea-9295-bf5ae4e6e092');
#
# -- Insert data into the 'jpa_user_friendship_activity' table
# INSERT INTO jpa_user_friendship_activity (id, invitee_id, inviter_id, timestamp)
# VALUES
#     ('a1b2c3d4-e5f6-7890-abcd-1234567890ab', '2132153f-7dd0-455a-a26c-963df4ea6ec0', 'fc093084-4faa-40ea-9295-bf5ae4e6e092', '2024-12-26 12:00:00'),
#     ('b2c3d4e5-f6a7-8901-cdef-2345678901bc', 'fc093084-4faa-40ea-9295-bf5ae4e6e092', '2132153f-7dd0-455a-a26c-963df4ea6ec0', '2024-12-26 12:05:00');
#
# -- Insert data into the 'jpa_achievements' table
# INSERT INTO jpa_achievements (id, game_id, game_name, name, description, criteria, reward_points)
# VALUES
#     ('7d29cd1b-23ac-41cb-8ca2-ce43b509c287', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'First Victory', 'Win your first game of Battleship.', '{"criteria": [{"key": "win", "operator": "==", "value": true}, {"key": "misses", "operator": "<=", "value": 0}, {"key": "hits", "operator": ">=", "value": 1}, {"key": "duration", "operator": "<=", "value": 300}]}', 10);
#
# -- Insert data into the 'game' table
# INSERT INTO game (id, game_name, routing_key, url)
# VALUES
#     ('1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'battleship', 'https://gray-pond-06ad62603.4.azurestaticapps.net');
#
# -- Insert data into the 'player_game' table
# INSERT INTO player_game (player_id, game_id)
# VALUES
#     ('2132153f-7dd0-455a-a26c-963df4ea6ec0', '1a2b3c4d-5678-90ab-cdef-1234567890ab'),
#     ('fc093084-4faa-40ea-9295-bf5ae4e6e092', '1a2b3c4d-5678-90ab-cdef-1234567890ab');
#
# -- Insert data into the 'jpa_user_achievement_activity' table
# INSERT INTO jpa_user_achievement_activity (activity_id, ach_id, ach_name, game_name, image_url, is_locked, ach_points, timestamp, player_id)
# VALUES
# #     ('109130e4-8653-4451-9175-64a5860096a3', '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', 'First Victory', 'BattleShip', 'https://example.com/first-victory.png', 0, 10, '2024-12-26 12:00:00', '2132153f-7dd0-455a-a26c-963df4ea6ec0'),
# ('42aeddb3-84f7-4c3a-859a-e43ae1669304', '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', 'First Victory', 'BattleShip', 'https://example.com/first-victory.png', 0, 10, '2024-12-26 12:05:00', 'fc093084-4faa-40ea-9295-bf5ae4e6e092');
#
# -- Insert data into the 'jpa_user_obtained_achievements_projection' table
# INSERT INTO jpa_user_obtained_achievements_projection (record_id, user_id, achievement_id, game_id, game_name)
# VALUES
# #     ('f46c4e27-d4fa-41d1-af6f-9ed60bfcca10', '2132153f-7dd0-455a-a26c-963df4ea6ec0', '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip'),
# ('05ca85c0-2d98-4212-8482-7539384b28ef', 'fc093084-4faa-40ea-9295-bf5ae4e6e092', '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip');
#
# -- Insert data into the 'jpa_achievement_minimal_in_user' table
# INSERT INTO jpa_achievement_minimal_in_user (id, name, game_name, description, points)
# VALUES
#     ('7d29cd1b-23ac-41cb-8ca2-ce43b509c287', 'First Victory', 'BattleShip', 'Win your first game of Battleship.', 10);
#
# -- Insert data into the 'jpa_games_in_achievement' table
# INSERT INTO jpa_games_in_achievement (id, name)
# VALUES
#     ('1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip');
#
# -- Commit the transaction
# # COMMIT;
#
