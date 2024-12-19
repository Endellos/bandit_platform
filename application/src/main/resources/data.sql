# ALTER TABLE jpa_achievements MODIFY COLUMN criteria LONGTEXT;
#
# -- Batched insert for jpa_users
# INSERT INTO jpa_users (
#     user_id, birth_date, games_lost, games_played, games_won, rating,
#     country, email, first_name, gender, last_name, username
# )
# VALUES
#     ('123e4567-e89b-12d3-a456-426614174001', '1990-05-15', 10, 50, 40, 4.5, 'USA', 'johndoe@example.com', 'John', 'MALE', 'Doe', 'johndoe'),
#     ('123e4567-e89b-12d3-a456-426614174002', '1985-08-22', 20, 100, 80, 4.8, 'Canada', 'janedoe@example.com', 'Jane', 'FEMALE', 'Doe', 'janedoe'),
#     ('123e4567-e89b-12d3-a456-426614174003', '2000-12-10', 15, 75, 60, 4.6, 'UK', 'alexsmith@example.com', 'Alex', 'NON_BINARY', 'Smith', 'alexsmith');
#
# -- Batched insert for jpa_game
# INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name, url)
# VALUES
#     (12, 29.99, 4.5, '2022-10-15', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'A thrilling game of strategy and wit', 'STRATEGY', 'BattleShip', 'https://battleship.com'),
#     (8, 19.99, 4.8, '2021-05-20', '2b3c4d5e-6789-01ab-cdef-2345678901bc', 'Fun for the whole family, solve mysteries and clues.', 'PUZZLE', 'Clue', 'https://clue.com');
#
# -- Batched insert for jpa_achievements
# INSERT INTO jpa_achievements (id, game_id, game_name, name, description, criteria, reward_points)
# VALUES
#     ('a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'First Victory', 'Win your first game of Battleship.','{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":0},{"key":"hits","operator":">=","value":1},{"key":"duration","operator":"<=","value":300}]}',10),
#     ('c3d4e5f6-7890-ab12-cdef-34567890abcd', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'Second Victory', 'Achieve a flawless victory with outstanding performance.','{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":0},{"key":"hits","operator":">=","value":10},{"key":"duration","operator":"<=","value":250}]}',100),
#     ('d4e5f6c7-890a-bcde-f123-4567890abcde', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'Strategic Mastery', 'Demonstrate advanced strategic skills with minimal errors.','{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":5},{"key":"hits","operator":">=","value":15},{"key":"duration","operator":"<=","value":200}]}',50);
#
# -- Batched insert for jpa_achievement_minimal
# INSERT INTO jpa_achievement_minimal_in_user (points, id, description, game_name, name)
# VALUES
#     (10, 'a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890', 'Win your first game of Battleship.', 'BattleShip', 'First Victory'),
#     (100, 'c3d4e5f6-7890-ab12-cdef-34567890abcd', 'Achieve a flawless victory with outstanding performance.', 'BattleShip', 'Second Victory'),
#     (50, 'd4e5f6c7-890a-bcde-f123-4567890abcde', 'Demonstrate advanced strategic skills with minimal errors.', 'BattleShip', 'Strategic Mastery');
#
# -- Batched insert for jpa_user_shopping_activity
# INSERT INTO jpa_user_shopping_activity (age_limit, price, date, game_id, id, user_id, description, game_name, genre)
# VALUES
#     (12, 29.99, '2024-12-03 19:09:39.180909', x'1a2b3c4d567890abcdef1234567890ab', x'b4fdb45788264e06b64e47e4a7a4f68f', x'123e4567e89b12d3a456426614174001', 'A thrilling game of strategy and wit.', 'BattleShip', 'STRATEGY'),
#     (12, 29.99, '2024-12-03 19:09:39.180909', x'1a2b3c4d567890abcdef1234567890ab', x'b4fdb45788264e06b64e47e4a7a4f68b', x'123e4567e89b12d3a456426614174003', 'A thrilling game of strategy and wit.', 'BattleShip', 'STRATEGY'),
#     (8, 19.99, '2024-12-04 00:00:00', x'2b3c4d5e678901abcdef2345678901bc', x'aabbccddee11002233445566778811', x'123e4567e89b12d3a456426614174001', 'Fun for the whole family, solve mysteries and clues.', 'Clue', 'PUZZLE'),
#     (8, 19.99, '2024-12-04 00:00:00', x'2b3c4d5e678901abcdef2345678901bc', x'aabbccddee11002233445566778822', x'123e4567e89b12d3a456426614174002', 'Fun for the whole family, solve mysteries and clues.', 'Clue', 'PUZZLE'),
#     (8, 19.99, '2024-12-04 00:00:00', x'2b3c4d5e678901abcdef2345678901bc', x'aabbccddee11002233445566778833', x'123e4567e89b12d3a456426614174002', 'Fun for the whole family, solve mysteries and clues.', 'Clue', 'PUZZLE'),
#     (8, 19.99, '2024-12-04 00:00:00', x'2b3c4d5e678901abcdef2345678901bc', x'aabbccddee11002233445566778844', x'123e4567e89b12d3a456426614174003', 'Fun for the whole family, solve mysteries and clues.', 'Clue', 'PUZZLE');
#
# -- Batched insert for jpa_user_achievement_activity
# # INSERT INTO jpa_user_achievement_activity (ach_points, timestamp, ach_id, activity_id, player_id, ach_name, game_name, is_locked)
# # VALUES
# #     (10, '2024-12-03 19:15:15.438804', 'a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890', 'a247d2d0-2ca6-4a18-bb3b-d2194dca2808', '123e4567-e89b-12d3-a456-426614174001', 'First Victory', 'BattleShip', true),
# #     (10, '2024-12-03 19:15:18.614940', 'c3d4e5f6-7890-ab12-cdef-34567890abcd', 'd6cea285-7dfb-4b31-a0c5-527183a16ac7', '123e4567-e89b-12d3-a456-426614174001', 'Second Victory', 'BattleShip', true);
# #
# # -- Batched insert for jpa_user_obtained_achievements_projection
# # INSERT INTO jpa_user_obtained_achievements_projection (achievement_id, game_id, user_id, record_id)
# # VALUES
# #     (0xA1B2C3D4E5F67890AB12C3D4E5F67890, 0x1A2B3C4D567890ABCDEF1234567890AB, 0x123E4567E89B12D3A456426614174001, 'a247d2d0-2ca6-4a18-bb3b-d2194dca2808'),
# #     (0xC3D4E5F67890AB12CDEF34567890ABCD, 0x1A2B3C4D567890ABCDEF1234567890AB, 0x123E4567E89B12D3A456426614174001, 'd6cea285-7dfb-4b31-a0c5-527183a16ac7');
#
# -- Batched insert for jpa_user_friendship_activity
# INSERT INTO jpa_user_friendship_activity (timestamp, id, invitee_id, inviter_id)
# VALUES
#     ('2024-12-04 01:35:24.742820', X'15615ACD5BAD4F648E23E8A5C5453A99', X'123E4567E89B12D3A456426614174003', X'123E4567E89B12D3A456426614174001'),
#     ('2024-12-04 00:00:00', X'FFEEDDCCBBAA00998877665544332211', X'123E4567E89B12D3A456426614174002', X'123E4567E89B12D3A456426614174001'),
#     ('2024-12-04 00:00:00', X'FFEEDDCCBBAA00998877665544332222', X'123E4567E89B12D3A456426614174001', X'123E4567E89B12D3A456426614174002'),
#     ('2024-12-04 00:00:00', X'FFEEDDCCBBAA00998877665544332233', X'123E4567E89B12D3A456426614174003', X'123E4567E89B12D3A456426614174002'),
#     ('2024-12-04 00:00:00', X'FFEEDDCCBBAA00998877665544332244', X'123E4567E89B12D3A456426614174002', X'123E4567E89B12D3A456426614174003'),
#     ('2024-12-04 00:00:00', X'FFEEDDCCBBAA00998877665544332255', X'123E4567E89B12D3A456426614174001', X'123E4567E89B12D3A456426614174003');
