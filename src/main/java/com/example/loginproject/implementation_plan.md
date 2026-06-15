# Implementation Plan - Spring Boot Login & Registration Application

We will build a complete, production-ready, and visually stunning Spring Boot web application that implements user registration, secure login, database storage (H2), session management, and a custom dashboard.

## User Review Required

> [!IMPORTANT]
> - **Java Version**: We will configure Maven to use Java 17+ (or Java 21) as it is the standard LTS for modern Spring Boot 3.x applications. Java 24 (which is installed on the system) is backward compatible and will run Java 17/21 bytecodes perfectly.
> - **Database**: For ease of setup and instant testing, we will use an **H2 in-memory database** configured to persist user data for the duration of the application lifetime. The H2 console will be accessible at `/h2-console` for inspection.
> - **Authentication Mechanism**: We will use **Spring Security 6** with BCrypt password hashing, custom login/logout configurations, and access controls to secure the `/dashboard` route.

## Proposed Changes

We will create a standard Spring Boot Maven project structure in `C:\loginproject`.

### 1. Build & Configuration

#### [NEW] [pom.xml](file:///C:/loginproject/pom.xml)
- Contains Maven project configuration, parent pom `org.springframework.boot:spring-boot-starter-parent:3.3.0`, and dependencies:
  - `spring-boot-starter-web`
  - `spring-boot-starter-security`
  - `spring-boot-starter-thymeleaf`
  - `thymeleaf-extras-springsecurity6`
  - `spring-boot-starter-data-jpa`
  - `h2`
  - `spring-boot-starter-validation`

#### [NEW] [application.properties](file:///C:/loginproject/src/main/resources/application.properties)
- Configures H2 database, Thymeleaf caching options (disabled for dev), and enables the H2 console.

---

### 2. Backend Logic (Java)

#### [NEW] [LoginApplication.java](file:///C:/loginproject/src/main/java/com/example/login/LoginApplication.java)
- Main entry point for the Spring Boot application.

#### [NEW] [User.java](file:///C:/loginproject/src/main/java/com/example/login/model/User.java)
- JPA Entity representing a User in the database with fields: `id`, `username`, `email`, `password`, and roles.

#### [NEW] [UserRepository.java](file:///C:/loginproject/src/main/java/com/example/login/repository/UserRepository.java)
- Spring Data JPA Repository interface for user lookup (by username and email).

#### [NEW] [UserService.java](file:///C:/loginproject/src/main/java/com/example/login/service/UserService.java)
- Service handles registration logic (validating unique username/email, encoding password with BCrypt) and implements Spring Security's `UserDetailsService`.

#### [NEW] [SecurityConfig.java](file:///C:/loginproject/src/main/java/com/example/login/config/SecurityConfig.java)
- Spring Security configuration mapping paths, specifying custom login/logout endpoints, and defining the password encoder bean.

#### [NEW] [AuthController.java](file:///C:/loginproject/src/main/java/com/example/login/controller/AuthController.java)
- Handles HTTP requests for:
  - `/login` (custom login page)
  - `/register` (registration form and registration action)
  - `/dashboard` (protected dashboard page)
  - `/` (home redirect to login or dashboard)

---

### 3. Frontend & Styling

We will design a highly modern UI using glassmorphism, CSS variables for light/dark mode, and micro-animations.

#### [NEW] [style.css](file:///C:/loginproject/src/main/resources/static/css/style.css)
- Contains responsive layouts, custom color variables (deep purples, indigo, dark/light theme configs), form styles, button hover effects, and CSS keyframe animations.

#### [NEW] [main.js](file:///C:/loginproject/src/main/resources/static/js/main.js)
- Implements:
  - Dark/Light mode state preservation in local storage.
  - Password visibility toggles.
  - Form validation micro-interactions.

#### [NEW] [login.html](file:///C:/loginproject/src/main/resources/templates/login.html)
- Custom login page displaying error states (for incorrect passwords/users) and logout notifications.

#### [NEW] [register.html](file:///C:/loginproject/src/main/resources/templates/register.html)
- Custom user registration form with validation error displays.

#### [NEW] [dashboard.html](file:///C:/loginproject/src/main/resources/templates/dashboard.html)
- Authenticated landing page showing user details, dashboard cards, and a clean logout option.

---

## Verification Plan

### Automated Tests
- Run `mvn clean test` to verify there are no compilation errors or boot-up failures.

### Manual Verification
1. Run the application with `mvn spring-boot:run` from `C:\loginproject`.
2. Access `http://localhost:8080/` which should redirect to `/login`.
3. Test the following scenarios:
   - Navigate to `/register` and create a user. Check validation rules (e.g. email format, empty fields).
   - Log in with the registered credentials.
   - Access `/dashboard` and confirm user details are shown correctly.
   - Verify that trying to access `/dashboard` without logging in redirects to `/login`.
   - Log out and ensure the session is destroyed.
   - Toggle dark/light theme and verify aesthetic excellence.
