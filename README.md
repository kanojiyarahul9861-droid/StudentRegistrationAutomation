# Student Registration Automation

A Java automation test suite using Selenium WebDriver and TestNG for the [DemoQA Practice Form](https://demoqa.com/automation-practice-form).

## About

I built this project to practice and automate common UI test scenarios on a student registration form - checking page load and headings, filling form fields, verifying basic validations, and running a full end-to-end submission.

Each test extends `BaseTest`, which opens a fresh Chrome window before every test method and closes it afterward. A `typeSlowly` helper is included in `BaseTest` so text inputs are typed character by character cleanly.

## Tech Stack

- **Java** (JDK 8+)
- **Selenium WebDriver** (`4.39.0`)
- **TestNG** (`7.11.0`)
- **Maven**

## Project Structure

```text
StudentRegistrationAutomation
├── src/test/java/com/student/tests/
│   ├── BaseTest.java                    # ChromeDriver setup, teardown, and typeSlowly()
│   ├── HomePageTest.java                # Title, URL, heading, and form visibility
│   ├── StudentFormTest.java             # Name, email, gender, and mobile number
│   ├── CustomerDetailsTest.java         # DOB, subject, hobby, address, and state/city
│   ├── RegistrationValidationTest.java  # Empty fields, invalid email/mobile, required checks
│   └── RegistrationEndToEndTest.java    # Full form fill, submit, and confirmation modal
├── src/test/resources/
│   └── testng.xml                       # TestNG suite configuration
├── Student_Registration_Automation_SRS.pdf
├── Test Scenarios.xlsx
├── Test Cases.xlsx
├── Automation Task Identification.xlsx
├── Student_Registration_Automation_Test_Report.pdf
├── Student_Registration_Automation_Bug_Report.pdf
├── pom.xml
├── LICENSE
└── README.md
```

## What's Tested

- **HomePageTest** (`4 tests`): verifies page title, URL, practice form visibility, and page heading.
- **StudentFormTest** (`5 tests`): tests entering first name, last name, email, selecting gender, and entering mobile number.
- **CustomerDetailsTest** (`5 tests`): checks date of birth field, subject input, hobby selection, current address, and state/city fields.
- **RegistrationValidationTest** (`5 tests`): checks empty first/last name fields, invalid email and mobile inputs, and required field attributes.
- **RegistrationEndToEndTest** (`1 test`): fills out the full registration form, selects NCR / Delhi from the dropdowns, submits the form, and verifies the confirmation modal.

## QA Documentation & Reports

| File | Description |
| --- | --- |
| [Student_Registration_Automation_SRS.pdf](Student_Registration_Automation_SRS.pdf) | Software Requirements Specification (SRS) covering project scope, environment, functional requirements (`FR-01`–`FR-09`), non-functional requirements, test data, known coverage limitations, and acceptance criteria. |
| [Test Scenarios.xlsx](Test%20Scenarios.xlsx) | Test scenario matrix with 20 scenarios (`SC-SRA-001`–`SC-SRA-020`) across form modules, along with `Coverage Summary` and `Requirement Coverage` sheets. |
| [Test Cases.xlsx](Test%20Cases.xlsx) | Detailed test cases (`TC-SRA-001`–`TC-SRA-020`) mapped to requirements and scenarios, including `Pending Values` (`PV-01`–`PV-05`) and `Coverage` sheets. |
| [Automation Task Identification.xlsx](Automation%20Task%20Identification.xlsx) | Automation task breakdown (`AT-SRA-001`–`AT-SRA-020`) with 1:1 mapping to all 20 test cases (`TC Mapping`) and a `Summary` sheet. |
| [Student_Registration_Automation_Test_Report.pdf](Student_Registration_Automation_Test_Report.pdf) | Test execution report (`STR-TR-001`, 18 December 2026) recording 20 passed, 0 failed, and 0 skipped TestNG test methods, plus coverage observations and recommendations. |
| [Student_Registration_Automation_Bug_Report.pdf](Student_Registration_Automation_Bug_Report.pdf) | Automation coverage-gap report documenting two open assertion gaps (`AUTO_001`: invalid email validation, `AUTO_002`: invalid mobile validation). |

> **Note:** All 20 implemented TestNG methods passed in the recorded execution report (`0` confirmed DemoQA application bugs). However, `AUTO_001`, `AUTO_002`, and `PV-01`–`PV-05` highlight that invalid-input rejection and selected values for gender, hobbies, DOB, subject, state, and city need stronger assertions for full validation coverage.

## How to Run

### Prerequisites
- Java 8 or newer
- Maven 3.6+
- Google Chrome

### Using Maven
```bash
git clone https://github.com/kanojiyarahul9861-droid/StudentRegistrationAutomation.git
cd StudentRegistrationAutomation
mvn clean test
```

To run a single test class:
```bash
mvn test -Dtest=RegistrationEndToEndTest
```

### Using Eclipse or IntelliJ
1. Import the folder as an **Existing Maven Project**.
2. Right-click `src/test/resources/testng.xml`.
3. Select **Run As -> TestNG Suite**.

## License

This project is licensed under the [MIT License](LICENSE).
