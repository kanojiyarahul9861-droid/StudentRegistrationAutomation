# Student Registration Automation

Automated UI test suite built with **Java**, **Selenium WebDriver**, **TestNG**, and **Maven** for validating the [DemoQA Student Registration Practice Form](https://demoqa.com/automation-practice-form).

![Java](https://img.shields.io/badge/Java-8%2B-orange?logo=openjdk)
![Selenium](https://img.shields.io/badge/Selenium-4.39.0-43B02A?logo=selenium)
![TestNG](https://img.shields.io/badge/TestNG-7.11.0-red)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-blue)

---

## Overview

This project automates functional, field-level, validation, and end-to-end registration workflows on the DemoQA Practice Form. Each test launches a clean Chrome browser session via `BaseTest`, exercises targeted form components, and verifies expected page states and submission outcomes using TestNG assertions.

### Key Highlights
- **Modular Test Architecture**: Separated test classes covering page verification, personal details, additional student details, validation rules, and complete end-to-end submission.
- **Automatic Driver Management**: Uses Selenium 4 (`4.39.0`) Selenium Manager to automatically resolve and launch `ChromeDriver`.
- **Reusable Base Configuration**: Centralized `@BeforeMethod` / `@AfterMethod` browser lifecycle and a `typeSlowly()` helper in `BaseTest` for reliable character-by-character input simulation.
- **TestNG Suite Execution**: Pre-configured `testng.xml` integrated with `maven-surefire-plugin` for single-command CLI or IDE execution.

---

## Tech Stack

| Technology | Version | Purpose |
| :--- | :--- | :--- |
| **Java** | 8+ | Core programming language |
| **Selenium WebDriver** | 4.39.0 | Browser automation |
| **TestNG** | 7.11.0 | Test runner, annotations & assertions |
| **Maven** | 3.6+ | Dependency management & build lifecycle |
| **Google Chrome** | Latest | Target execution browser |

---

## Project Structure

```text
StudentRegistrationAutomation
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── student/
│       │           └── tests/
│       │               ├── BaseTest.java                   # Driver setup, teardown & typeSlowly helper
│       │               ├── HomePageTest.java               # Page title, URL, heading & form visibility
│       │               ├── StudentFormTest.java            # Name, email, gender & mobile inputs
│       │               ├── CustomerDetailsTest.java        # DOB, subject, hobby, address & state/city fields
│       │               ├── RegistrationValidationTest.java # Empty fields, invalid formats & required checks
│       │               └── RegistrationEndToEndTest.java   # Full form submission & confirmation modal
│       └── resources/
│           └── testng.xml               # TestNG suite definition
├── .gitignore
├── LICENSE
├── pom.xml                              # Maven configuration & dependencies
└── README.md
```

---

## Test Suite Coverage

| Test Class | Test Cases Covered |
| :--- | :--- |
| **`HomePageTest`** | `verifyTitle`, `verifyURL`, `verifyRegistrationForm`, `verifyPageHeading` |
| **`StudentFormTest`** | `enterFirstName`, `enterLastName`, `enterEmail`, `selectGender`, `enterMobileNumber` |
| **`CustomerDetailsTest`** | `enterDateOfBirth`, `enterSubject`, `selectHobby`, `enterAddress`, `verifyStateAndCity` |
| **`RegistrationValidationTest`** | `verifyEmptyFirstName`, `verifyEmptyLastName`, `verifyInvalidEmail`, `verifyInvalidMobile`, `verifyMandatoryFields` |
| **`RegistrationEndToEndTest`** | `completeRegistration` (fills full form, submits, verifies confirmation modal) |

---

## Prerequisites

Make sure the following are installed on your system:
- **Java JDK 8 or higher** (`java -version`)
- **Apache Maven 3.6+** (`mvn -version`)
- **Google Chrome** browser

---

## Getting Started

### 1. Clone the Repository
```bash
git clone https://github.com/kanojiyarahul9861-droid/StudentRegistrationAutomation.git
cd StudentRegistrationAutomation
```

### 2. Run Tests via Maven
```bash
mvn clean test
```

### 3. Run via IDE (Eclipse / IntelliJ IDEA)
1. Import the project as an **Existing Maven Project**.
2. Right-click `src/test/resources/testng.xml`.
3. Select **Run As -> TestNG Suite**.

---

## License

This project is licensed under the [MIT License](LICENSE).
