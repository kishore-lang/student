-- seed a language and a user and a course
INSERT INTO language (name, code, description) VALUES ('English', 'en', 'English language');

INSERT INTO users (name, email, password, profile_picture, language_id) VALUES ('Test User', 'test@example.com', 'password', NULL, 1);

INSERT INTO course (title, description, level, language_id) VALUES ('Intro to Java', 'Basic Java course', 'Beginner', 1);

INSERT INTO enrollment (user_id, course_id, progress_percentage, enrollment_date) VALUES (1, 1, 0.0, CURRENT_DATE());

INSERT INTO learning_goal (goal_name, target_completion_date, user_id) VALUES ('Finish Java course', DATEADD('DAY', 30, CURRENT_DATE()), 1);
