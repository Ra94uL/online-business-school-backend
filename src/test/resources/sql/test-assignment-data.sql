INSERT INTO Course
(course_id, course_code, title, description, duration, price)
VALUES
    (100, 'TEST100', 'Business Management', 'Test course', 6, 200);

INSERT INTO CourseModule
(module_id, title, description, sequence_number, course_id)
VALUES
    (100, 'Business Basics', 'First module', 1, 100),
    (101, 'Marketing', 'Second module', 2, 100),
    (102, 'Finance', 'Module without assignments', 3, 100);

INSERT INTO Assignment
(assignment_id, title, description, due_date, module_id)
VALUES
    (100, 'Assignment without due date', 'No deadline', NULL, 100),
    (101, 'Assignment with due date', 'Has a deadline', '2026-12-31', 100),
    (102, 'Other module assignment', 'Belongs to another module', '2026-12-31', 101);
