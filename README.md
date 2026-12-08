<div align="center">

# 🛡️ SafeWalk
### Personal Safety & Emergency Assistance Web Application

A Java Full Stack application designed to help users manage emergency contacts and share their current location during emergency situations.

<br>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17"/>
  <img src="https://img.shields.io/badge/Spring-Boot%203.5.16-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot"/>
  <img src="https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL"/>
  <img src="https://img.shields.io/badge/HTML5-Frontend-E34F26?style=for-the-badge&logo=html5&logoColor=white" alt="HTML5"/>
  <img src="https://img.shields.io/badge/CSS3-Styling-1572B6?style=for-the-badge&logo=css3&logoColor=white" alt="CSS3"/>
  <img src="https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black" alt="JavaScript"/>
</p>

<br>

### 🚀 [Live Demo](https://safewalk-production-00b4.up.railway.app)

</div>

---

## 📸 Application Screenshots

Explore the SafeWalk application interface and its key features.

### Landing Page

<p align="center">
  <img src="screenshots/01-landing-page.webp" width="850" alt="SafeWalk Landing Page"/>
</p>

### How SafeWalk Works

<p align="center">
  <img src="screenshots/02-how-it-works.webp" width="850" alt="How SafeWalk Works"/>
</p>

### Application Features

<p align="center">
  <img src="screenshots/03-features.webp" width="850" alt="SafeWalk Features"/>
</p>

### User Authentication

<p align="center">
  <img src="screenshots/04-registration.webp" width="850" alt="Registration Page"/>
</p>

<p align="center">
  <img src="screenshots/05-login.webp" width="850" alt="Login Page"/>
</p>

### User Dashboard

<p align="center">
  <img src="screenshots/06-dashboard.webp" width="850" alt="SafeWalk Dashboard"/>
</p>

<p align="center">
  <img src="screenshots/07-dashboard-sos.webp" width="850" alt="SOS Dashboard"/>
</p>

### Emergency Contact Management

<p align="center">
  <img src="screenshots/08-add-emergency-contact.webp" width="850" alt="Add Emergency Contact"/>
</p>

<p align="center">
  <img src="screenshots/09-emergency-contacts.webp" width="850" alt="Emergency Contacts"/>
</p>

---
## 📌 Project Overview

**SafeWalk** is a Java Full Stack personal safety web application developed to provide users with a simple way to manage emergency contacts and share their current location during emergencies.

The application allows users to create an account, log in, save emergency contacts, and trigger an SOS alert.

When an SOS alert is triggered, the application uses browser geolocation to retrieve the user's current location and generates WhatsApp sharing links containing emergency information for saved contacts.

The project demonstrates the integration of frontend technologies, Spring Boot REST APIs, database operations, and browser geolocation.

---

## ✨ Key Features

| Feature | Description |
|---|---|
| 👤 User Registration | Allows new users to create an account. |
| 🔐 User Login | Enables registered users to access the application. |
| 📇 Emergency Contact Management | Add and view saved emergency contacts. |
| 📍 Current Location Access | Retrieves the user's current location using browser geolocation permission. |
| 🚨 SOS Alert | Creates an emergency alert containing available location information. |
| 💬 WhatsApp Sharing | Generates WhatsApp messages containing emergency details and location links for saved contacts. |
| 📱 Responsive UI | Provides a user-friendly interface across desktop and mobile devices. |
| 🔒 Password Hashing | Uses BCrypt to hash user passwords before storing them. |

> **Important:** WhatsApp sharing opens a pre-filled message. The user must manually press the Send button. Messages are not automatically delivered by the application.

> **Safety Notice:** SafeWalk is an academic project and demonstration application. It is not a replacement for official emergency services.

---

## 🛠️ Technology Stack

### Frontend
- HTML5
- CSS3
- JavaScript
- Browser Geolocation API

### Backend
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- REST APIs

### Database
- MySQL
- Hibernate ORM

### Security
- BCrypt Password Hashing

### Development Tools
- IntelliJ IDEA
- Apache Maven
- Git
- GitHub
- Postman

### Deployment
- Railway

---

## 🏗️ Application Architecture

SafeWalk follows a client-server architecture.

```text
             ┌──────────────────────────┐
             │       USER / BROWSER     │
             └────────────┬─────────────┘
                          │
                          ▼
             ┌──────────────────────────┐
             │       FRONTEND           │
             │       HTML / CSS         │
             │       JavaScript         │
             └────────────┬─────────────┘
                          │
                     HTTP Requests
                          │
                          ▼
             ┌──────────────────────────┐
             │       BACKEND            │
             │       Java               │
             │       Spring Boot        │
             │       REST APIs          │
             └────────────┬─────────────┘
                          │
                          ▼
             ┌──────────────────────────┐
             │       DATA ACCESS        │
             │       Spring Data JPA    │
             │       Hibernate ORM      │
             └────────────┬─────────────┘
                          │
                          ▼
             ┌──────────────────────────┐
             │       DATABASE           │
             │       MySQL              │
             └──────────────────────────┘
```

---

## 💻 Getting Started

Follow these steps to run SafeWalk on your local machine.

### Prerequisites

- Java JDK 17
- MySQL Server
- Git
- IntelliJ IDEA (recommended)

### 1. Clone the Repository

```bash
git clone https://github.com/Aadheeswaran0607/Safewalk.git
```

Navigate to the project directory:

```bash
cd Safewalk
```

### 2. Create the MySQL Database

Open MySQL and execute:

```sql
CREATE DATABASE safewalk;
```

### 3. Configure Database Password

SafeWalk uses the following database configuration:

| Setting | Value |
|---|---|
| Database | safewalk |
| Username | root |
| Password | DB_PASSWORD environment variable |
| MySQL Port | 3306 |
| Application Port | 8081 |

In Windows PowerShell, set your MySQL password:

```powershell
$env:DB_PASSWORD="your_mysql_password"
```

Replace the placeholder with your actual MySQL password.

### 4. Run the Application

From the project root directory, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Once the application starts, open:

http://localhost:8081

### Important Configuration Notes

- Database configuration is maintained in `src/main/resources/application.properties`.
- Hibernate is configured with `ddl-auto=update` to update the database schema.
- Never commit actual database passwords or credentials to GitHub.

---

## 🔌 API Documentation

SafeWalk provides RESTful APIs using Spring Boot controllers.

**Base URL (Local):**

`http://localhost:8081`

### User Management APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/user/register` | Register a new user |
| POST | `/user/login` | Authenticate user and create HTTP session |
| GET | `/user/me` | Retrieve authenticated user details |
| POST | `/user/logout` | Invalidate the current session |

### Emergency Contact APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/contact/add` | Add an emergency contact |
| GET | `/contact/all` | Retrieve contacts belonging to the authenticated user |

### SOS APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/sos/alert` | Create an SOS alert |
| GET | `/sos/all` | Retrieve SOS alerts belonging to the authenticated user |

---

### Sample API Requests

#### 1. User Registration

`POST /user/register`

```json
{
  "name": "Arun",
  "email": "arun@example.com",
  "password": "Example@12345",
  "phone": "9876543210"
}
```

**Success:** `201 Created`

#### 2. User Login

`POST /user/login`

```json
{
  "email": "arun@example.com",
  "password": "Example@12345"
}
```

**Success:** `200 OK`

A successful login creates a server-side HTTP session.

#### 3. Get Current User

`GET /user/me`

Returns the authenticated user's ID, name, email and phone number.

#### 4. Add Emergency Contact

`POST /contact/add`

```json
{
  "name": "Emergency Contact",
  "phone": "9876543210"
}
```

**Success:** `201 Created`

#### 5. Create SOS Alert

`POST /sos/alert`

```json
{
  "location": "https://maps.google.com/?q=11.6643,78.1460",
  "message": "I need help. This is an emergency."
}
```

**Success:** `201 Created`

---

### 🔐 Session Management

SafeWalk uses server-side HTTP session management.

- Successful login creates a new HTTP session.
- The authenticated user's ID and name are stored in the session.
- Existing sessions are invalidated before a fresh login session is created.
- Contact and SOS APIs verify the authenticated user through the session.
- Session inactivity timeout is configured to 30 minutes.
- Logout invalidates the current session.
- Passwords are hashed using BCrypt before storage.

**Important:** Authenticated API requests must retain and send the session cookie created during login. The SOS and contact controllers derive the user ID from the server-side session rather than trusting a user ID supplied by the client.
---

## 📂 Project Structure

```text
Safewalk/
│
├── src/
│   ├── main/
│   │   ├── java/com/example/safewalk/
│   │   │   ├── config/
│   │   │   │   ├── CorsConfig.java
│   │   │   │   └── PasswordConfig.java
│   │   │   │
│   │   │   ├── controller/
│   │   │   │   ├── UserController.java
│   │   │   │   ├── ContactController.java
│   │   │   │   └── SOSController.java
│   │   │   │
│   │   │   ├── model/
│   │   │   │   ├── User.java
│   │   │   │   ├── Contact.java
│   │   │   │   └── SOSAlert.java
│   │   │   │
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── ContactRepository.java
│   │   │   │   └── SOSRepository.java
│   │   │   │
│   │   │   └── SafewalkApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   │   └── safewalk.css
│   │       │   ├── index.html
│   │       │   ├── login.html
│   │       │   ├── register.html
│   │       │   ├── dashboard.html
│   │       │   ├── addcontact.html
│   │       │   ├── viewcontacts.html
│   │       │   ├── icon.png
│   │       │   └── manifest.json
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│       └── java/com/example/safewalk/
│           └── SafewalkApplicationTests.java
│
├── screenshots/
├── pom.xml
├── Dockerfile
├── mvnw
├── mvnw.cmd
└── README.md
```

### Package Responsibilities

| Package | Responsibility |
|---|---|
| config | CORS and password encoder configuration |
| controller | Handles REST API requests |
| model | Defines database entity classes |
| repository | Handles database operations using Spring Data JPA |
| resources/static | Contains frontend HTML, CSS and static assets |
| resources | Contains application configuration |


