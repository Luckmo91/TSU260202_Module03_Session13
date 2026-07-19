CREATE DATABASE Students; 
CREATE TABLE Students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);
DELIMITER//DELIMITER //students
CREATE PROCEDURE get_all_students()
BEGIN
    SELECT * FROM Students;
END //students

-- 2.2. Thêm mới sinh viên vào bảng
CREATE PROCEDURE add_student(
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
    INSERT INTO Students (full_name, date_of_birth, email) 
    VALUES (in_full_name, in_date_of_birth, in_email);
END //

-- 2.3. Cập nhật thông tin sinh viên
CREATE PROCEDURE update_student(
    IN in_id INT,
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
    UPDATE Students 
    SET full_name = in_full_name, 
        date_of_birth = in_date_of_birth, 
        email = in_email
    WHERE student_id = in_id;
END //

-- 2.4. Tìm kiếm sinh viên theo id
CREATE PROCEDURE find_student_by_id(
    IN in_id INT
)
BEGIN
    SELECT * FROM Students 
    WHERE student_id = in_id;
END //

-- 2.5. Xóa sinh viên theo id
CREATE PROCEDURE delete_student(
    IN in_id INT
)
BEGIN
    DELETE FROM Students 
    WHERE student_id = in_id;
END //
DELIMITER ;