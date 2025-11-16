CREATE TABLE language (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  code VARCHAR(50),
  description VARCHAR(1024)
);

CREATE TABLE course (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255),
  description VARCHAR(1024),
  level VARCHAR(50),
  language_id BIGINT,
  CONSTRAINT fk_course_language FOREIGN KEY (language_id) REFERENCES language(id)
);

CREATE TABLE users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(255),
  email VARCHAR(255),
  password VARCHAR(255),
  profile_picture VARCHAR(512),
  language_id BIGINT,
  CONSTRAINT fk_users_language FOREIGN KEY (language_id) REFERENCES language(id)
);

CREATE TABLE learning_goal (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  goal_name VARCHAR(255),
  target_completion_date DATE,
  user_id BIGINT,
  CONSTRAINT fk_learning_goal_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE enrollment (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT,
  course_id BIGINT,
  progress_percentage DOUBLE,
  enrollment_date DATE,
  CONSTRAINT fk_enroll_user FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_enroll_course FOREIGN KEY (course_id) REFERENCES course(id)
);
