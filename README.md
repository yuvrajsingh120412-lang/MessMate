# MessMate — Mess Food Feedback & Rating System

MessMate is a responsive campus dining dashboard where students can explore the daily menu, rate meals, and read feedback. The included browser demo runs without a server and persists menu edits and feedback in local storage. A Spring Boot REST API, JPA models, and MySQL schema are included for a local Java backend.

## Features

- Student and administrator demo sign in
- Breakfast, lunch, snacks, and dinner menu cards with food photography
- Five required ratings per meal: Taste, Food Quality, Hygiene, Quantity, and Overall Experience
- Optional comments, one rating per student/meal/day, and editing your own daily rating
- Feedback list with meal filters and newest/highest sorting
- Analytics with meal averages, rating distribution, and a 7 day trend chart
- Admin tools to add, edit, and remove meals and review low ratings/comments
- Search, dark appearance, profile page, responsive sidebar, and toast messages
- Browser local storage for the frontend demo
- Java 17 / Spring Boot REST API, JPA entities, MySQL schema and sample rows

## Technologies

- Frontend: HTML, CSS, JavaScript
- Backend: Java 17, Spring Boot 3, Spring Data JPA, Maven
- Database: MySQL 8+

## Demo credentials

| Role | Email | Password |
| --- | --- | --- |
| Student | student@messmate.com | student123 |
| Admin | admin@messmate.com | admin123 |

The browser demo keeps its session in `sessionStorage`; its menu and feedback data stay in `localStorage`. Use the **Quick demo** button to sign in as a student.

## Run the website

Open `index.html` directly in a modern browser. Internet access is used for Google Fonts and Unsplash food photographs; menu cards include a fallback photograph if an image fails. The static frontend works without MySQL or Maven.

## Run the Java API

1. Install Java 17+, Maven 3.9+, and MySQL 8+.
2. Create the schema and sample menu/users by running `database/schema.sql` in MySQL. The script creates the `messmate` database.
3. From this folder, start the API:

   ```bash
   mvn spring-boot:run
   ```

   Defaults are `jdbc:mysql://localhost:3306/messmate`, username `root`, and an empty password. Override them with `DB_URL`, `DB_USER`, and `DB_PASSWORD` environment variables.

4. The API listens on `http://localhost:8080`. Example routes:

   - `POST /api/auth/login` with `{"email":"student@messmate.com","password":"student123"}`
   - `GET /api/meals?today=true`
   - `POST /api/feedback` with `studentId`, `mealId`, all five `ratings`, and optional `comment`
   - `GET /api/feedback?category=Lunch`
   - `POST /api/meals`, `PUT /api/meals/{id}`, `DELETE /api/meals/{id}`

The HTML demo currently uses local storage and does not call the API. The API is provided as the Java/MySQL integration layer for extending the project; connect the frontend to these routes to share data between browsers. Demo passwords are plain text for this classroom sample only; use password hashing and proper authorization before deploying a real service.

## OOP concepts in the Java code

- **Encapsulation:** JPA model fields are private and exposed with getters/setters.
- **Inheritance:** abstract `User` is extended by `Student` and `Admin`.
- **Polymorphism:** `Student` and `Admin` override `getRole()`.
- **Abstraction:** `User` is abstract; service classes keep persistence and validation logic out of the REST controller.

## Project structure

```text
messmate/
├── index.html
├── styles.css
├── app.js
├── pom.xml
├── database/schema.sql
└── src/main/
    ├── java/com/messmate/app/
    │   ├── MainApplication.java
    │   ├── controller/ApiController.java
    │   ├── model/{User,Student,Admin,Meal,Feedback,Rating}.java
    │   ├── repository/
    │   └── service/{MealService,FeedbackService,UserService}.java
    └── resources/application.properties
```

## Screenshots

Open `index.html` to view the dashboard. (Screenshots can be added here after capturing the app in a browser.)
