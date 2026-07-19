CALL add_student('Nguyen Van A', '2002-05-15', 'vana@email.com');
CALL add_student('Tran Thi B', '2003-09-20', 'thib@email.com');
CALL get_all_students();
CALL find_student_by_id(1);
CALL update_student(1, 'Nguyen Van A Chinh Sua', '2002-05-15', 'vanachinhsua@email.com');
CALL delete_student(2);
CALL get_all_students();