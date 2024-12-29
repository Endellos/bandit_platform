# -- -- Begin a transaction with the correct syntax
# BEGIN TRANSACTION MyTransaction;
#
# -- -- Disable foreign key checks
# DECLARE @sql NVARCHAR(MAX);
# SET @sql = N'';
# --
# -- Generate SQL to disable all constraints
# SELECT @sql = @sql + 'ALTER TABLE ' + QUOTENAME(TABLE_SCHEMA) + '.' + QUOTENAME(TABLE_NAME) + ' NOCHECK CONSTRAINT ALL; '
# FROM INFORMATION_SCHEMA.TABLES
# WHERE TABLE_TYPE = 'BASE TABLE';
# --
# EXEC sp_executesql @sql;
#
# -- Drop and recreate tables
# DROP TABLE IF EXISTS jpa_user_achievement_activity;
# CREATE TABLE jpa_user_achievement_activity (
#                                                activity_id VARCHAR(36) PRIMARY KEY,
#                                                ach_id VARCHAR(36),
#                                                ach_name VARCHAR(255),
#                                                game_name VARCHAR(255),
#                                                image_url VARCHAR(255),
#                                                is_locked BIT DEFAULT 1, -- Use BIT for boolean values
#                                                ach_points INT,
#                                                timestamp DATETIME,
#                                                player_id VARCHAR(36)
# );
#
# DROP TABLE IF EXISTS jpa_achievements;
# CREATE TABLE jpa_achievements (
#                                   id VARCHAR(36) PRIMARY KEY,
#                                   game_id VARCHAR(36),
#                                   game_name VARCHAR(255),
#                                   name VARCHAR(255),
#                                   description VARCHAR(255),
#                                   criteria TEXT,
#                                   reward_points INT
# );
#
#
#
# DROP TABLE IF EXISTS player;
# CREATE TABLE player (
#                         id VARCHAR(36) PRIMARY KEY,
#                         username VARCHAR(255)
# );
#
# DROP TABLE IF EXISTS jpa_user_shopping_activity;
# CREATE TABLE jpa_user_shopping_activity (
#                                             id VARCHAR(36) PRIMARY KEY,
#                                             age_limit INT,
#                                             date DATETIME,
#                                             description VARCHAR(255),
#                                             game_id VARCHAR(36),
#                                             game_name VARCHAR(255),
#                                             genre VARCHAR(255),
#                                             price FLOAT,
#                                             user_id VARCHAR(36),
#                                             gameId VARCHAR(36)
# );
#
# DROP TABLE IF EXISTS jpa_users;
# CREATE TABLE jpa_users (
#                            user_id VARCHAR(36) PRIMARY KEY,
#                            birth_date DATE,
#                            country VARCHAR(255),
#                            email VARCHAR(255),
#                            first_name VARCHAR(255),
#                            games_lost INT,
#                            games_played INT,
#                            games_won INT,
#                            gender VARCHAR(255),
#                            last_name VARCHAR(255),
#                            rating FLOAT,
#                            username VARCHAR(255) UNIQUE
# );
#
# DROP TABLE IF EXISTS jpa_user_friendship_activity;
# CREATE TABLE jpa_user_friendship_activity (
#                                               id VARCHAR(36) PRIMARY KEY,
#                                               invitee_id VARCHAR(36),
#                                               inviter_id VARCHAR(36),
#                                               timestamp DATETIME
# );
#
# DROP TABLE IF EXISTS game;
# CREATE TABLE game (
#                       id VARCHAR(36) PRIMARY KEY,
#                       game_name VARCHAR(255),
#                       routing_key VARCHAR(255),
#                       url VARCHAR(255)
# );
#
# DROP TABLE IF EXISTS player_game;
# CREATE TABLE player_game (
#                              player_id VARCHAR(36),
#                              game_id VARCHAR(36),
#                              PRIMARY KEY (player_id, game_id)
# );
#
# DROP TABLE IF EXISTS jpa_game;
# CREATE TABLE jpa_game (
#                           id VARCHAR(36) PRIMARY KEY,
#                           age_limit INT,
#                           price FLOAT,
#                           rating FLOAT,
#                           release_date DATE,
#                           description VARCHAR(255),
#                           genre VARCHAR(255),
#                           name VARCHAR(255),
#                           url VARCHAR(255)
# );
#
# DROP TABLE IF EXISTS jpa_achievement_minimal_in_user;
# CREATE TABLE jpa_achievement_minimal_in_user (
#                                                  id VARCHAR(36) PRIMARY KEY,
#                                                  name VARCHAR(255),
#                                                  game_name VARCHAR(255),
#                                                  description VARCHAR(255),
#                                                  points INT
# );
#
# DROP TABLE IF EXISTS jpa_user_obtained_achievements_projection;
# CREATE TABLE jpa_user_obtained_achievements_projection (
#                                                            record_id VARCHAR(36) PRIMARY KEY,
#                                                            user_id VARCHAR(36),
#                                                            achievement_id VARCHAR(36),
#                                                            game_id VARCHAR(36)
# );
#
# DROP TABLE IF EXISTS jpa_responses;
# CREATE TABLE jpa_responses (
#                                id VARCHAR(36) PRIMARY KEY,
#                                response TEXT,
#                                response_time TIMESTAMP
# );
#
# DROP TABLE IF EXISTS jpa_requests;
# CREATE TABLE jpa_requests (
#                               id VARCHAR(36) PRIMARY KEY,
#                               question TEXT,
#                               request_time TIMESTAMP
# );
#
#
#
# -- Insert data into the 'player' table
# INSERT INTO player (id, username)
# VALUES
#     ('2132153f-7dd0-455a-a26c-963df4ea6ec0', 'hamed'),
#     ('fc093084-4faa-40ea-9295-bf5ae4e6e092', 'nicolas');
#
#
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
# INSERT INTO jpa_users (
#     user_id, birth_date, country, email, first_name, games_lost,games_played, games_won, gender, last_name, rating, username)
# VALUES
#     (
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
#         '1990-05-15',
#         'Iran',
#         'hamed@example.com',
#         'Hamed',
#         10,
#         50,
#         40,
#         'MALE',
#         'Mahdavi',
#         4.5,
#         'hamed'
#     ),
#     (
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
#         '1985-08-20',
#         'Venezuela',
#         'nicolas@example.com',
#         'Nicolas',
#         20,
#         100,
#         80,
#         'MALE',
#         'Lorenzo',
#         4.8,
#         'nicolas'
#     );
#
#
# -- Insert data into the 'jpa_user_shopping_activity' table
# INSERT INTO jpa_user_shopping_activity (id, age_limit, date, description, game_id, game_name, genre, price, user_id)
# VALUES
#     (
#         'a27675f4-4d08-490d-a3a6-45b179aedbb1',
#         12,
#         '2022-11-01 12:00:00',
#         'Purchased BattleShip game',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
#         'BattleShip',
#         'STRATEGY',
#         29.99,
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0'
#     ),
#     (
#         'b37885f4-6e09-4a9e-b5a7-55b189cdebc2',
#         12,
#         '2022-11-01 12:05:00',
#         'Purchased BattleShip game',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
#         'BattleShip',
#         'STRATEGY',
#         29.99,
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092'
#     );
#
# -- Insert data into the 'jpa_user_friendship_activity' table
# INSERT INTO jpa_user_friendship_activity (id, invitee_id, inviter_id, timestamp)
# VALUES
#     (
#         'a1b2c3d4-e5f6-7890-abcd-1234567890ab',
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
#         '2024-12-26 12:00:00'
#     ),
#     (
#         'b2c3d4e5-f6a7-8901-cdef-2345678901bc',
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
#         '2024-12-26 12:05:00'
#     );
#
# -- Insert data into the 'jpa_achievements' table
# INSERT INTO jpa_achievements (
#     id, game_id, game_name, name, description, criteria, reward_points
# )
# VALUES
#     (
#         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
#         'BattleShip',
#         'First Victory',
#         'Win your first game of Battleship.',
#         '{
#             "criteria": [
#                 {"key": "win", "operator": "==", "value": true},
#                 {"key": "misses", "operator": "<=", "value": 0},
#                 {"key": "hits", "operator": ">=", "value": 1},
#                 {"key": "duration", "operator": "<=", "value": 300}
#             ]
#         }',
#         10
#     );
#
#
# -- Insert data into the 'game' table
# INSERT INTO game (id, game_name, routing_key, url)
# VALUES
#     (
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab',
#         'BattleShip',
#         'battleship',
#         'https://gray-pond-06ad62603.4.azurestaticapps.net'
#     );
#
# -- Insert data into the 'player_game' table
# INSERT INTO player_game (player_id, game_id)
# VALUES
#     (
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab'
#     ),
#     (
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab'
#     );
#
# INSERT INTO jpa_user_achievement_activity (activity_id, ach_id, ach_name, game_name, image_url, is_locked, ach_points, timestamp, player_id)
# VALUES
#     (
#         '109130e4-8653-4451-9175-64a5860096a3',
#         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
#         'First Victory', -- Achievement Name
#         'BattleShip', -- Game Name
#         'https://example.com/first-victory.png', -- Image URL
#         1, -- Is Locked
#         10, -- Achievement Points
#         '2024-12-26 12:00:00', -- Timestamp
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0' -- Player ID (Hamed)
#     ),
#     (
#         '42aeddb3-84f7-4c3a-859a-e43ae1669304',
#         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
#         'First Victory', -- Achievement Name
#         'BattleShip', -- Game Name
#         'https://example.com/first-victory.png', -- Image URL
#         1, -- Is Locked
#         10, -- Achievement Points
#         '2024-12-26 12:05:00', -- Timestamp
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092' -- Player ID (Nicolas)
#     );
#
# INSERT INTO jpa_user_obtained_achievements_projection (record_id, user_id, achievement_id, game_id)
# VALUES
#     (
#         'f46c4e27-d4fa-41d1-af6f-9ed60bfcca10', -- Record ID
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0', -- User ID (Hamed)
#         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab'  -- Game ID
#     ),
#     (
#         '05ca85c0-2d98-4212-8482-7539384b28ef', -- Record ID
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092', -- User ID (Nicolas)
#         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- Achievement ID
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab'  -- Game ID
#     );
#
# INSERT INTO jpa_achievement_minimal_in_user (id, name, game_name, description, points)
# VALUES
#     (
#         '7d29cd1b-23ac-41cb-8ca2-ce43b509c287', -- ID
#         'First Victory', -- Name
#         'BattleShip', -- Game Name
#         'Win your first game of Battleship.', -- Description
#         10 -- Points
#     );
#
#
# -- -- Re-enable foreign key checks
# SET @sql = N'';
# --
# -- -- Generate SQL to enable all constraints
# SELECT @sql = @sql + 'ALTER TABLE ' + QUOTENAME(TABLE_SCHEMA) + '.' + QUOTENAME(TABLE_NAME) + ' WITH CHECK CHECK CONSTRAINT ALL; '
# FROM INFORMATION_SCHEMA.TABLES
# WHERE TABLE_TYPE = 'BASE TABLE';
# --
# EXEC sp_executesql @sql;
# --
# -- -- Commit the transaction
# COMMIT TRANSACTION MyTransaction;
#
