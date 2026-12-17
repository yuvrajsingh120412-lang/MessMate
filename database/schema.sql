CREATE DATABASE IF NOT EXISTS messmate CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE messmate;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_type VARCHAR(20) NOT NULL,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(140) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  student_number VARCHAR(50) NULL,
  department VARCHAR(100) NULL
);
CREATE TABLE IF NOT EXISTS meals (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(80) NOT NULL,
  category VARCHAR(30) NOT NULL,
  menu_items VARCHAR(500) NOT NULL,
  image_url VARCHAR(500),
  serving_time VARCHAR(80),
  meal_date DATE NOT NULL
);
CREATE TABLE IF NOT EXISTS feedback (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  student_id BIGINT NOT NULL,
  meal_id BIGINT NOT NULL,
  feedback_date DATE NOT NULL,
  comment VARCHAR(1000),
  CONSTRAINT uq_feedback_user_meal_day UNIQUE(student_id, meal_id, feedback_date),
  CONSTRAINT fk_feedback_student FOREIGN KEY(student_id) REFERENCES users(id),
  CONSTRAINT fk_feedback_meal FOREIGN KEY(meal_id) REFERENCES meals(id)
);
CREATE TABLE IF NOT EXISTS ratings (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  feedback_id BIGINT NOT NULL,
  category VARCHAR(30) NOT NULL,
  score INT NOT NULL CHECK (score BETWEEN 1 AND 5),
  CONSTRAINT uq_rating_category UNIQUE(feedback_id, category),
  CONSTRAINT fk_rating_feedback FOREIGN KEY(feedback_id) REFERENCES feedback(id) ON DELETE CASCADE
);

INSERT IGNORE INTO users(id,user_type,name,email,password,student_number) VALUES
 (1,'STUDENT','Alex Morgan','student@messmate.com','student123','DEMO-001');
INSERT IGNORE INTO users(id,user_type,name,email,password,department) VALUES
 (2,'ADMIN','Priya Sharma','admin@messmate.com','admin123','Mess Administration');
INSERT INTO meals(name,category,menu_items,image_url,serving_time,meal_date)
SELECT 'Breakfast','Breakfast','Poha, Idli, Paratha, Tea','https://images.unsplash.com/photo-1525351484163-7529414344d8?auto=format&fit=crop&w=700&q=82','7:30 — 9:30 AM',CURRENT_DATE()
WHERE NOT EXISTS(SELECT 1 FROM meals WHERE category='Breakfast' AND meal_date=CURRENT_DATE());
INSERT INTO meals(name,category,menu_items,image_url,serving_time,meal_date)
SELECT 'Lunch','Lunch','Rice, Dal, Roti, Seasonal vegetables, Salad','https://images.unsplash.com/photo-1547592180-85f173990554?auto=format&fit=crop&w=700&q=82','12:30 — 2:30 PM',CURRENT_DATE()
WHERE NOT EXISTS(SELECT 1 FROM meals WHERE category='Lunch' AND meal_date=CURRENT_DATE());
INSERT INTO meals(name,category,menu_items,image_url,serving_time,meal_date)
SELECT 'Evening snacks','Snacks','Samosa, Sandwich, Tea, Biscuits','https://images.unsplash.com/photo-1601050690597-df0568f70950?auto=format&fit=crop&w=700&q=82','4:30 — 6:00 PM',CURRENT_DATE()
WHERE NOT EXISTS(SELECT 1 FROM meals WHERE category='Snacks' AND meal_date=CURRENT_DATE());
INSERT INTO meals(name,category,menu_items,image_url,serving_time,meal_date)
SELECT 'Dinner','Dinner','Roti, Rice, Paneer curry, Dal, Salad','https://images.unsplash.com/photo-1547592180-85f173990554?auto=format&fit=crop&w=700&q=82','7:30 — 9:30 PM',CURRENT_DATE()
WHERE NOT EXISTS(SELECT 1 FROM meals WHERE category='Dinner' AND meal_date=CURRENT_DATE());
