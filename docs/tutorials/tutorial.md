# Smart Environment Monitor — User Tutorial

## 1. Introduction

Smart Environment Monitor is a Java application that simulates environmental sensors. It collects temperature and humidity measurements and checks whether they exceed predefined normal thresholds.

This tutorial explains how to set up, run, test, and understand the application.

## 2. Prerequisites

Before starting, install:

- Java Development Kit (JDK) 21 or later
- Apache Maven 3.9 or later
- Git

Verify the installations:

```bash
java -version
mvn -version
git --version
```

## 3. Get the Project

Clone the project repository:

```bash
git clone <repository-url>
cd SaintéSense
```

Replace `<repository-url>` with the actual GitHub or GitLab repository URL.

## 4. Build the Application

Compile the source code and check that dependencies are available:

```bash
mvn clean compile
```

## 5. Run the Application

Start the application using Maven:

```bash
mvn exec:java -Dexec.mainClass="fr.emse.environment.Main"
```

The application creates three example sensors and analyzes their measurements.

You will see messages indicating the start and completion of the analysis. Warnings are displayed when temperature or humidity exceeds the configured thresholds.

## 6. Understand the Sensor Measurements

Each sensor contains:

- A unique sensor ID
- A temperature measurement in Celsius
- A humidity measurement as a percentage

The application uses these normal thresholds:

| Measurement | Normal threshold |
|---|---:|
| Temperature | 30°C |
| Humidity | 70% |

A measurement above its threshold produces a warning.

The Sensor class also validates input values. Temperature must be between -50°C and 100°C, and humidity must be between 0% and 100%.

## 7. Run Unit Tests

Execute all unit tests:

```bash
mvn clean test
```

The tests verify valid sensor creation, invalid temperature and humidity values, and rejection of a null sensor.

A successful test run should report six passing tests.

## 8. Run Static Code Analysis

Check the source code using Checkstyle:

```bash
mvn checkstyle:check
```

The build fails if Checkstyle detects violations.

## 9. Configure the Pre-Commit Hook

The project includes a Git pre-commit hook that runs Checkstyle before each commit.

Configure it using:

```bash
git config core.hooksPath .githooks
```

Make sure the hook is executable:

```bash
chmod +x .githooks/pre-commit
```

Now, whenever you commit changes, Checkstyle runs automatically. A commit is rejected if the analysis fails.

## 10. Generate API Documentation

Generate the Java API reference:

```bash
mvn clean javadoc:javadoc
```

The generated documentation is available at:

`target/reports/apidocs/index.html`

A generated copy is also included in `docs/api/`.

Open `docs/api/index.html` in a browser to explore the package, classes, methods, and documentation.

## 11. Understand Application Logs

The application uses SLF4J with Logback.

The logging levels have different purposes:

- TRACE: detailed execution flow
- DEBUG: sensor measurement details
- INFO: normal application progress
- WARN: measurements above normal thresholds
- ERROR: invalid operations, such as analyzing a null sensor

These logs help developers understand the application's behaviour and diagnose problems.

## 12. Project Structure

```text
SaintéSense/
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
├── config/checkstyle/
├── .githooks/
├── docs/
│   ├── api/
│   └── tutorials/
├── LICENSE
├── README.md
└── pom.xml
```

## 13. Troubleshooting

**Problem: Maven command is not found**

Install Maven and ensure it is available in your system PATH.

**Problem: Java version is incompatible**

Check that JDK 21 or later is installed and that Maven uses the correct Java version.

**Problem: Checkstyle fails before a commit**

Run `mvn checkstyle:check` to see the violations, fix them, and try committing again.

**Problem: Tests fail**

Run `mvn clean test` and inspect the test output to identify the failing test.

## 14. Conclusion

You have now learned how to build, run, test, and analyze Smart Environment Monitor. You have also learned how to generate its API documentation and use its logging and pre-commit checks.
