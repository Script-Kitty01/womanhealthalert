# Women's Smart Emergency Alert & Health Tracking System

A **Spring Boot–based emergency support system** that allows women to send real-time SOS alerts, along with their live location and medical details, directly to their selected gynecologist, hospital, and trusted contacts. The system also tracks pain patterns, categorizes emergencies by severity, and supports real-time updates to ensure faster medical assistance.

---

## Table of Contents
- [Aim](#aim)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [System Architecture](#system-architecture)
- [Modules](#modules)
- [Database Design](#database-design)
- [Setup & Installation](#setup--installation)
- [Future Scope](#future-scope)
- [License](#license)

---

## Aim
To build a real-time emergency alert system specifically for women that ensures:
- Quick notification to doctors, hospitals, and trusted contacts.
- Secure and reliable transmission of health data.
- Tracking and analysis of health indicators and pain patterns.

---

## Features
- One-click **SOS alert** for emergencies.
- Sends **live location** and medical profile to doctor/hospital/trusted contacts.
- Doctors get a **real-time dashboard** to view and acknowledge alerts.
- Alerts are **auto-expired** if unacknowledged.
- Tracks pain levels and symptoms over time.
- Categorizes emergencies into **Critical, Medium, Low** for prioritization.
- Notifications via **SMS (Twilio)**, **Email**, and **WebSocket**.

---

## Technologies Used

### Backend / Frameworks
- **Java** – Programming language ([Docs](https://docs.oracle.com/en/java/))
- **Spring Boot** – Backend framework ([Docs](https://spring.io/projects/spring-boot))
- **Spring Web** – REST API development ([Docs](https://docs.spring.io/spring-framework/reference/web.html))
- **Spring Data JPA + Hibernate** – Database ORM ([Docs](https://spring.io/projects/spring-data-jpa))
- **Spring Security + JWT** – Authentication & Authorization ([Docs](https://spring.io/projects/spring-security))
- **Spring Scheduler** – Scheduled tasks for auto-expiring alerts ([Docs](https://docs.spring.io/spring-framework/reference/integration/scheduling.html))
- **Spring WebSockets** – Real-time notifications ([Docs](https://docs.spring.io/spring-framework/reference/web/websocket.html))

### External APIs
- **Twilio SMS API** – Send alerts via SMS ([Docs](https://www.twilio.com/docs/sms))
- **Google Maps Geolocation API** – Fetch user location ([Docs](https://developers.google.com/maps/documentation/geolocation))
- **Google Maps Distance Matrix API** – Calculate distance to hospital ([Docs](https://developers.google.com/maps/documentation/distance-matrix))
- **JavaMailSender (Spring Mail)** – Email notifications ([Docs](https://javaee.github.io/javamail/))

### Database
- **MySQL / PostgreSQL** – Relational database ([MySQL Docs](https://dev.mysql.com/doc/), [PostgreSQL Docs](https://www.postgresql.org/docs/))

### Frontend (Optional)
- **React / Next.js** – Web UI  
- **Android App** – Mobile interface  
- **Thymeleaf** – Simple Java template engine

### Supporting Libraries
- **Lombok** – Reduce boilerplate code ([Docs](https://projectlombok.org/))
- **MapStruct** – Object mapping between DTOs & Entities ([Docs](https://mapstruct.org/documentation/stable/reference/html/))
- **Hibernate Validator** – Input validation ([Docs](https://hibernate.org/validator/))

---

## System Architecture
The project follows a **3-layered architecture**:

**Controller Layer:** Handles all API endpoints and WebSocket connections.  
**Service Layer:** Contains business logic for alerts, notifications, and health tracking.  
**Repository Layer:** Handles database operations using Spring Data JPA.  

**Flow:**  
User App → Controller → Service → Repository → Database / External APIs → Doctor Dashboard  

---

## Modules
1. **User Module** – Registration, login, medical profile, SOS alert.  
2. **Doctor/Hospital Module** – Real-time dashboard to monitor alerts.  
3. **Emergency Alert Module** – Handles SOS creation, severity classification, auto-expiry.  
4. **Notification Module** – Sends alerts via SMS, Email, WebSocket.  
5. **Health Tracking Module** – Tracks pain, symptoms, and generates reports.  

---

## Database Design
**Entities:**
- **User** – Personal details and medical profile
- **MedicalProfile** – Allergies, conditions, menstrual cycle info
- **Doctor** – Specialization, hospital, availability
- **EmergencyAlert** – Location, status, severity, timestamp
- **TrustedContact** – Name, phone, relation
- **PainTracking** – Date, intensity, symptoms

---

## Setup & Installation

**Prerequisites:**
- Java JDK 17+  
- Maven / Gradle  
- MySQL / PostgreSQL  
- IDE (IntelliJ / VSCode / Eclipse)  

**Steps:**
1. Clone the repository:  
```bash
git clone <your-repo-url>
cd womens-emergency-alert
