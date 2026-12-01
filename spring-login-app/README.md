# Nova – Spring Boot Login Application

A small, responsive login application built with Java 17, Spring Boot, Spring MVC and Thymeleaf. The login page is styled to follow the supplied reference, with a welcome dashboard after successful sign-in.

## Demo credentials

- **Username:** `admin`
- **Password:** `admin123`

## Requirements

- Java 17 or later
- Maven 3.6+ (or use the Maven wrapper if you add one)

## Run locally

From this directory:

```bash
mvn spring-boot:run
```

Or package and run the executable JAR:

```bash
mvn clean package
java -jar target/spring-login-app-1.0.0.jar
```

Open **http://localhost:8080** in your browser.

## Application flow

1. Visit `/` to open the login page.
2. Enter the demo credentials above.
3. On successful login, the app redirects to `/dashboard`.
4. Use **Sign out** to invalidate the session and return to the login page.
5. Selecting **Remember me** extends the server session timeout to seven days; otherwise it is 30 minutes.

## Project structure

```text
src/main/java/com/example/loginapp/
  LoginAppApplication.java
  controller/AuthController.java
src/main/resources/
  application.properties
  templates/login.html
  templates/dashboard.html
  static/css/style.css
```

## Important security note

This is a learning/demo application. Credentials are configured in `application.properties` and compared directly for simplicity. Do not use this authentication approach in production. A production application should use Spring Security, securely hashed passwords (for example BCrypt), CSRF protection, HTTPS, and a proper user store. Change the demo credentials before exposing the app to any network.
