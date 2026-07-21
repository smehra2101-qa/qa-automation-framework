# QA Automation Framework — Selenium (Java) + REST Assured + TestNG

A hybrid test automation framework demonstrating UI automation and API testing skills,
built with an industry-standard structure (Page Object Model, Maven, CI/CD).

![Java](https://img.shields.io/badge/Java-11-orange)
![Selenium](https://img.shields.io/badge/Selenium-4.21-green)
![TestNG](https://img.shields.io/badge/TestNG-7.10-blue)
![RestAssured](https://img.shields.io/badge/RestAssured-5.4-yellow)
![CI](https://github.com/YOUR-USERNAME/qa-automation-framework/actions/workflows/run-tests.yml/badge.svg)

## What this covers

- **UI automation** — Selenium WebDriver + Page Object Model, tested against [saucedemo.com](https://www.saucedemo.com)
  - Login (valid / invalid / locked-out user)
  - Add to cart flow
- **API testing** — REST Assured (Java) covering GET / POST / PUT / DELETE against a public API
  - Status code, response body, and JSON path assertions
- **CI/CD** — GitHub Actions runs the full suite automatically on every push/PR
- **Reporting** — TestNG/Surefire HTML reports, uploaded as CI artifacts

## Tech stack

| Layer          | Tool                          |
|----------------|--------------------------------|
| Language       | Java 11                       |
| UI automation  | Selenium WebDriver 4.x        |
| API testing    | REST Assured                  |
| Test runner    | TestNG                        |
| Build tool     | Maven                         |
| Driver mgmt    | WebDriverManager (no manual driver downloads) |
| CI/CD          | GitHub Actions                |

## Project structure

```
src/test/java
├── pages/       # Page Object classes (locators + actions for each page)
├── tests/       # UI test classes
├── api/         # API test classes (REST Assured)
└── utils/       # BaseTest (driver setup/teardown), helpers
testng.xml       # Test suite configuration
.github/workflows/run-tests.yml   # CI pipeline
```

## How to run locally

**Prerequisites:** Java 11+, Maven, Google Chrome installed.

```bash
git clone https://github.com/YOUR-USERNAME/qa-automation-framework.git
cd qa-automation-framework
mvn clean test
```

Test reports are generated at `target/surefire-reports/`.

## How to run in CI

Tests run automatically on every push to `main` via GitHub Actions
(see the badge above / the **Actions** tab of this repo). Chrome runs headless in CI.

## Adding new tests

- **New UI test:** add a Page Object under `pages/` (if the page doesn't exist yet),
  then add a `@Test` method in a class under `tests/`.
- **New API test:** add a `@Test` method in `api/`, following the existing REST Assured pattern.
- Register any new test class in `testng.xml`.

## Roadmap / things I'm adding next

- [ ] Data-driven tests (Excel/CSV/JSON input)
- [ ] Cucumber BDD layer (feature files + step definitions)
- [ ] ExtentReports HTML dashboard with screenshots on failure
- [ ] Cross-browser execution (Chrome/Firefox/Edge via config)
- [ ] Docker + Selenium Grid for parallel execution

---
*This is a personal automation portfolio project, actively maintained as I learn and add new testing scenarios.*
