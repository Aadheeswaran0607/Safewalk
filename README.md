<div align="center">

# 🛡️ SafeWalk
### Personal Safety & Emergency Assistance Web Application

A Java Full Stack application designed to help users manage emergency contacts and share their current location during emergency situations.

<br>

[![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.16-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![HTML5](https://img.shields.io/badge/HTML5-Frontend-E34F26?style=for-the-badge&logo=html5&logoColor=white)](https://developer.mozilla.org/en-US/docs/Web/HTML)
[![CSS3](https://img.shields.io/badge/CSS3-Styling-1572B6?style=for-the-badge&logo=css3&logoColor=white)](https://developer.mozilla.org/en-US/docs/Web/CSS)
[![JavaScript](https://img.shields.io/badge/JavaScript-Frontend-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)](https://developer.mozilla.org/en-US/docs/Web/JavaScript)

<br>

### 🚀 [Live Demo](https://safewalk-production-00b4.up.railway.app)

</div>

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
             │                          │
             │       HTML / CSS         │
             │       JavaScript         │
             └────────────┬─────────────┘
                          │
                     HTTP Requests
                          │
                          ▼
             ┌──────────────────────────┐
             │       BACKEND            │
             │                          │
             │       Java               │
             │       Spring Boot        │
             │       REST APIs          │
             └────────────┬─────────────┘
                          │
                          ▼
             ┌──────────────────────────┐
             │       DATA ACCESS        │
             │                          │
             │       Spring Data JPA    │
             │       Hibernate ORM      │
             └────────────┬─────────────┘
                          │
                          ▼
             ┌──────────────────────────┐
             │       DATABASE           │
             │                          │
             │       MySQL              │
             └──────────────────────────┘