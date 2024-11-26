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



-- Insert into the `game` table
INSERT INTO jpa_game (age_limit, price, rating, release_date, id, description, genre, name)
VALUES
    (12, 29.99, 4.5, '2022-10-15', '1a2b3c4d-5678-90ab-cdef-1234567890ab', 'A thrilling game of strategy and wit.', 'STRATEGY', 'Catan'),
    (8, 19.99, 4.8, '2021-05-20', '2b3c4d5e-6789-01ab-cdef-2345678901bc', 'Fun for the whole family, solve mysteries and clues.', 'PUZZLE', 'Clue');



INSERT INTO jpa_achievements (id,
                          game_id,
                          name,
                          description,
                          wins_required,
                          rounds_required,
                          reward_points,
                          icon_url)
VALUES ('a1b2c3d4-e5f6-7890-ab12-c3d4e5f67890', -- First Victory
        '1a2b3c4d-5678-90ab-cdef-1234567890ab',
        'First Victory',
        'Win your first game of Caton.',
        1,
        1,
        10,
        'https://example.com/icons/first_victory.png'),

       ('b2c3d4e5-f6a7-8901-bc23-d4e5f67890ab', -- Veteran Player
        '1a2b3c4d-5678-90ab-cdef-1234567890ab',
        'Veteran Player',
        'Play 100 games of Caton.',
        3,
        5, -- rounds_required
        50,
        'https://example.com/icons/veteran_player.png'),

       ('c3d4e5f6-a7b8-9012-cd34-e5f67890abcd', -- Champion
        '1a2b3c4d-5678-90ab-cdef-1234567890ab',
        'Champion',
        'Win 50 games of Caton.',
        5,
        10,
        100,
        'https://example.com/icons/champion.png');



INSERT INTO user_games_activity (
    activity_id,
    user_id,
    game_id,
    game_result,
    activity_date,
    duration,
    number_of_moves
) VALUES (
             UUID(), -- Generates a new UUID for activity_id
             UNHEX(REPLACE('123e4567-e89b-12d3-a456-426614174003', '-', '')), -- user_id
             UNHEX(REPLACE('1a2b3c4d-5678-90ab-cdef-1234567890ab', '-', '')), -- game_id
             'WIN', -- game_result (user won the game)
             NOW(), -- activity_date (current timestamp)
             300, -- duration in seconds (example value)
             20 -- number_of_moves (example value)
         );
