INSERT INTO OWNERS (id, name, email, password_hash, created_at) VALUES
 (1, 'Demo Owner', 'owner@example.com', '$2a$10$gZ7xkA0rQ0tJmB8qvS2t2ea6JwzY9z7sX0yUO6X9WwzJ2nH0D05tG', CURRENT_TIMESTAMP);
-- password = owner123

INSERT INTO APPLICATIONS (id, owner_id, name, description, genre, visible, avg_rating_cached, created_at) VALUES
 (101, 1, 'Calm Notes', 'Simple note taking app', 'productivity', true, 4.2, CURRENT_TIMESTAMP),
 (102, 1, 'Zen Racer', 'Arcade racing game', 'game', true, 4.0, CURRENT_TIMESTAMP),
 (103, 1, 'Hidden App', 'Invisible to users', 'utility', false, 0.0, CURRENT_TIMESTAMP);
