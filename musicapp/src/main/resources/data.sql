-- password = admin123 (BCrypt)
INSERT INTO users (username, password, role)
VALUES ('admin',
        '$2a$10$7wVhxwFvZCGPn2jCNV3cfuBPcN6HiFtxsZQdTH0olx0jSmkNwzTkG',
        'ADMIN');

-- remove the id column entirely; let the DB assign it
INSERT INTO song (title, artist, genre) VALUES ('Shape of You','Ed Sheeran','Pop');
INSERT INTO song (title, artist, genre) VALUES ('Blinding Lights','The Weeknd','R&B');

--UPDATE users
--SET password = '$2a$10$2mPVZeH.SGQ8vGo4PQcMiOEBkRSTS7Q5i9K6v1fHmcUSjt/JDCAWK'
--WHERE username = 'admin';