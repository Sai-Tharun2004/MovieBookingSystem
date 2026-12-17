-- Optional sample data. Run ONLY ONCE on a fresh empty catalog.
USE movie_booking_db;
INSERT INTO movies(title,genre,language,duration,description) VALUES
('Beyond the Horizon','Adventure','English',124,'An explorer discovers a hidden valley and an unexpected friendship.'),
('Midnight Expressway','Thriller','Telugu',142,'A late-night road journey takes a surprising turn.'),
('Letters to Tomorrow','Drama','Hindi',116,'Two strangers find hope through a series of mysterious letters.');
INSERT INTO theaters(name,location) VALUES ('Aurora Cinemas','Hyderabad'),('Skyline Multiplex','Hyderabad');
INSERT INTO screens(theater_id,name,row_count,seats_per_row)
SELECT id,'Screen 1',8,10 FROM theaters WHERE name IN ('Aurora Cinemas','Skyline Multiplex');
INSERT INTO shows(movie_id,screen_id,start_time,end_time,price)
SELECT m.id,s.id,TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'11:00:00'),
 DATE_ADD(TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'11:00:00'), INTERVAL m.duration MINUTE),180
FROM movies m CROSS JOIN screens s JOIN theaters t ON t.id=s.theater_id
WHERE m.title='Beyond the Horizon' AND t.name='Aurora Cinemas';
INSERT INTO shows(movie_id,screen_id,start_time,end_time,price)
SELECT m.id,s.id,TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'15:00:00'),
 DATE_ADD(TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'15:00:00'), INTERVAL m.duration MINUTE),220
FROM movies m CROSS JOIN screens s JOIN theaters t ON t.id=s.theater_id
WHERE m.title='Midnight Expressway' AND t.name='Aurora Cinemas';
INSERT INTO shows(movie_id,screen_id,start_time,end_time,price)
SELECT m.id,s.id,TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'18:30:00'),
 DATE_ADD(TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'18:30:00'), INTERVAL m.duration MINUTE),200
FROM movies m CROSS JOIN screens s JOIN theaters t ON t.id=s.theater_id
WHERE m.title='Letters to Tomorrow' AND t.name='Skyline Multiplex';
INSERT INTO shows(movie_id,screen_id,start_time,end_time,price)
SELECT m.id,s.id,TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'14:00:00'),
 DATE_ADD(TIMESTAMP(DATE_ADD(CURDATE(),INTERVAL 1 DAY),'14:00:00'), INTERVAL m.duration MINUTE),200
FROM movies m CROSS JOIN screens s JOIN theaters t ON t.id=s.theater_id
WHERE m.title='Beyond the Horizon' AND t.name='Skyline Multiplex';
