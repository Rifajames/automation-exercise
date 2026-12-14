# Automation Exercise - UI Test Automation

A UI test automation project built using **Java, Selenium WebDriver, Cucumber, and Maven**. This project automates selected user journeys on [Automation Exercise](https://automationexercise.com/) and integrates automated execution with **GitHub Actions CI/CD**.

The framework follows the Page Object Model (POM) design pattern to keep test scenarios readable, maintainable, and reusable.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Selenium WebDriver | Browser automation |
| Cucumber | BDD test scenarios |
| Maven | Build and dependency management |
| JUnit Platform | Test execution |
| Git & GitHub | Version control |
| GitHub Actions | CI/CD pipeline |
| Python | Test execution summary generation |
| Gmail SMTP | Email notifications |

## Project Structure

```text
automation-exercise/
├── .github/
│   ├── scripts/
│   │   └── generate_test_summary.py
│   └── workflows/
│       └── automation-test.yml
├── src/
│   ├── main/
│   │   └── java/com/automation/
│   │       ├── driver/
│   │       ├── pages/
│   │       └── utils/
│   └── test/
│       ├── java/com/automation/
│       │   ├── hooks/
│       │   ├── runners/
│       │   └── steps/
│       └── resources/
│           ├── features/
│           └── config.properties
├── .gitignore
├── pom.xml
└── README.md
```

## Automated Test Scenarios

### Product Search

**Objective:** Verify that users can navigate to the product listing page and search for products.

| Test Step | Expected Result |
|---|---|
| Open the homepage | Homepage is displayed successfully |
| Click Products menu | Products page is opened |
| Validate All Products heading | Heading is displayed |
| Validate product listing | Product list is not empty |
| Search for `tshirt` | Search is executed |
| Validate search section | Searched Products heading is displayed |
| Validate search results | Relevant products are displayed |

## Framework Design

### Page Object Model (POM)

The framework separates page locators and browser interactions from test definitions.

- **Pages:** Store locators and reusable page actions.
- **Steps:** Connect Gherkin steps with page methods and assertions.
- **Hooks:** Manage browser setup, teardown, and screenshot capture.
- **Driver Manager:** Manage WebDriver initialization and lifecycle.
- **Utilities:** Provide reusable configuration and helper methods.

### Explicit Wait

Explicit waits are used to synchronize browser interactions with page elements, reducing flaky tests caused by timing issues.

### Screenshot on Failure

When a scenario fails, the framework captures a browser screenshot and attaches it to the Cucumber report. Screenshots are also saved under `target/screenshots/`.

## Run Tests Locally

### Prerequisites

- Java 17 or later
- Maven
- Google Chrome
- Git

### Clone the repository

```bash
git clone https://github.com/Rifajames/automation-exercise.git

cd automation-exercise
```

### Execute tests

```bash
mvn clean test
```

### Run tests in headless mode

```bash
mvn clean test -Dheadless=true
```

## Test Reports

After execution, Cucumber generates:

```text
target/
├── cucumber-reports/
│   ├── cucumber.html
│   ├── cucumber.json
│   ├── summary.txt
│   └── email-summary.html
└── screenshots/
```

- `cucumber.html`: Detailed test execution report.
- `cucumber.json`: Structured test execution results.
- `summary.txt`: Scenario and step execution statistics.
- `email-summary.html`: HTML email summary.
- `screenshots/`: Screenshots captured when scenarios fail.

## CI/CD - GitHub Actions

The project uses GitHub Actions to automatically execute UI tests.

### Workflow Triggers

| Trigger | Description |
|---|---|
| Push to main | Execute tests after changes reach main |
| Pull Request to main | Execute tests before merging |
| Daily schedule | Execute tests every day at 08:00 WIB |
| Manual trigger | Execute tests manually through GitHub Actions |

### Pull Request Workflow

1. Create a feature branch.
2. Implement changes and commit the code.
3. Push the feature branch to GitHub.
4. Create a Pull Request targeting `main`.
5. GitHub Actions executes the automation suite.
6. Merge is allowed only when required CI checks pass.

The `main` branch is protected against direct pushes.

### Scheduled Execution

The automation suite is scheduled to run daily at 08:00 WIB using GitHub Actions cron scheduling.

### Test Artifacts and Email Notifications

After each workflow execution:

- Cucumber HTML and JSON reports are uploaded as GitHub Actions artifacts.
- Screenshots are retained as artifacts when available.
- A Python script generates test execution statistics.
- An email notification is sent through Gmail SMTP.
- The email includes scenario counts, step counts, pass rate, workflow status, and report attachments.

## GitHub Secrets

The following repository secrets are required for email notifications:

| Secret | Description |
|---|---|
| `MAIL_USERNAME` | Gmail sender address |
| `MAIL_APP_PASSWORD` | Gmail App Password |
| `MAIL_TO` | Email recipient |

Sensitive credentials are stored in GitHub Secrets and are not committed to the repository.

## Future Improvements

- Expand UI automation coverage.
- Add login and registration scenarios.
- Integrate Allure reporting.
- Add cross-browser testing.
- Improve test data management.
- Integrate API testing.
- Add test execution history and trend analysis.

## Author

**Rifa**

GitHub: [@Rifajames](https://github.com/Rifajames)