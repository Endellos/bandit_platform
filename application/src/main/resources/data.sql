ALTER TABLE jpa_achievements MODIFY criteria LONGTEXT;
ALTER TABLE jpa_user_friendship_activity MODIFY id CHAR(36);
ALTER TABLE jpa_user_friendship_activity
    MODIFY COLUMN invitee_id CHAR(36),
    MODIFY COLUMN inviter_id CHAR(36);


INSERT INTO jpa_users (
    user_id, birth_date, games_lost, games_played, games_won, rating,
    country, email, first_name, gender, last_name, username
)
VALUES
    ('945b06c7-341b-4e07-b5de-e857d1bd052d', '1990-05-15', 10, 50, 40, 4.5,
     'USA', 'hamed.mahdavifar@student.kdg.be', 'Hamed', 'MALE', 'Mahdavi Far', 'hamed123'),
    ('123e4567-e89b-12d3-a456-426614174002', '1985-08-22', 20, 100, 80, 4.8,
     'Canada', 'janedoe@example.com', 'Jane', 'FEMALE', 'Doe', 'janedoe'),
    ('123e4567-e89b-12d3-a456-426614174003', '2000-12-10', 15, 75, 60, 4.6,
     'UK', 'alexsmith@example.com', 'Alex', 'NON_BINARY', 'Smith', 'alexsmith');

INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name)
VALUES
    (12, 29.99, 4.5, '2022-10-15', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'A thrilling game of strategy and wit', 'STRATEGY', 'BattleShip'),
    (8, 19.99, 4.8, '2021-05-20', '2b3c4d5e-6789-01ab-cdef-2345678901bc', 'Fun for the whole family, solve mysteries and clues.', 'PUZZLE', 'Clue');

INSERT INTO jpa_achievements (id, game_id, game_name, name, description, criteria, reward_points, icon_url)
VALUES
    ('a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890',
     '1a2b3c4d-5678-90ab-cdef-1234567890ab',
     'BattleShip',
     'First Victory',
     'Win your first game of Battleship.',
     '{
        "criteria": [
            { "key": "win", "operator": "==", "value": true },
            { "key": "misses", "operator": "<=", "value": 0 },
            { "key": "hits", "operator": ">=", "value": 1 },
            { "key": "duration", "operator": "<=", "value": 300 }
        ]
      }',
     10,
     'https://example.com/icons/first_victory.png');

INSERT INTO jpa_achievements (id, game_id, game_name, name, description, criteria, reward_points, icon_url)
VALUES
    ('c3d4e5f6-7890-ab12-cdef-34567890abcd',
     '1a2b3c4d-5678-90ab-cdef-1234567890ab',
     'BattleShip',
     'Second Victory',
     'Achieve a flawless victory with outstanding performance.',
     '{
       "criteria": [
            { "key": "win", "operator": "==", "value": true },
            { "key": "misses", "operator": "<=", "value": 0 },
            { "key": "hits", "operator": ">=", "value": 10 },
            { "key": "duration", "operator": "<=", "value": 250 }
        ]
      }',
     100,
     'https://example.com/icons/master_tactician.png');

INSERT INTO jpa_achievements (
    reward_points, game_id, id, criteria, description, game_name, icon_url, name
) VALUES (
             50,
             '1a2b3c4d-5678-90ab-cdef-1234567890ab',
             'd4e5f6c7-890a-bcde-f123-4567890abcde',
             '{
                 "criteria": [
                     { "key": "win", "operator": "==", "value": true },
                     { "key": "misses", "operator": "<=", "value": 5 },
                     { "key": "hits", "operator": ">=", "value": 15 },
                     { "key": "duration", "operator": "<=", "value": 200 }
                 ]
             }',
             'Demonstrate advanced strategic skills with minimal errors.',
             'BattleShip',
             'https://example.com/icons/strategic_mastery.png',
             'Strategic Mastery'
         );

INSERT INTO jpa_achievement_minimal (points, id, description, game_name, name)
VALUES
    (10,
     'a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890',
     'Win your first game of Battleship.',
     'BattleShip',
     'First Victory'),
    (100,
     'c3d4e5f6-7890-ab12-cdef-34567890abcd',
     'Achieve a flawless victory with outstanding performance.',
     'BattleShip',
     'Second Victory'),
    (50,
     'd4e5f6c7-890a-bcde-f123-4567890abcde',
     'Demonstrate advanced strategic skills with minimal errors.',
     'BattleShip',
     'Strategic Mastery');

INSERT INTO jpa_user_friendship_activity (timestamp, id, invitee_id, inviter_id)
VALUES
    ('2024-12-04 01:35:24.742820', '15615acd-5bad-4f64-8e23-e8a5c5453a99',
     '123e4567-e89b-12d3-a456-426614174003', '945b06c7-341b-4e07-b5de-e857d1bd052d');

-- Friendship between User1 and User2
INSERT INTO jpa_user_friendship_activity (timestamp, id, invitee_id, inviter_id)
VALUES
    ('2024-12-04 00:00:00', 'ffeeddcc-bbaa-0099-8877-665544332211',
     '123e4567-e89b-12d3-a456-426614174002', '945b06c7-341b-4e07-b5de-e857d1bd052d');

-- Friendship between User2 and User1
INSERT INTO jpa_user_friendship_activity (timestamp, id, invitee_id, inviter_id)
VALUES
    ('2024-12-04 00:00:00', 'ffeeddcc-bbaa-0099-8877-665544332222',
     '945b06c7-341b-4e07-b5de-e857d1bd052d', '123e4567-e89b-12d3-a456-426614174002');

-- Friendship between User2 and User3
INSERT INTO jpa_user_friendship_activity (timestamp, id, invitee_id, inviter_id)
VALUES
    ('2024-12-04 00:00:00', 'ffeeddcc-bbaa-0099-8877-665544332233',
     '123e4567-e89b-12d3-a456-426614174003', '123e4567-e89b-12d3-a456-426614174002');

-- Friendship between User3 and User2
INSERT INTO jpa_user_friendship_activity (timestamp, id, invitee_id, inviter_id)
VALUES
    ('2024-12-04 00:00:00', 'ffeeddcc-bbaa-0099-8877-665544332244',
     '123e4567-e89b-12d3-a456-426614174002', '123e4567-e89b-12d3-a456-426614174003');

-- Friendship between User3 and User1
INSERT INTO jpa_user_friendship_activity (timestamp, id, invitee_id, inviter_id)
VALUES
    ('2024-12-04 00:00:00', 'ffeeddcc-bbaa-0099-8877-665544332255',
     'e2ff6050-0f1e-43db-a716-e983c46ffaec', '123e4567-e89b-12d3-a456-426614174003');

-- Ensure mutual friendships and shopping activities
-- Game ownership and user activities have also been corrected with UUID string formatting.