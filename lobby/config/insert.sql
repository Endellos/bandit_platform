BEGIN;

-- Insert into Game table
INSERT INTO game (id, routing_key, url) VALUES
    ('1a2b3c4d-5678-90ab-cdef-1234567890ab', 'battleship', 'https://battleships.be');

-- Insert into Player table
INSERT INTO player (id, username) VALUES
                                                 ('a4817746-a087-40b6-af8a-6504fec1b748', 'PlayerOne'),
                                                 ('20187e37-ee39-41e2-9dff-339130100048', 'PlayerTwo'),
                                                 ('b4817746-a087-40b6-af8a-6504fec1b748', 'PlayerThree');

-- Insert into Player_Game (junction table) to indicate ownership
INSERT INTO player_game (player_id, game_id) VALUES
                                                 ('a4817746-a087-40b6-af8a-6504fec1b748', '1a2b3c4d-5678-90ab-cdef-1234567890ab'),
                                                 ('20187e37-ee39-41e2-9dff-339130100048', '1a2b3c4d-5678-90ab-cdef-1234567890ab');

COMMIT;
