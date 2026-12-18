# DemoWebShop – Selenium Java Automation Framework with Healenium

A web UI automation framework built using Selenium WebDriver, Java, Cucumber BDD, Page Object Model (POM), and Healenium Self-Healing technology.

## Project Overview

This framework automates key user journeys on the Demo Web Shop application, including registration, login, product search, product details, shopping cart, checkout, and order management.

It is designed with reusable components, maintainable page objects, centralized configuration, reporting, logging, and self-healing locator capabilities.

## Technology Stack

- Java 21
- Selenium WebDriver 4.54.0
- Cucumber BDD 7.34.9
- JUnit Platform Suite 1.14.2
- Maven
- Page Object Model (POM)
- Healenium Web 3.7.0
- Allure Reports 3.2.0
- Log4j2 2.26.1
- Docker and Docker Compose
- Azure Pipelines
- Git and GitHub

## Key Features

- Automated UI testing using Selenium and Java.
- BDD scenarios written using Gherkin and Cucumber.
- Page Object Model for reusable and maintainable code.
- Self-healing locators using Healenium.
- Explicit waits and reusable utility methods.
- Centralized browser and application configuration.
- Environment-variable-based credential management.
- Logging using Log4j2.
- Test execution reporting using Allure.
- Smoke and regression test tagging.
- CI/CD pipeline configuration using Azure Pipelines.

## Automated Test Scenarios

- User registration
- User login and validation
- Product search
- Product details verification
- Shopping cart operations
- Checkout process
- Order history and order details

## Project Structure

```text
DemoWebShop-Healenium-Automation/
│
├── healenium/
│   ├── db/
│   ├── selenoid-config/
│   ├── shell-installation/
│   └── docker-compose*.yaml
│
├── src/
│   ├── main/java/
│   │   └── com.demowebshop/
│   │       ├── base/
│   │       ├── constants/
│   │       ├── pages/
│   │       └── utilities/
│   │
│   └── test/
│       ├── java/com.demowebshop/
│       │   ├── context/
│       │   ├── hooks/
│       │   ├── runner/
│       │   └── stepdefinitions/
│       │
│       └── resources/
│           ├── config/
│           ├── features/
│           └── healenium.properties
│
├── .gitignore
├── azure-pipelines.yml
├── pom.xml
└── README.md
```

## Prerequisites

Install the following before running the framework:

- JDK 21
- Maven
- IntelliJ IDEA or another Java IDE
- Docker Desktop
- Git

## Configuration

Update the application configuration in:

`src/test/resources/config/config.properties`

Configure login credentials through environment variables:

```text
TEST_USER_EMAIL
TEST_USER_PASSWORD
INVALID_USER_PASSWORD
INVALID_USER_EMAIL
```

Do not store actual passwords or credentials in source code.

## Running the Tests

Run the complete test suite using Maven:

```bash
mvn verify
```

Execute smoke scenarios by configuring the Cucumber runner tag:

```text
@smoke
```

Execute regression scenarios:

```text
@regression
```

## Healenium Setup

Healenium uses Docker-based services for locator recovery and selector history.

Start the required Healenium services using the appropriate Docker Compose configuration in the `healenium/` directory.

Healenium dashboard:

`http://localhost:7878/healenium/report`

## Test Reports

Allure reports are generated automatically after Maven test execution.

Reports are organized using timestamp-based folders under the `reports/` directory.

## CI/CD Integration

The project includes an `azure-pipelines.yml` file for configuring automated Maven test execution through Azure DevOps Pipelines.

The pipeline can be triggered when changes are pushed to the configured Git branch.

## Repository

GitHub: https://github.com/VenkataRavi2003/DemoWebShop-Healenium-Automation

## Author

Yerragadda Venkata Ravi

QA Automation Engineer | Selenium | Java | Cucumber BDD | Healenium
