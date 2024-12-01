ALTER TABLE jpa_achievements MODIFY criteria LONGTEXT;


INSERT INTO jpa_users (
    user_id, birth_date, games_lost, games_played, games_won, rating,
    country, email, first_name, gender, last_name, username
)
VALUES
    ('123e4567-e89b-12d3-a456-426614174001', '1990-05-15', 10, 50, 40, 4.5,
     'USA', 'johndoe@example.com', 'John', 'MALE', 'Doe', 'johndoe'),
    ('123e4567-e89b-12d3-a456-426614174002', '1985-08-22', 20, 100, 80, 4.8,
     'Canada', 'janedoe@example.com', 'Jane', 'FEMALE', 'Doe', 'janedoe'),
    ('123e4567-e89b-12d3-a456-426614174003', '2000-12-10', 15, 75, 60, 4.6,
     'UK', 'alexsmith@example.com', 'Alex', 'NON_BINARY', 'Smith', 'alexsmith');




INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name)
VALUES
    (12, 29.99, 4.5, '2022-10-15', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'A thrilling game of strategy and wit.', 'STRATEGY', 'BattlShip'),
    (8, 19.99, 4.8, '2021-05-20', '2b3c4d5e-6789-01ab-cdef-2345678901bc', 'Fun for the whole family, solve mysteries and clues.', 'PUZZLE', 'Clue');



INSERT INTO jpa_achievements (id, game_id, game_name, name, description, criteria, reward_points, icon_url)
VALUES
    ('a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890',
     '1a2b3c4d-5678-90ab-cdef-1234567890ab',
        'BattlShip',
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
     'https://example.com/icons/master_tactician.png' -- Icon URL
    );
