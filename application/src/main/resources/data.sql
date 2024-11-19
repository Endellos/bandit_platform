INSERT INTO users (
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


INSERT INTO jpa_user_shopping_activity (
    id, game_id, user_id, game_name, purchase_time_stamp
)
VALUES
    ('234e4567-e89b-12d3-a456-426614174001', '345e4567-e89b-12d3-a456-426614174001', '123e4567-e89b-12d3-a456-426614174001', 'Super Adventure', '2024-11-19T12:30:00'),
    ('234e4567-e89b-12d3-a456-426614174002', '345e4567-e89b-12d3-a456-426614174002', '123e4567-e89b-12d3-a456-426614174002', 'Space Invaders', '2024-11-19T13:45:00'),
    ('234e4567-e89b-12d3-a456-426614174003', '345e4567-e89b-12d3-a456-426614174003', '123e4567-e89b-12d3-a456-426614174003', 'Mystery Quest', '2024-11-19T14:15:00');


INSERT INTO user_achievement_activity (
    id, achievement_timestamp, achievement_id, game_id, user_id, achievement_name
)
VALUES
    ('456e4567-e89b-12d3-a456-426614174001', '2024-11-19 15:00:00', '567e4567-e89b-12d3-a456-426614174001', '345e4567-e89b-12d3-a456-426614174001', '123e4567-e89b-12d3-a456-426614174001', 'First Victory'),
    ('456e4567-e89b-12d3-a456-426614174002', '2024-11-19 15:30:00', '567e4567-e89b-12d3-a456-426614174002', '345e4567-e89b-12d3-a456-426614174002', '123e4567-e89b-12d3-a456-426614174002', 'Master Explorer'),
    ('456e4567-e89b-12d3-a456-426614174003', '2024-11-19 16:00:00', '567e4567-e89b-12d3-a456-426614174003', '345e4567-e89b-12d3-a456-426614174003', '123e4567-e89b-12d3-a456-426614174003', 'Puzzle Solver');
