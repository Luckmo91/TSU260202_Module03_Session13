CREATE DATABASE movies ;
TRUNCATE TABLE movies;
CREATE TABLE movies (
    id  INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    actor VARCHAR(255),
    releaseDate DATE NOT NULL 
) ;
-- Thêm phim mới (addMovie)
DELIMITER //
CREATE PROCEDURE add_movies(
    IN p_title VARCHAR(255),
    IN p_actor VARCHAR(255),
    IN p_year DATE
)
BEGIN
    INSERT INTO movies (title, actor, releaseDate)
    VALUES (p_title, p_actor, p_year);
END //
DELIMITER ;

-- Liệt kê danh sách phim (listMovies)
DELIMITER //
CREATE PROCEDURE get_all_movies()
BEGIN
    SELECT id, title, actor, releaseDate FROM movies;
END //
DELIMITER ;

-- Cập nhật thông tin phim (updateMovie)
DELIMITER //
CREATE PROCEDURE update_movies(
    IN p_id INT,
    IN p_title VARCHAR(255),
    IN p_actor VARCHAR(255),
    IN p_year DATE
)
BEGIN
    UPDATE movies
    SET title = p_title, actor = p_actor, releaseDate = p_year
    WHERE id = p_id;
END //
DELIMITER ;

-- Xóa phim theo ID (deleteMovie)
DELIMITER //
CREATE PROCEDURE delete_movies(
    IN p_id INT
)
BEGIN
    DELETE FROM movies WHERE id = p_id;
END //
DELIMITER ;

DELIMITER //
CREATE PROCEDURE find_movies_by_id(
    IN in_id INT
)
BEGIN
    SELECT * FROM movies 
    WHERE id = in_id;
END //
DELIMITER ;
