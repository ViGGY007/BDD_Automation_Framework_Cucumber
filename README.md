# 🥒 BDD Automation Framework — Cucumber + Selenium + TestNG

![Java](https://img.shields.io/badge/Java-11-orange?logo=java)
![Selenium](https://img.shields.io/badge/Selenium-4.18.1-green?logo=selenium)
![Cucumber](https://img.shields.io/badge/Cucumber-7.15.0-brightgreen?logo=cucumber)
![TestNG](https://img.shields.io/badge/TestNG-7.9.0-red)
![Maven](https://img.shields.io/badge/Maven-Build-blue?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-lightgrey)

A production-grade **BDD (Behaviour Driven Development)** test automation framework built from scratch using **Java, Selenium WebDriver, Cucumber, and TestNG**. Designed with scalability, maintainability, and CI/CD readiness in mind.

> **Test Target:** [SauceDemo](https://www.saucedemo.com) — a standard e-commerce practice application covering login, inventory, and cart workflows.

---

## 📋 Table of Contents

- [Framework Architecture](#-framework-architecture)
- [Tech Stack](#-tech-stack)
- [Key Features](#-key-features)
- [Prerequisites](#-prerequisites)
- [Project Setup](#-project-setup)
- [How to Run Tests](#-how-to-run-tests)
- [Test Reports](#-test-reports)
- [Framework Design Decisions](#-framework-design-decisions)
- [Test Coverage](#-test-coverage)
- [Author](#-author)

---

## 🏗 Framework Architecture

```
BDD_Automation_Framework_Cucumber/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/bdd/
│       │       ├── pages/                  # Page Object Model classes
│       │       │   ├── LoginPage.java
│       │       │   ├── InventoryPage.java
│       │       │   └── CartPage.java
│       │       ├── stepDefinitions/        # Cucumber step bindings
│       │       │   ├── LoginSteps.java
│       │       │   ├── CartSteps.java
│       │       │   └── Hooks.java          # Before/After lifecycle + screenshots
│       │       ├── runners/
│       │       │   └── TestRunner.java     # Cucumber + TestNG entry point
│       │       └── utils/
│       │           ├── DriverManager.java  # ThreadLocal WebDriver management
│       │           └── ConfigReader.java   # Externalised config properties
│       └── resources/
│           ├── features/                   # Gherkin feature files
│           │   ├── Login.feature
│           │   └── Cart.feature
│           └── config.properties           # Environment configuration
├── testng.xml                              # TestNG suite definition
└── pom.xml                                 # Maven dependencies & build config
```

---

## 🛠 Tech Stack

| Tool / Library | Version | Purpose |
|---|---|---|
| Java | 11 | Core programming language |
| Selenium WebDriver | 4.18.1 | Browser automation |
| Cucumber | 7.15.0 | BDD framework (Gherkin) |
| TestNG | 7.9.0 | Test execution engine |
| WebDriverManager | 5.7.0 | Automatic ChromeDriver management |
| Maven | 3.x | Build & dependency management |
| Extent Reports | 1.14.0 | HTML test reporting |

---

## ✨ Key Features

- **BDD with Gherkin** — Human-readable `.feature` files written in plain English, bridging the gap between technical and non-technical stakeholders
- **Page Object Model (POM)** — Clean separation between UI locators, page actions, and test logic
- **ThreadLocal WebDriver** — Parallel execution-safe driver management; no shared state between threads
- **Hooks (Before/After)** — Centralised test lifecycle management with automatic screenshot capture on failure
- **Config Externalisation** — All environment URLs, credentials, and settings in `config.properties` — zero hardcoding
- **Tag-based Execution** — Run selective test suites using `@smoke`, `@regression`, `@login`, `@cart` tags
- **Data-Driven Testing** — `Scenario Outline` with `Examples` tables for multi-input validation
- **CI/CD Ready** — Executable via `mvn test` from any pipeline (Jenkins, Azure DevOps, GitLab CI)
- **Automatic Reporting** — HTML and JSON reports generated post-run in `target/cucumber-reports/`

---

## ✅ Prerequisites

Ensure the following are installed before running:

- [Java JDK 11+](https://adoptium.net/)
- [Maven 3.6+](https://maven.apache.org/download.cgi)
- [Google Chrome](https://www.google.com/chrome/) (latest)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/) (recommended IDE)

> **Note:** ChromeDriver is managed automatically by WebDriverManager. No manual driver download needed.

---

## 🚀 Project Setup

**1. Clone the repository**
```bash
git clone https://github.com/ViGGY007/BDD_Automation_Framework_Cucumber.git
cd BDD_Automation_Framework_Cucumber
```

**2. Install dependencies**
```bash
mvn clean install -DskipTests
```

**3. Configure environment** *(optional)*

Edit `src/test/resources/config.properties` to change the target URL or credentials:
```properties
base.url=https://www.saucedemo.com
valid.username=standard_user
valid.password=secret_sauce
```

---

## ▶ How to Run Tests

### Run all tests
```bash
mvn test
```

### Run only smoke tests
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

### Run only regression tests
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

### Run from IntelliJ
Right-click `TestRunner.java` → **Run**

### Run headless (no browser UI)
Uncomment this line in `DriverManager.java`:
```java
options.addArguments("--headless");
```

---

## 📊 Test Reports

After every run, reports are generated automatically at:

```
target/
└── cucumber-reports/
    ├── report.html   ← Open in browser for full visual report
    └── report.json   ← Used by CI/CD tools for pipeline integration
```

The HTML report includes step-by-step results, pass/fail status, execution time, and **failure screenshots** embedded directly in the report.

---

## 🧠 Framework Design Decisions

**Why ThreadLocal for WebDriver?**
ThreadLocal gives each test thread its own isolated WebDriver instance. This means the framework is parallel-execution safe out of the box — a critical requirement for enterprise CI/CD pipelines where test suite runtime needs to be minimised.

**Why TestNG over JUnit?**
TestNG provides richer support for parallel execution, test grouping, and suite-level configuration via `testng.xml`, which aligns better with enterprise automation needs.

**Why WebDriverManager?**
Eliminates the brittle manual process of downloading and version-matching ChromeDriver. WebDriverManager auto-detects the installed Chrome version and downloads the correct driver at runtime.

**Why config.properties over hardcoding?**
Environment-specific values (URLs, credentials) should never live in code. Externalising them means switching from staging to production requires a single file change, not a code edit and recompile.

---

## 🧪 Test Coverage

### Login Feature (`@login`)
| Scenario | Tag | Type |
|---|---|---|
| Successful login with valid credentials | `@smoke` | Positive |
| Login fails for locked out user | `@regression` | Negative |
| Login with invalid username/password (3 combinations) | `@regression` | Data-driven |

### Cart Feature (`@cart`)
| Scenario | Tag | Type |
|---|---|---|
| Add item to cart updates badge count | `@smoke` | Positive |
| Cart contains correct item after adding | `@regression` | Positive |

---

## 👤 Author

**Vignesh M** — QA Automation Engineer

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-blue?logo=linkedin)](https://www.linkedin.com/in/viggy007)
[![GitHub](https://img.shields.io/badge/GitHub-ViGGY007-black?logo=github)](https://github.com/ViGGY007)

---

> *"Quality is never an accident; it is always the result of intelligent effort."*
