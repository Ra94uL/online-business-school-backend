-- Shared fixtures for integration tests on the migrated test database.
-- Load with @Sql("/sql/test-database-data.sql") in a transactional test.

INSERT INTO Role (role_id, role_name)
VALUES (100, 'ADMIN'), (101, 'TEACHER'), (102, 'STUDENT');

INSERT INTO Account (account_id, email, password_hash)
VALUES
    (100, 'admin@example.test', 'fixture-admin-hash'),
    (101, 'teacher@example.test', 'fixture-teacher-hash'),
    (102, 'student@example.test', 'fixture-student-hash'),
    (103, 'employee@example.test', 'fixture-employee-hash');

INSERT INTO AccountRole (account_id, role_id)
VALUES (100, 100), (101, 101), (102, 102), (103, 102);

INSERT INTO Administrator (admin_id, name, phone_number, account_id)
VALUES (100, 'Alex Admin', '5550100', 100);

INSERT INTO Teacher (teacher_id, name, phone_number, subject, country, account_id)
VALUES (100, 'Taylor Teacher', '5550101', 'Business Management', 'Sweden', 101);
INSERT INTO Course (course_id,course_code,title,description,duration,price,image_url)
VALUES (2,'BM2','business management','Business management provides you with a broad foundation in
business administration, leadership, strategy, organization, and marketing.',6,'200','testLink');

INSERT INTO Course
(course_id, course_code, title, description, duration, price)
VALUES
    (100, 'TEST100', 'Business Management', 'Test course', 6, 200),
    (101, 'TEST101', 'Project Management',  'Course with two modules',   4, 150),
    (102, 'TEST102', 'Entrepreneurship',    'Course without modules',    3, 100);


INSERT INTO CourseModule
(module_id, title, description, sequence_number, course_id)
VALUES
    (100, 'Business Basics', 'First module', 1, 100),
    (101, 'Marketing', 'Second module', 2, 100),
    (102, 'Finance', 'Empty module', 3, 100),
    (103, 'Project Planning',  'Plan a project', 1, 101),
    (104, 'Project Delivery',  'Deliver a project', 2, 101);

INSERT INTO Lecture
(lecture_id, lecture_title, lecture_description,
 duration_minutes, lecture_sequence_number, module_id)
VALUES
    (100, 'Business Strategy', 'Test lecture', 45, 3, 100),
    (101, 'Introduction', 'Test lecture', 30, 1, 100),
    (102, 'Business Basics', 'Test lecture', 40, 2, 100),
    (103, 'Marketing Introduction', 'Test lecture', 30, 1, 101);

UPDATE Course
SET teacher_id = 100, admin_id = 100, duration_unit = 'WEEKS'
WHERE course_id IN (100, 101);

INSERT INTO CourseTeacher (course_id, teacher_id)
VALUES (100, 100), (101, 100);

INSERT INTO Company (company_id, company_name, org_number, contact_email, phone_number)
VALUES (100, 'Example Training AB', '556000-0100', 'training@example.test', '5550102');

INSERT INTO Student (student_id, name, date_of_birth, phone_number, country, admin_id, company_id, account_id)
VALUES
    (100, 'Sam Student', '1995-04-12', '5550103', 'Sweden', 100, NULL, 102),
    (101, 'Robin Employee', '1992-09-20', '5550104', 'Sweden', 100, 100, 103);

INSERT INTO Orders (order_id, order_date, company_id, student_id)
VALUES (100, '2026-01-10', NULL, 100), (101, '2026-01-11', 100, NULL);

INSERT INTO OrderItem (order_item_id, quantity, unit_price, order_id, course_id)
VALUES (100, 1, 200, 100, 100), (101, 1, 150, 101, 101);

INSERT INTO Enrollment (enrollment_id, enrollment_date, status, grade, student_id, course_id, order_item_id)
VALUES
    (100, '2026-01-12', 'Confirmed', 'PASS', 100, 100, 100),
    (101, '2026-01-12', 'Pending', NULL, 101, 101, 101);

INSERT INTO Payment (payment_id, payment_date, stats, amount, order_id)
VALUES (100, '2026-01-10', 'PAID', 200, 100), (101, '2026-01-11', 'PAID', 150, 101);
INSERT INTO Assignment
(assignment_id, title, description, due_date, module_id)
VALUES
    (100, 'Assignment without due date', 'No deadline', NULL, 100),
    (101, 'Assignment with due date', 'Has a deadline', '2026-12-31', 100),
    (102, 'Other module assignment', 'Belongs to another module', '2026-12-31', 101);

INSERT INTO Submission (submission_id, submission_description, file_reference, assignment_id, enrollment_id)
VALUES (100, 'Completed business plan', 'https://example.test/submissions/business-plan.pdf', 100, 100);

INSERT INTO Certificate (certificate_id, date_of_issue, certificate_type, enrollment_id)
VALUES (100, '2026-03-01', 'COURSE_COMPLETION', 100);
