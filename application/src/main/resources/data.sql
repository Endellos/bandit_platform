# ALTER TABLE jpa_user_shopping_activity
#     MODIFY COLUMN game_id VARCHAR(36) NOT NULL;
#
#
# INSERT INTO player (id, username)
# VALUES ('2132153f-7dd0-455a-a26c-963df4ea6ec0', 'hamed'),
#        ('fc093084-4faa-40ea-9295-bf5ae4e6e092', 'nicolas');
#
#
# INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name)
# VALUES (12, 29.99, 4.5, '2022-10-15', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'A thrilling game of strategy and wit',
#         'STRATEGY', 'BattleShip');
#
#
# # INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name)
# # VALUES (0, 0.00, 5.0, '2024-01-01', '2b3c4d5e-6789-01ab-cdef-2345678901bc', 'An introductory game to welcome new players into the gaming world', 'CASUAL', 'Hello World');
#
#
# INSERT INTO jpa_users (user_id, birth_date, country, email, first_name, games_lost, games_played, games_won, gender,
#                        last_name, rating, username)
# VALUES ('2132153f-7dd0-455a-a26c-963df4ea6ec0', '1990-05-15', 'Iran', 'hamed@example.com', 'Hamed', 10, 50, 40, 'MALE',
#         'Mahdavi', 4.5, 'hamed'),
#        ('fc093084-4faa-40ea-9295-bf5ae4e6e092', '1985-08-20', 'Venezuela', 'nicolas@example.com', 'Nicolas', 20, 100,
#         80, 'MALE', 'Lorenzo', 4.8, 'nicolas');
#
#
#
# INSERT INTO jpa_user_shopping_activity (id, age_limit, date, description, game_id, game_name, genre, price, user_id)
# VALUES ('a1b2c3d4e5f67890abcd1234567890ef', 12, '2022-11-01 12:00:00', 'Purchased BattleShip game',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'STRATEGY', 29.99, '2132153f-7dd0-455a-a26c-963df4ea6ec0'),
#        ('f1e2d3c4b5a67890cdef2345678901bc', 12, '2022-11-01 12:05:00', 'Purchased BattleShip game',
#         '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'STRATEGY', 29.99, 'fc093084-4faa-40ea-9295-bf5ae4e6e092');
#
#
# INSERT INTO jpa_user_friendship_activity (id, invitee_id, inviter_id, timestamp)
# VALUES ('a1b2c3d4-e5f6-7890-abcd-1234567890ab', '2132153f-7dd0-455a-a26c-963df4ea6ec0',
#         'fc093084-4faa-40ea-9295-bf5ae4e6e092', '2024-12-26 12:00:00'),
#        ('b2c3d4e5-f6a7-8901-cdef-2345678901bc', 'fc093084-4faa-40ea-9295-bf5ae4e6e092',
#         '2132153f-7dd0-455a-a26c-963df4ea6ec0', '2024-12-26 12:05:00');
#
#
# INSERT INTO jpa_achievements (id, game_id, game_name, name, description, criteria, reward_points)
# VALUES ('a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'First Victory',
#         'Win your first game of Battleship.',
#         '{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":0},{"key":"hits","operator":">=","value":1},{"key":"duration","operator":"<=","value":300}]}',
#         10),
#        ('c3d4e5f6-7890-ab12-cdef-34567890abcd', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'Second Victory',
#         'Achieve a flawless victory with outstanding performance.',
#         '{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":0},{"key":"hits","operator":">=","value":10},{"key":"duration","operator":"<=","value":250}]}',
#         100),
#        ('d4e5f6c7-890a-bcde-f123-4567890abcde', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip',
#         'Strategic Mastery', 'Demonstrate advanced strategic skills with minimal errors.',
#         '{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":5},{"key":"hits","operator":">=","value":15},{"key":"duration","operator":"<=","value":200}]}',
#         50),
#        ('e5f6c7d8-90ab-cdef-1234-567890abcdef', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'Tactician',
#         'Win a game with at least 20 hits and less than 3 misses.',
#         '{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":2},{"key":"hits","operator":">=","value":20},{"key":"duration","operator":"<=","value":300}]}',
#         75),
#        ('f6c7d890-abcd-ef12-3456-7890abcdef12', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'Time Warrior',
#         'Win a game in under 2 minutes with fewer than 5 misses.',
#         '{"criteria":[{"key":"win","operator":"==","value":true},{"key":"misses","operator":"<=","value":4},{"key":"hits","operator":">=","value":15},{"key":"duration","operator":"<=","value":120}]}',
#         150);
#
#
# INSERT INTO game (id, game_name, routing_key, url)
# VALUES ('1a2b3c4d-5678-90ab-cdef-1234567890ab', 'BattleShip', 'battleship.routing.key',
#         'https://example.com/battleship');
#
#
#
# INSERT INTO player_game (player_id, game_id)
# VALUES ('2132153f-7dd0-455a-a26c-963df4ea6ec0', '1a2b3c4d-5678-90ab-cdef-1234567890ab'),
#        ('fc093084-4faa-40ea-9295-bf5ae4e6e092', '1a2b3c4d-5678-90ab-cdef-1234567890ab');
