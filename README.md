<div align="center">

# 🎓 Student Registration Automation

**An end-to-end UI test automation framework built with Java, Selenium WebDriver, TestNG, and Maven for validating the DemoQA Student Registration Practice Form.**

[![Java](https://img.shields.io/badge/Java-8%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Selenium](https://img.shields.io/badge/Selenium-4.39.0-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.11.0-FF4B4B?style=for-the-badge)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.6%2B-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-0969DA?style=for-the-badge)](LICENSE)

[Target Application (DemoQA)](https://demoqa.com/automation-practice-form) · [Report Issue](https://github.com/kanojiyarahul9861-droid/StudentRegistrationAutomation/issues)

</div>

---

## 📑 Table of Contents

- [Overview](#-overview)
- [Execution Flow](#-execution-flow)
- [Key Highlights](#-key-highlights)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Test Suite Coverage (20 Tests)](#-test-suite-coverage-20-tests)
- [Getting Started](#-getting-started)
- [Author & License](#-author--license)

---

## 🔍 Overview

**Student Registration Automation** provides automated functional, field-level, validation, and end-to-end UI testing for the [DemoQA Practice Form](https://demoqa.com/automation-practice-form). Each test runs inside an isolated Google Chrome session managed by [`BaseTest`](src/test/java/com/student/tests/BaseTest.java) and validates application behavior using TestNG assertions.

---

## 🔄 Execution Flow

```mermaid
flowchart LR
    A["testng.xml / mvn clean test"] --> B["BaseTest @BeforeMethod"]
    B --> C["Launch ChromeDriver & Open DemoQA Form"]
    C --> D["Execute Test Class Methods (20 Tests)"]
    D --> E["TestNG Assertions & Console Logging"]
    E --> F["BaseTest @AfterMethod (driver.quit)"]
```

---

## ✨ Key Highlights

- **Modular Test Design:** Organized into 5 dedicated test classes covering page health, personal details, additional student details, negative/mandatory validations, and full end-to-end registration.
- **Zero-Config Driver Setup:** Leverages Selenium 4 (`4.39.0`) Selenium Manager to automatically resolve and launch `ChromeDriver` without manual binary downloads.
- **Controlled Input Simulation:** Includes a reusable `typeSlowly()` helper in `BaseTest` to type characters smoothly and prevent dropped keystrokes on dynamic inputs.
- **Dynamic UI Handling:** Handles React-Select dropdowns (`State` & `City`), autocomplete `Subjects` input via `Keys.ENTER`, and `JavascriptExecutor` scroll/click actions for elements covered by page overlays.
- **Single-Command Maven Execution:** Configured via `maven-compiler-plugin` and `maven-surefire-plugin` in `pom.xml` to execute `src/test/resources/testng.xml` out of the box.

---

## 🛠 Tech Stack

| Layer | Technology | Version | Role |
| :--- | :--- | :--- | :--- |
| **Language** | Java | 8+ | Core test implementation |
| **Browser Automation** | Selenium WebDriver | `4.39.0` | DOM interaction & browser control |
| **Test Framework** | TestNG | `7.11.0` | Lifecycle annotations, suite XML & assertions |
| **Build Tool** | Apache Maven | `3.6+` | Dependency management & test execution |
| **Browser** | Google Chrome | Latest | Target execution browser |

---

## 📁 Project Structure

```text
StudentRegistrationAutomation
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── student/
│       │           └── tests/
│       │               ├── BaseTest.java                   # Browser setup, teardown & typeSlowly() helper
│       │               ├── HomePageTest.java               # Title, URL, heading & form visibility checks
│       │               ├── StudentFormTest.java            # First name, last name, email, gender & mobile tests
│       │               ├── CustomerDetailsTest.java        # DOB, subject, hobby, address & state/city checks
│       │               ├── RegistrationValidationTest.java # Empty, invalid format & required attribute checks
│       │               └── RegistrationEndToEndTest.java   # Full registration submission & modal verification
│       └── resources/
│           └── testng.xml                                  # TestNG suite orchestration file
├── .gitignore                                              # Maven, TestNG, IDE & OS exclusions
├── LICENSE                                                 # MIT License
├── pom.xml                                                 # Maven dependencies & Surefire configuration
└── README.md                                               # Project documentation
```

---

## 🧪 Test Suite Coverage (20 Tests)

| Test Class | Tests | Scenarios Validated |
| :--- | :---: | :--- |
| [`HomePageTest`](src/test/java/com/student/tests/HomePageTest.java) | 4 | `verifyTitle`, `verifyURL`, `verifyRegistrationForm`, `verifyPageHeading` |
| [`StudentFormTest`](src/test/java/com/student/tests/StudentFormTest.java) | 5 | `enterFirstName`, `enterLastName`, `enterEmail`, `selectGender`, `enterMobileNumber` |
| [`CustomerDetailsTest`](src/test/java/com/student/tests/CustomerDetailsTest.java) | 5 | `enterDateOfBirth`, `enterSubject`, `selectHobby`, `enterAddress`, `verifyStateAndCity` |
| [`RegistrationValidationTest`](src/test/java/com/student/tests/RegistrationValidationTest.java) | 5 | `verifyEmptyFirstName`, `verifyEmptyLastName`, `verifyInvalidEmail`, `verifyInvalidMobile`, `verifyMandatoryFields` |
| [`RegistrationEndToEndTest`](src/test/java/com/student/tests/RegistrationEndToEndTest.java) | 1 | `completeRegistration` — fills all fields, selects State/City & hobbies, submits, and verifies confirmation modal |

---

## 🚀 Getting Started

### Prerequisites
- **Java JDK 8 or higher** (`java -version`)
- **Apache Maven 3.6+** (`mvn -version`)
- **Google Chrome** installed locally
- Active internet connection to reach `https://demoqa.com/automation-practice-form`

### 1. Clone the Repository
```bash
git clone https://github.com/kanojiyarahul9861-droid/StudentRegistrationAutomation.git
cd StudentRegistrationAutomation
```

### 2. Run the Full Test Suite via Maven
```bash
mvn clean test
```

### 3. Run a Specific Test Class
```bash
mvn test -Dtest=RegistrationEndToEndTest
```

### 4. Run via IDE (Eclipse / IntelliJ IDEA)
1. Import as an **Existing Maven Project**.
2. Right-click [`src/test/resources/testng.xml`](src/test/resources/testng.xml).
3. Choose **Run As → TestNG Suite**.

> **Test Reports:** Maven Surefire generates reports under `target/surefire-reports/`, and IDE TestNG runs generate HTML reports under `test-output/`.

---

## 👤 Author & License

- **Author:** [Rahul](https://github.com/kanojiyarahul9861-droid)
- **License:** Distributed under the [MIT License](LICENSE).
