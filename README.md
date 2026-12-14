# Selenium Java Hybrid Automation Framework

## Project Overview

A Java-based hybrid test automation framework for Web UI and REST API testing.

The framework uses Selenium WebDriver for UI automation and REST Assured for API testing. It follows the Page Object Model (POM) design pattern and uses reusable components to improve maintainability and scalability.

The project demonstrates data-driven testing, parallel execution, API authentication scenarios, reporting, and CI/CD integration using GitHub Actions.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | UI automation |
| REST Assured | API automation |
| TestNG | Test execution and assertions |
| Maven | Build and dependency management |
| Page Object Model | UI framework design |
| ThreadLocal | Parallel WebDriver management |
| CSV | External test data |
| Properties files | Configuration management |
| WireMock | Mock API authentication scenarios |
| JSON Schema Validator | API response schema validation |
| Extent Reports | HTML test reporting |
| Allure Reports | Detailed test execution reporting |
| Git & GitHub | Version control |
| GitHub Actions | CI/CD automation |

## Framework Features

### UI Automation

- Page Object Model (POM).
- Reusable BasePage methods.
- Chrome and Firefox browser support.
- ThreadLocal WebDriver management.
- Parallel test execution using TestNG.
- Data-driven testing using TestNG DataProvider.
- External test data stored in CSV files.
- Configuration management using properties files.
- Automatic screenshot capture on test failure.
- Extent HTML reporting.
- Allure reporting with test steps and masked password parameters.

### API Automation

- REST Assured API automation.
- GET, POST, PUT, PATCH, and DELETE request testing.
- Positive and negative API testing.
- Reusable API request specifications.
- Centralized API endpoints.
- Environment-based configuration.
- Response-time validation.
- JSON Schema validation.
- CSV-based data-driven testing.
- Reusable authentication utilities.
- Extent HTML API reporting.
- Allure reporting with request and response attachments.

### Authentication Testing

The framework includes mock authentication scenarios for:

- Basic Authentication.
- Bearer Token Authentication.
- OAuth 2.0 Client Credentials.
- JWT Authentication.
- API Key Authentication.

WireMock simulates authentication responses, including successful and unsuccessful scenarios. These tests demonstrate client-side request handling and mocked server responses rather than validating real authentication providers or JWT cryptographic signatures.

## API Framework Design

| Class | Responsibility |
|---|---|
| APIConfig | Loads environment-specific configuration |
| APIBase | Creates reusable request specifications |
| APIEndpoints | Centralizes API endpoint paths |
| AuthUtils | Provides reusable authentication methods |
| APIExtentReport | Manages API HTML reporting |
| APIReportListener | Integrates reporting with TestNG |

## Project Structure

```text
selenium-java-hybrid-framework
│
├── .github
│   └── workflows
│       └── selenium-tests.yml
│
├── src
│   ├── main
│   │   └── java
│   │       └── com.sdet
│   │           ├── config
│   │           ├── driver
│   │           ├── pages
│   │           └── utilities
│   │
│   └── test
│       ├── java
│       │   └── com.sdet
│       │       ├── base
│       │       ├── tests
│       │       ├── testUtils
│       │       ├── api
│       │       └── apiUtils
│       │
│       └── resources
│           ├── config.properties
│           ├── api.properties
│           ├── testdata.csv
│           ├── api-testdata.csv
│           ├── api-negative-testdata.csv
│           └── user-schema.json
│
├── .gitignore
├── pom.xml
├── testng.xml
└── api-testng.xml
```

## Test Scenarios

### UI Test Scenarios

| Test Scenario | Expected Result |
|---|---|
| Valid Login | User successfully logs in |
| Invalid Login | Appropriate validation message displayed |
| Logout | User redirected to login page |

### API Test Scenarios

| Test Scenario | Expected Result |
|---|---|
| GET User | Verify user details |
| GET Invalid User | Verify unsuccessful response |
| Create User | Verify resource creation response |
| Update User (PATCH) | Verify partial update response |
| Update User (PUT) | Verify full update response |
| Delete User | Verify deletion response |
| Authentication Tests | Verify valid and invalid authentication scenarios |
| Data-Driven Tests | Verify multiple positive and negative test data sets |

## Data-Driven Testing

UI and API test data are maintained externally in CSV files.

Example UI test data:

```csv
username,password,scenario
tomsmith,SuperSecretPassword!,validLogin
invaliduser,wrongpassword,invalidLogin
```

TestNG DataProviders read the CSV data and execute test methods with multiple data sets.

## Test Reporting

The framework supports both Extent Reports and Allure Reports.

### Allure Reports

Separate Allure reports are generated for UI and API execution.

- UI Allure results: `target/allure-results-ui/`
- API Allure results: `target/allure-results-api/`
- UI HTML report: `target/allure-report-ui/`
- API HTML report: `target/allure-report-api/`

To generate reports locally:

```bash
mvn allure:report -Pui
mvn allure:report -Papi
```

The generated HTML report can be opened using a local web server.

### Extent Reports

- UI: `test-output/UI/ExtentReport.html`
- API: `test-output/API/APIExtentReport.html`

## Execution Results

Latest verified GitHub Actions execution:

**UI Automation**

- Total tests: 3
- Passed: 3
- Failed: 0

**API Automation**

- Total tests: 26
- Passed: 26
- Failed: 0

## CI/CD Integration

GitHub Actions automates UI and API test execution.

The workflow:

- Triggers on pushes and pull requests to the main branch.
- Supports manual execution.
- Sets up Java 17.
- Executes Selenium UI tests in headless mode.
- Executes REST Assured API tests.
- Generates separate UI and API Allure HTML reports.
- Uploads Allure reports, TestNG reports, screenshots, and test results as workflow artifacts.

The latest verified workflow completed successfully.

## How to Run the Project

### Prerequisites

- Java 17 or higher.
- Maven.
- Chrome or Firefox browser for local UI execution.
- Git.

### Run UI Tests

```bash
mvn clean test -Pui -Dheadless=true
```

### Run API Tests

```bash
mvn clean test -Papi -Denvironment=qa
```

### Generate UI Allure Report

```bash
mvn allure:report -Pui
```

### Generate API Allure Report

```bash
mvn allure:report -Papi
```

### Execution Steps

1. Clone the repository.
2. Import the project as an existing Maven project.
3. Update Maven dependencies.
4. Configure browser and application settings in `config.properties`.
5. Configure API settings in `api.properties`.
6. Execute the required Maven profile.

## Future Enhancements

- JDBC database validation.
- Cucumber BDD integration.
- Additional API integration scenarios.
- Expanded cross-browser test coverage.

## GitHub Repository

[selenium-java-hybrid-framework](https://github.com/sapna21/selenium-java-hybrid-framework)

## Author

SDET Automation Portfolio Project