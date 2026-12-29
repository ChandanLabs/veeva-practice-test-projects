# Selenium Java Automation Framework – Cucumber BDD

A scalable, reusable, and maintainable test automation framework built using **Java, Selenium WebDriver, Maven, Cucumber BDD, and TestNG**.

The framework aims to automate functional test scenarios across three real-world web applications using Behaviour-Driven Development (BDD) and Page Object Model (POM).

## Project Objectives

- Build a single reusable automation framework for multiple web applications.
- Automate positive, negative, and boundary test scenarios.
- Implement Cucumber BDD for business-readable test scenarios.
- Use Page Object Model (POM) to improve code reusability and maintainability.
- Support cross-browser execution.
- Generate execution reports and capture failure screenshots.
- Integrate automated tests with CI/CD pipelines.

## Applications Under Test

| Application | Website | Target Scenarios |
|---|---|---:|
| Online Shopping | https://automationexercise.com | 120 |
| Internet Banking | https://parabank.parasoft.com | 90 |
| HR Management | https://opensource-demo.orangehrmlive.com | 140 |
| **Total** | | **350+** |

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | Browser automation |
| Maven | Build and dependency management |
| Cucumber BDD | Behaviour-driven testing |
| TestNG | Test execution and integration |
| PicoContainer | Dependency injection |
| Git & GitHub | Version control and collaboration |
| JSON & Excel | Test data management |
| Selenium Grid | Parallel cross-browser execution |
| Docker | Containerization |
| Jenkins / GitHub Actions | CI/CD integration |

## Framework Architecture

```text
capstone-automation/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com.veeva.automation/
│   │           ├── driver/
│   │           ├── pages/
│   │           ├── utils/
│   │           └── config/
│   │
│   └── test/
│       ├── java/
│       │   └── com.veeva.automation/
│       │       ├── hooks/
│       │       ├── runners/
│       │       └── steps/
│       │           ├── online_shop/
│       │           ├── banking/
│       │           └── hr/
│       │
│       └── resources/
│           ├── features/
│           │   ├── online_shop/
│           │   ├── banking/
│           │   └── hr/
│           ├── testdata/
│           └── config/
│
├── pom.xml
└── README.md
```

## Framework Design

### 1. Driver Management
Centralized browser initialization and management for Chrome, Firefox, and Edge.

### 2. Page Object Model (POM)
Separate page classes for web elements and page-level actions, keeping test logic independent of UI implementation.

### 3. Cucumber BDD
Write test scenarios using Gherkin syntax:

- Feature
- Rule
- Background
- Scenario
- Scenario Outline and Examples
- Data Tables and Doc Strings
- Tags and Hooks

### 4. Step Definitions
Connect Gherkin steps to Java automation methods and page objects.

### 5. Configuration Management
Manage browser, environment, application URL, timeout, and headless execution settings.

### 6. Test Data Management
Support external test data using JSON and Excel readers.

### 7. Reporting and Logging
Generate execution reports, capture screenshots on failures, and maintain execution logs.

### 8. CI/CD and Parallel Execution
Plan execution through Selenium Grid, Docker, Jenkins, or GitHub Actions.

## Testing Strategy

Testing will cover:

- Positive scenarios – Verify expected application behaviour.
- Negative scenarios – Validate invalid inputs and error handling.
- Boundary scenarios – Test minimum, maximum, and limit conditions.
- Regression scenarios – Ensure existing functionality remains stable.
- Cross-browser scenarios – Validate behaviour across supported browsers.

## Development Roadmap

| Phase | Activities | Status |
|---|---|---|
| Phase 1 | Application analysis, user stories, test planning and manual test cases | Planned |
| Phase 2 | Maven framework, driver management, configuration and utilities | In Progress |
| Phase 3 | Online shopping automation | Planned |
| Phase 4 | Internet banking automation | Planned |
| Phase 5 | HR management automation | Planned |
| Phase 6 | CI/CD, parallel execution, reporting and delivery | Planned |

## Definition of Done

A test feature will be considered complete when:

- Positive, negative, and boundary cases are covered.
- Feature files are written in clear business language.
- Tests pass three consecutive runs, or failures are documented as defects.
- Another team member reviews the pull request.
- Test results are linked to their corresponding user stories.

## Execution

The test execution command and required Maven profiles will be documented once the test runner and framework configuration are implemented.

## Team Collaboration

- Use Git branches for individual feature development.
- Follow consistent naming conventions.
- Create pull requests for code reviews.
- Track tasks and defects.
- Maintain clear documentation.

## Project Deliverables

- GitHub repository with project documentation.
- Test plan and manual test cases.
- Cucumber feature files.
- Page Object classes and step definitions.
- Execution reports and failure screenshots.
- Defect log and final test summary report.

## Important Notes

- Use only synthetic test data.
- Do not perform load testing on the public applications.
- Respect the availability and limitations of shared demo environments.

---

**Project Status:** Under Development

**Primary Goal:** Build a reusable, maintainable, and industry-oriented Selenium Java automation framework.