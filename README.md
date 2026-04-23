# Journal App

A Spring Boot-based End-to-End Encrypted (E2EE) Journal Application with REST APIs, MongoDB database integration, Spring Security authentication, and advanced features like email notifications, Kafka-based messaging, and sentiment analysis.

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Architecture](#architecture)
- [Testing](#testing)
- [Code Quality](#code-quality)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Project Overview

Journal App is a secure, feature-rich journaling application built with Spring Boot. It provides users with a platform to create, manage, and organize their personal journal entries with end-to-end encryption. The application integrates with external services for enhanced functionality including email notifications and sentiment analysis of journal content.

**Repository:** [thevipulvats/journalApp](https://github.com/thevipulvats/journalApp)  
**Original Fork:** [chotabheeeeem/journalApp](https://github.com/chotabheeeeem/journalApp)

## ✨ Features

- **User Authentication & Authorization**
    - JWT-based authentication for secure API access
    - Spring Security integration
    - BCrypt password encryption
    - User registration and login functionality

- **Journal Management**
    - Create, read, update, and delete journal entries
    - User-specific journal entry management
    - Timestamp tracking for entries

- **Email Notifications**
    - Gmail SMTP integration
    - Automated email notifications
    - Email-based communication with users

- **Message Queue Integration**
    - Apache Kafka integration
    - Asynchronous message processing
    - Producer and consumer patterns for journal events

- **Sentiment Analysis**
    - Weekly sentiment analysis of journal entries
    - Emotion tracking and insights
    - Consumer group-based event processing

- **Database Management**
    - MongoDB for NoSQL storage
    - Spring Data MongoDB integration
    - Efficient cloud-based data persistence

- **Code Quality & Testing**
    - JUnit & Mockito for unit testing
    - SonarQube & SonarCloud integration
    - Code quality metrics and analysis

- **Development Tools**
    - Lombok for reducing boilerplate code
    - Maven for dependency management
    - GitHub Actions for CI/CD

## 🛠️ Tech Stack

| Component | Technology |
|-----------|-----------|
| **Framework** | Spring Boot 2.7.16 |
| **Language** | Java 1.8 |
| **Database** | MongoDB (3.1.4) |
| **Message Queue** | Apache Kafka |
| **Build Tool** | Maven |
| **Security** | Spring Security + JWT |
| **ORM/Data** | Spring Data MongoDB |
| **Code Generation** | Lombok |
| **Testing** | JUnit, Mockito |
| **Code Quality** | SonarQube, SonarCloud |
| **Email** | Gmail SMTP |

## 📦 Prerequisites

Before running this application, ensure you have:

- **Java:** JDK 1.8 or higher
- **Maven:** 3.6.0 or higher
- **MongoDB:** Latest version (or MongoDB Atlas account for cloud database)
- **Apache Kafka:** 3.x or higher (for message queue functionality)
- **Git:** For cloning the repository
- **IDE:** IntelliJ IDEA, VS Code, or Eclipse (optional)

## 🚀 Installation

### 1. Clone the Repository

```bash
git clone https://github.com/thevipulvats/journalApp.git
cd journalApp
```

### 2. Install Dependencies

```bash
mvn clean install
```

This command will download all required dependencies specified in `pom.xml`.

### 3. Verify Build

```bash
mvn validate
```

## ⚙️ Configuration

### Application Properties

Create or update the `src/main/resources/application.yml` file with the following configurations:

```yaml
spring:
  application:
    name: Journal App
  
  # MongoDB Configuration
  data:
    mongodb:
      uri: ${MONGODB_URI}
      # Or use individual properties:
      # host: localhost
      # port: 27017
      # database: journal_db
  
  # Email Configuration (Gmail SMTP)
  mail:
    host: smtp.gmail.com
    port: 587
    username: ${JAVA_EMAIL_USERNAME}
    password: ${JAVA_EMAIL_PASSWORD}
    properties:
      mail:
        smtp:
          auth: true
          starttls:
            enable: true
  
  # Kafka Configuration
  kafka:
    bootstrap-servers: ${KAFKA_SERVERS}
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.springframework.kafka.support.serializer.JsonSerializer
    consumer:
      group-id: weekly-sentiment-group
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: org.springframework.kafka.support.serializer.JsonDeserializer
      properties:
        spring:
          json:
            trusted:
              packages: net.engineeringdigest.journalApp.model
    properties:
      security:
        protocol: SASL_SSL
      sasl:
        mechanism: PLAIN

# Server Configuration
server:
  port: 8080
  servlet:
    context-path: /

# Logging
logging:
  level:
    root: INFO
    net.engineeringdigest.journalApp: DEBUG
```

### Environment Variables

Set the following environment variables:

```bash
# MongoDB
export MONGODB_URI="mongodb+srv://<username>:<password>@cluster.mongodb.net/<database>"

# Gmail SMTP
export JAVA_EMAIL_USERNAME="your-email@gmail.com"
export JAVA_EMAIL_PASSWORD="your-app-password"

# Kafka
export KAFKA_SERVERS="localhost:9092"
```

**Note:** For Gmail, use an [App Password](https://support.google.com/accounts/answer/185833) instead of your actual password.

## ▶️ Running the Application

### Using Maven

```bash
mvn spring-boot:run
```

### Using Java Direct

```bash
java -jar target/journalApp-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### Authentication Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/auth/register` | Register a new user |
| `POST` | `/api/auth/login` | User login |
| `POST` | `/api/auth/logout` | User logout |
| `POST` | `/api/auth/refresh` | Refresh JWT token |

### Journal Entry Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/journal` | Get all journal entries (authenticated) |
| `POST` | `/api/journal` | Create a new journal entry |
| `GET` | `/api/journal/{id}` | Get a specific journal entry by ID |
| `PUT` | `/api/journal/{id}` | Update a journal entry |
| `DELETE` | `/api/journal/{id}` | Delete a journal entry |

### User Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/user/profile` | Get user profile information |
| `PUT` | `/api/user/profile` | Update user profile |
| `POST` | `/api/user/password` | Change user password |

## 🏗️ Architecture

```
journalApp/
├── src/main/java/net/engineeringdigest/journalApp/
│   ├── config/
│   │   ├── SpringSecurity.java
│   │   └── KafkaConfig.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── JournalController.java
│   │   └── UserController.java
│   ├── service/
│   │   ├── UserService.java
│   │   ├── JournalService.java
│   │   ├── EmailService.java
│   │   └── SentimentAnalysisService.java
│   ├── repository/
│   │   ├── UserRepository.java
│   │   └── JournalRepository.java
│   ├── model/
│   │   ├── User.java
│   │   ├── JournalEntry.java
│   │   └── SentimentAnalysis.java
│   ├── exception/
│   │   └── CustomExceptionHandler.java
│   └── JournalAppApplication.java
├── src/main/resources/
│   ├── application.yml
│   └── messages.properties
├── src/test/java/
│   └── net/engineeringdigest/journalApp/
├── pom.xml
└── README.md
```

## 🧪 Testing

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=TestClassName
```

### Run Tests with Coverage

```bash
mvn test jacoco:report
```

## 📊 Code Quality

### SonarQube Integration

The project integrates with SonarCloud for continuous code quality analysis:

- **Organization:** engineering-digest
- **SonarCloud URL:** https://sonarcloud.io

### Running Local Analysis

```bash
mvn sonar:sonar
```

### View Code Metrics

- Code coverage reports
- Bug and vulnerability detection
- Code smell identification
- Maintainability ratings

## 🤝 Contributing

Contributions are welcome! Here's how to get started:

1. **Fork the repository**
   ```bash
   git clone https://github.com/your-username/journalApp.git
   ```

2. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

3. **Commit your changes**
   ```bash
   git commit -m "Add your commit message"
   ```

4. **Push to the branch**
   ```bash
   git push origin feature/your-feature-name
   ```

5. **Open a Pull Request**

### Contribution Guidelines

- Follow the existing code style and conventions
- Write unit tests for new features
- Ensure all tests pass before submitting a PR
- Update documentation as needed
- Keep commits clean and meaningful

## 📝 License

This project is licensed under the MIT License. See the LICENSE file for details.

## 👥 Author & Acknowledgments

- **Developer:** [Irshad Ahamad](https://github.com/irshu2005)

### Resources & References

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [MongoDB Documentation](https://docs.mongodb.com/)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [Apache Kafka Documentation](https://kafka.apache.org/documentation/)

## 📞 Support

For issues, questions, or suggestions:

- Open an [Issue](https://github.com/thevipulvats/journalApp/issues)
- Contact via GitHub discussions
- Check existing documentation

## 🔐 Security

This application implements:

- **End-to-End Encryption (E2EE)** for journal entries
- **JWT-based Authentication** for API security
- **BCrypt Password Hashing** for user credentials
- **Spring Security** for authorization and access control
- **SASL_SSL Protocol** for Kafka communication

For security concerns, please follow responsible disclosure practices.

---

**Last Updated:** April 2026  
**Status:** Active Development  
**Repository Stars:** 38 | **Forks:** 80+
