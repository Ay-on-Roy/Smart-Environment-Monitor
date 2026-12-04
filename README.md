# Smart Environment Monitor

A Java-based environmental monitoring application that analyzes temperature and humidity measurements from multiple sensors. It identifies abnormal environmental conditions and reports them through structured logging.

## 1. Project Overview

Smart Environment Monitor is a small environmental monitoring system developed in Java. It represents sensors, validates their measurements, and analyzes environmental readings to identify potentially abnormal conditions.

The application demonstrates object-oriented programming, input validation, logging, automated testing, and static code analysis.

## 2. Features

- Create and manage environmental sensor measurements.
- Validate sensor identifiers, temperature, and humidity.
- Detect unusually high temperature and humidity.
- Produce structured application logs.
- Reject invalid sensor input.
- Automatically check code quality before Git commits.
- Run automated unit tests using JUnit 5.

### Monitoring thresholds

| Measurement | Normal range | Warning condition |
|---|---:|---|
| Temperature | -50°C to 30°C | Above 30°C |
| Humidity | 0% to 70% | Above 70% |

The sensor validation layer also rejects temperatures above 100°C and humidity values outside 0–100%.

## 3. Technologies

- Java 21
- Apache Maven
- SLF4J
- Logback
- JUnit 5
- Checkstyle
- Git

## 4. Project Structure

```text
Smart-Environment-Monitor/
├── .githooks/
│   └── pre-commit
├── config/
│   └── checkstyle/
│       └── checkstyle.xml
├── src/
│   ├── main/
│   │   ├── java/fr/emse/environment/
│   │   │   ├── Main.java
│   │   │   ├── Sensor.java
│   │   │   └── SensorManager.java
│   │   └── resources/
│   │       └── logback.xml
│   └── test/
│       └── java/fr/emse/environment/
│           ├── SensorTest.java
│           └── SensorManagerTest.java
├── LICENSE
├── pom.xml
└── README.md
```

## 5. Prerequisites

Install the following software:

- JDK 21 or compatible JDK supporting Java 21.
- Apache Maven 3.9 or later.
- Git.

Verify your installation:

```bash
java -version
mvn -version
git --version
```

## 6. Build and Run

Clone the repository:

```bash
git clone <repository-url>
cd Smart-Environment-Monitor
```

Compile the project:

```bash
mvn compile
```

Run the application:

```bash
mvn exec:java -Dexec.mainClass="fr.emse.environment.Main"
```

The application processes sample sensor measurements and reports normal or abnormal environmental conditions.

## 7. Unit Testing

Run all automated tests:

```bash
mvn clean test
```

The tests cover:

- Valid sensor creation.
- Temperature validation.
- Humidity validation.
- Rejection of null sensor input by the sensor manager.

## 8. Static Code Analysis

The project uses Checkstyle to enforce coding conventions.

Run the analysis manually:

```bash
mvn checkstyle:check
```

The Checkstyle configuration is located at:

```text
config/checkstyle/checkstyle.xml
```

Static analysis is also integrated into the Maven validation lifecycle.

## 9. Git Pre-Commit Hook

The project uses a Git pre-commit hook to execute Checkstyle automatically before every commit.

Activate the hook after cloning:

```bash
git config core.hooksPath .githooks
chmod +x .githooks/pre-commit
```

When a commit is attempted:

- Checkstyle runs automatically.
- A commit proceeds if no violations are found.
- A commit is rejected if Checkstyle reports violations.

## 10. Logging

The application uses SLF4J with Logback.

The following logging levels are implemented:

| Level | Purpose |
|---|---|
| TRACE | Tracks sensor analysis execution |
| DEBUG | Records sensor measurements |
| INFO | Reports normal processing events |
| WARN | Reports abnormal temperature or humidity |
| ERROR | Reports invalid sensor input |

Logging configuration:

```text
src/main/resources/logback.xml
```

## 11. License

This project is distributed under the MIT License. See the [LICENSE](LICENSE) file for details.

---

**Author:** Ayon Roy

## API Documentation

The project includes generated Java API reference documentation.

To regenerate it, run:

```bash
mvn clean javadoc:javadoc
