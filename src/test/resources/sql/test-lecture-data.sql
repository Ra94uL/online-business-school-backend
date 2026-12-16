INSERT INTO Course
(course_id, course_code, title, description, duration, price)
VALUES
    (100, 'TEST100', 'Business Management', 'Test course', 6, 200),
    (101, 'TEST101', 'Project Management', 'Course with two modules', 4, 150),
    (102, 'TEST102', 'Entrepreneurship', 'Startup course', 3, 100),
    (103, 'TEST103', 'Other course', 'Course with one lecture', 2, 50);

INSERT INTO CourseModule
(module_id, title, description, sequence_number, course_id)
VALUES
    (100, 'Business Basics', 'Second module', 2, 100),
    (101, 'Marketing', 'First module', 1, 100),
    (102, 'Finance', 'Empty module', 3, 100),
    (103, 'Project Planning', 'Plan a project', 1, 101),
    (104, 'Project Delivery', 'Deliver a project', 2, 101),
    (105, 'Other course module', 'Module in another course', 1, 103);

INSERT INTO Lecture
(lecture_id, lecture_title, lecture_description,
 duration_minutes, lecture_sequence_number, module_id)
VALUES
    (100, 'Business Strategy', 'Test lecture', 45, 3, 100),
    (101, 'Introduction', 'Test lecture', 30, 1, 100),
    (102, 'Business Basics', 'Test lecture', 40, 2, 100),
    (103, 'Marketing Introduction', 'Test lecture', 30, 1, 101),
    (104, 'Starting a Business', 'Test lecture', 30, 1, 105);