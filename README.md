# Selenium Java Hybrid Automation Framework

## Project Overview

A Java-based hybrid test automation framework designed for Web UI and REST API automation.

This framework combines Selenium WebDriver for UI testing and REST Assured for API testing. It uses the Page Object Model (POM), reusable components, TestNG, and Maven to support maintainable and scalable automation.

The project demonstrates practical automation engineering concepts, including:

- UI and API automation
- Data-driven testing
- Parallel test execution
- API authentication testing
- Reusable framework components
- Test reporting with Allure and Extent Reports
- CI/CD integration using GitHub Actions

## Technology Stack

| Technology            | Purpose                           |
| --------------------- | --------------------------------- |
| Java 17               | Programming language              |
| Selenium WebDriver    | UI automation                     |
| REST Assured          | API automation                    |
| TestNG                | Test execution and assertions     |
| Maven                 | Build and dependency management   |
| Page Object Model     | UI framework design               |
| ThreadLocal           | Thread-safe WebDriver management  |
| CSV                   | External test data                |
| Properties Files      | Configuration management          |
| WireMock              | Mock API authentication scenarios |
| JSON Schema Validator | API response schema validation    |
| Extent Reports        | HTML test reporting               |
| Allure Reports        | Detailed test execution reporting |
| Git & GitHub          | Version control                   |
| GitHub Actions        | CI/CD automation                  |

## Framework Architecture

The framework separates UI and API automation into independent layers while sharing common test execution and reporting infrastructure.

### UI Automation Layer

- TestNG test classes
- Page Object Model (POM)
- Reusable BasePage methods
- DriverFactory and DriverManager
- Browser and configuration management

### API Automation Layer

- REST Assured test classes
- Reusable UserAPI methods
- Centralized API endpoints
- Reusable request specifications
- Authentication utilities
- Environment-based configuration

### Shared Infrastructure

- TestNG listeners
- Retry mechanism
- Data providers
- Allure and Extent reporting
- Maven execution profiles
- GitHub Actions CI/CD

## Framework Features

### UI Automation

- Page Object Model (POM).
- Reusable BasePage methods.
- Chrome and Firefox browser support.
- ThreadLocal WebDriver management.
- Parallel test execution using TestNG.
- Data-driven testing using TestNG DataProviders.
- External test data stored in CSV files.
- Configuration management using properties files.
- Automatic screenshot capture on test failure.
- Extent HTML reporting.
- Allure reporting with test steps and parameter details.

### API Automation

- REST Assured API automation.
- GET, POST, PUT, PATCH, and DELETE request testing.
- Positive and negative API testing.
- Reusable API request specifications.
- Centralized API endpoint management.
- Environment-based configuration.
- Response-time validation.
- JSON Schema validation support.
- CSV-based data-driven testing.
- Reusable authentication utilities.
- Parallel execution at the TestNG class level.
- Extent HTML API reporting.
- Allure reporting with request and response attachments.

### Authentication Testing

The framework includes mocked authentication scenarios for:

- Basic Authentication
- Bearer Token Authentication
- OAuth 2.0 Client Credentials
- JWT Authentication
- API Key Authentication

WireMock simulates authentication responses, including successful and unsuccessful scenarios.

These tests demonstrate client-side request handling and mocked server responses. They do not represent integration with real authentication providers or cryptographic validation of real JWT signatures.

## API Framework Design

| Class             | Responsibility                                             |
| ----------------- | ---------------------------------------------------------- |
| APIBase           | Creates reusable API request specifications                |
| APIEndpoints      | Centralizes API endpoint paths                             |
| AuthUtils         | Provides reusable authentication methods                   |
| UserAPI           | Handles reusable GET, POST, PUT, PATCH and DELETE requests |
| APIExtentReport   | Manages API Extent reporting                               |
| APIReportListener | Integrates API reporting with TestNG                       |
| APIDataProvider   | Provides external CSV test data                            |
| APICSVReader      | Reads API test data from CSV files                         |

## Project Structure

```text
selenium-java-hybrid-framework

├── src
│   ├── main
│   │   └── java
│   │       └── com.sdet
│   │           ├── api
│   │           ├── config
│   │           ├── driver
│   │           ├── pages
│   │           └── utilities
│   │
│   └── test
│       ├── java
│       │   └── com.sdet
│       │       ├── api
│       │       ├── apiUtils
│       │       ├── base
│       │       ├── tests
│       │       └── testUtils
│       │
│       └── resources
│           ├── config.properties
│           ├── api.properties
│           ├── testdata.csv
│           ├── api-testdata.csv
│           ├── api-negative-testdata.csv
│           └── user-schema.json
││
├── .github
│   └── workflows
│       └── selenium-tests.yml
├── .gitignore
├── pom.xml
├── testng.xml
└── api-testng.xml
```

## Test Scenarios

### UI Test Scenarios

| Test Scenario | Expected Result                          |
| ------------- | ---------------------------------------- |
| Valid Login   | User successfully logs in                |
| Invalid Login | Appropriate validation message displayed |
| Logout        | User redirected to login page            |

### API Test Scenarios

| Test Scenario        | Expected Result                                   |
| -------------------- | ------------------------------------------------- |
| GET User             | Verify user details                               |
| GET Invalid User     | Verify unsuccessful response                      |
| Create User          | Verify resource creation response                 |
| Update User (PATCH)  | Verify partial update response                    |
| Update User (PUT)    | Verify full update response                       |
| Delete User          | Verify deletion response                          |
| Authentication Tests | Verify valid and invalid authentication scenarios |
| Data-Driven Tests    | Verify multiple positive and negative data sets   |

**Note:** The CRUD tests use JSONPlaceholder. Its simulated write operations do not persist changes to a real database.

## Data-Driven Testing

UI and API test data are maintained externally in CSV files.

### Example UI Test Data

```csv
username,password,scenario
tomsmith,SuperSecretPassword!,validLogin
invaliduser,wrongpassword,invalidLogin
```

TestNG DataProviders read external CSV data and execute test methods with multiple data sets.

The API framework also uses separate CSV files for positive and negative test scenarios.

## Test Reporting

The framework integrates both Extent Reports and Allure Reports.

### Allure Reports

Separate Allure result directories are configured for UI and API execution.

| Report                 | Location                     |
| ---------------------- | ---------------------------- |
| UI Allure Results      | `target/allure-results-ui/`  |
| API Allure Results     | `target/allure-results-api/` |
| UI Allure HTML Report  | `target/allure-report-ui/`   |
| API Allure HTML Report | `target/allure-report-api/`  |

Allure reports provide:

- Test execution status
- Test descriptions and steps
- Test parameters
- API request and response attachments
- Test execution details

Generate reports locally:

```bash
mvn allure:report -Pui
mvn allure:report -Papi
```

### Extent Reports

Separate HTML reports are maintained for UI and API automation.

| Report            | Location                               |
| ----------------- | -------------------------------------- |
| UI Extent Report  | `test-output/UI/ExtentReport.html`     |
| API Extent Report | `test-output/API/APIExtentReport.html` |

## Execution Results

Latest verified execution results:

### UI Automation

| Metric      | Result |
| ----------- | -----: |
| Total Tests |      3 |
| Passed      |      3 |
| Failed      |      0 |

### API Automation

| Metric      | Result |
| ----------- | -----: |
| Total Tests |     26 |
| Passed      |     26 |
| Failed      |      0 |
| Skipped     |      0 |

### Build Verification

- Local Maven API execution: Successful
- TestNG class-level parallel execution: Verified
- GitHub Actions workflow: Successful
- UI and API Allure report generation: Verified
- Extent report generation: Verified

## CI/CD Integration

GitHub Actions automates UI and API test execution.

The workflow is configured to:

- Trigger on pushes to the main branch.
- Trigger on pull requests targeting the main branch.
- Support manual execution through `workflow_dispatch`.
- Set up Java 17.
- Execute Selenium UI tests in headless mode.
- Execute REST Assured API tests using the QA environment.
- Generate separate UI and API Allure HTML reports.
- Upload test reports, screenshots, and results as workflow artifacts.

Workflow file:

```text
.github/workflows/selenium-tests.yml
```

The latest verified GitHub Actions workflow completed successfully.

## How to Run the Project

### Prerequisites

- Java 17 or higher
- Maven
- Chrome or Firefox browser for local UI execution
- Git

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
2. Import the project into Eclipse as an existing Maven project.
3. Update Maven dependencies.
4. Configure browser and application settings in `config.properties`.
5. Configure API settings in `api.properties`.
6. Execute the required Maven profile.

If Maven is not available as a Windows command, the Maven goals can also be executed through Eclipse using **Run As → Maven build**.

## Future Enhancements

- JDBC database validation.
- Cucumber BDD integration.
- Expanded API integration scenarios.
- Additional cross-browser test coverage.

## GitHub Repository

[selenium-java-hybrid-framework](https://github.com/sapna21/selenium-java-hybrid-framework)

## Author

SDET Automation Portfolio Project
