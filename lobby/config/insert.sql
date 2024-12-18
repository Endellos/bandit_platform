BEGIN;

-- Insert into Game table
INSERT INTO game (id, routing_key, url) VALUES
    ('1a2b3c4d-5678-90ab-cdef-1234567890ab', 'battleships', 'https://battleships.be');

-- Insert into Player table
INSERT INTO player (id, username) VALUES
                                                 ('2bedfe46-4717-40af-804b-1aa934cf8b4c', 'PlayerOne'),
                                                 ('4479aa92-507e-407b-a666-6049b3f33e67', 'PlayerTwo'),
                                                 ('b4817746-a087-40b6-af8a-6504fec1b748', 'PlayerThree');

-- Insert into Player_Game (junction table) to indicate ownership
INSERT INTO player_game (player_id, game_id) VALUES
                                                 ('2bedfe46-4717-40af-804b-1aa934cf8b4c', '1a2b3c4d-5678-90ab-cdef-1234567890ab'),
                                                 ('4479aa92-507e-407b-a666-6049b3f33e67', '1a2b3c4d-5678-90ab-cdef-1234567890ab');

COMMIT;
