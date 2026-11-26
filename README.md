# REST Assured API Automation Framework

A Java API automation framework built with REST Assured, TestNG, Maven, and Jackson. It demonstrates reusable request specifications and API client helpers, environment-based configuration, JSON test data, POJO serialization, CRUD API tests, and OAuth 2.0 client-credentials token handling.

## Framework capabilities

- Reusable API request specifications and API client methods
- Environment selection through configuration
- GET, POST, PUT, and DELETE test coverage
- JSON test data and Java POJOs for request/response data
- OAuth 2.0 client-credentials token retrieval, reuse, and expiry handling
- Maven and TestNG test execution
- Jenkins pipeline with JUnit result publishing

## Requirements

- Java 11 or later
- Maven 3.8 or later
- Access to the API environments configured for your own use

## Configure locally

The real `config.properties` file is intentionally excluded because it can contain environment URLs and OAuth client credentials.

1. Copy `src/test/resources/config.example.properties` to `src/test/resources/config.properties`.
2. Replace the example URLs with API and OAuth endpoints you are authorized to use.
3. Set the OAuth client ID and secret for your environment. Keep this local file private.
4. Set the `environment` property to the matching environment key, such as `qa`, `uat`, or `prod`.

Do not commit `config.properties`, access tokens, or real credentials. The `.gitignore` excludes the local config file.

## Run the tests

From the repository root, run:

```bash
mvn clean test
```

Surefire XML results are written under `target/surefire-reports/`.

## Jenkins

The included `Jenkinsfile` expects a Windows Jenkins agent with Java and Maven available on `PATH`, plus the Credentials and Pipeline plugins. In Jenkins, add a **Secret file** credential with ID `api-framework-config`; its contents should be a configured `config.properties` file. The pipeline copies it into the workspace for the test run, publishes Surefire results, archives the reports, and removes the local config file afterward.

## Project structure

```text
src/test/java/
  base/             Shared test setup
  clients/          Reusable API client operations
  config/           Configuration reader
  models/           Request and test-data POJOs
  specifications/   Request specifications
  tests/            API and authenticated test classes
  utils/            Token and JSON test-data helpers
src/test/resources/
  config.example.properties
  testdata.json
testng.xml
Jenkinsfile
pom.xml
```

## Portfolio note

This repository is a learning project. Configure it with a test environment you control before running the suite, and do not publish private service endpoints or credentials.
