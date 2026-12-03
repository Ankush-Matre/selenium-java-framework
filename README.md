# Selenium Java Test Automation Framework 🚀

> Enterprise-grade, end-to-end Web Test Automation Framework built with **Java 17 + Selenium 4 + TestNG + Maven**
> Designed for **real-world projects, CI/CD, and portfolio showcase**.

<p align="left">
  <img src="https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Selenium-4.22.0-43B02A?style=for-the-badge&logo=selenium" />
  <img src="https://img.shields.io/badge/TestNG-7.10.2-red?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Maven-3.9-blue?style=for-the-badge&logo=apachemaven" />
  <img src="https://img.shields.io/badge/CI-GitHub_Actions-2088FF?style=for-the-badge&logo=githubactions" />
  <img src="https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge" />
</p>

<p>
  <a href="https://github.com/YOUR_USERNAME/selenium-java-test-automation-framework/actions"><img src="https://github.com/YOUR_USERNAME/selenium-java-test-automation-framework/actions/workflows/ci.yml/badge.svg" /></a>
  <img src="https://img.shields.io/github/last-commit/YOUR_USERNAME/selenium-java-test-automation-framework" />
  <img src="https://img.shields.io/github/repo-size/YOUR_USERNAME/selenium-java-test-automation-framework" />
</p>

---

## 📌 Why This Framework?

Most Selenium projects are just scripts. This is a **production-ready framework** — the kind used in real QA teams.

It solves real problems recruiters care about:

| Recruiter Question | This Framework Answers |
| :--- | :--- |
| Can you structure a project? | ✅ Clean Page Object Model + layered architecture |
| Can you handle flaky tests? | ✅ Smart waits, Retry Analyzer, screenshots on failure |
| Can you do Data-Driven testing? | ✅ Excel, JSON & TestNG DataProvider |
| Can you run tests in parallel? | ✅ ThreadLocal driver, parallel methods & browsers |
| Can you do CI/CD? | ✅ GitHub Actions on every push |
| Can you report results? | ✅ Extent Reports with screenshots + logs |

---

## ✨ Key Features

- ✅ **Page Object Model (POM)** + Page Factory — clean, maintainable, reusable
- ✅ **Cross-Browser Testing** — Chrome, Firefox, Edge (Headed + Headless)
- ✅ **Parallel Execution** — ThreadLocal WebDriver, run methods / browsers in parallel
- ✅ **Data-Driven Testing** — Excel, JSON, TestNG `@DataProvider`
- ✅ **Smart Waits** — No `Thread.sleep()`, only explicit waits
- ✅ **Auto-Retry for Flaky Tests** — Failed tests retry automatically (2x)
- ✅ **Rich Reporting** — Extent Reports with pass/fail, logs & screenshots on failure
- ✅ **Config-Driven** — One `config.properties` controls browser, URL, timeout, env
- ✅ **CI/CD Ready** — GitHub Actions runs full suite on every push / PR
- ✅ **Logging** — Log4j2 structured logs for debugging

---

## 🏗️ Architecture

```text
selenium-java-test-automation-framework/
│
├── src/main/java/com/qa/
│   ├── base/          → DriverFactory (ThreadLocal), BaseTest
│   ├── config/        → ConfigReader (properties + -D overrides)
│   ├── pages/         → LoginPage, DashboardPage, BasePage (POM)
│   └── utils/         → WaitUtils, ScreenshotUtils, ExcelUtils,
│                          JsonUtils, ExtentManager, TestListener, RetryAnalyzer
│
├── src/test/java/com/qa/tests/
│   ├── LoginTests.java       → Valid + Invalid login, Data-Driven
│   └── DashboardTests.java   → Secure area verification
│
├── src/test/resources/
│   ├── config.properties    → browser, baseUrl, timeout, env
│   ├── testdata/             → login.json, Excel test data
│   └── log4j2.xml            → Logging config
│
├── testng.xml                → Regression suite (parallel methods)
├── testng-parallel.xml       → Cross-browser parallel suite
├── pom.xml                   → Maven dependencies & plugins
└── .github/workflows/ci.yml → GitHub Actions CI
```

### 🔄 Test Execution Flow

```text
TestNG → BaseTest (@BeforeMethod) → DriverFactory (ThreadLocal Driver)
       → Page Object → WaitUtils → Action
       → TestListener → Screenshot on Failure → Extent Report
       → DriverFactory.quit()
```

---

## 🚀 Quick Start

### Prerequisites
- Java 17+
- Maven 3.9+
- Chrome / Firefox installed
- Git

### 1. Clone
```bash
git clone https://github.com/YOUR_USERNAME/selenium-java-test-automation-framework.git
cd selenium-java-test-automation-framework
```

### 2. Run All Tests
```bash
mvn clean test
```

### 3. Run Specific Test
```bash
mvn test -Dtest=LoginTests
```

### 4. Run in Different Browser / Headless
```bash
mvn test -Dbrowser=firefox -Dheadless=true
mvn test -Dbrowser=chrome -Dheadless=true -Denv=qa
```

### 5. Run Parallel Cross-Browser
```bash
mvn test -DsuiteXmlFile=testng-parallel.xml
```

---

## ⚙️ Configuration

Edit `src/test/resources/config.properties`:

```properties
browser=chrome
headless=false
baseUrl=https://the-internet.herokuapp.com/login
timeout=15
env=qa
```

> You can override anything from CLI without editing code: `-Dbrowser=firefox -Dheadless=true`

---

## 🧪 Test Coverage

| Test Class | Scenario | Type |
| :--- | :--- | :--- |
| `LoginTests` | Valid login navigates to secure area | Positive |
| `LoginTests` | Invalid login shows error message | Negative / Data-Driven |
| `DashboardTests` | Secure area heading is displayed | Smoke |

**Demo App Used:** [the-internet.herokuapp.com](https://the-internet.herokuapp.com/login) — a real, stable test site.
Valid credentials for demo: `tomsmith` / `SuperSecretPassword!`

---

## 📊 Reporting

After execution:

```text
test-output/
├── ExtentReport.html      → Open in browser — main report
└── screenshots/           → Failure screenshots with timestamp
```

**What the report shows:**
- Pass / Fail / Skip summary
- Test name, duration, logs
- Screenshot attached automatically on failure
- System info: Browser, OS, Framework version

> In CI, the report is uploaded as an artifact on every run — see **Actions** tab.

---

## 🔁 CI/CD — GitHub Actions

Every push / pull request automatically:

1. Sets up Java 17
2. Runs `mvn clean test -Dheadless=true`
3. Uploads `ExtentReport.html` + screenshots as artifact

File: `.github/workflows/ci.yml`

Check status here: **Actions** tab → `Selenium CI`

---

## 🛠️ Tech Stack

| Category | Technology |
| :--- | :--- |
| Language | Java 17 |
| Automation | Selenium WebDriver 4.22.0 |
| Test Framework | TestNG 7.10.2 |
| Build Tool | Maven |
| Driver Management | WebDriverManager 5.9.2 |
| Reporting | Extent Reports 5.1.1 |
| Data | Apache POI (Excel), Jackson (JSON) |
| Logging | Log4j2 |
| CI/CD | GitHub Actions |

---

## 📈 What I Can Add Next

- [ ] Cucumber BDD (Gherkin) layer
- [ ] RestAssured API testing + API + UI combined framework
- [ ] Selenium Grid / Docker for distributed execution
- [ ] Allure Reports
- [ ] Jenkins pipeline

> ⭐ **Star this repo if you find it useful — it helps others discover it!**

---

## 👤 Author

**Your Name**
QA Automation Engineer | Java • Selenium • TestNG • CI/CD

- 💼 LinkedIn: `https://www.linkedin.com/in/Ankush-](https://www.linkedin.com/in/ankush-matre-29aa39259`
- 🐙 GitHub: `https://github.com/Ankush-Matre`
- 📧 Email: `ankushmatre4321@gmail.com`

> Open to **QA Automation / SDET** opportunities. Feel free to connect!

---

## 🤝 Contributing

1. Fork this repo
2. Create branch: `feature/your-feature`
3. Run: `mvn clean test`
4. Open a Pull Request with Extent Report screenshot

---

## 📝 License

This project is licensed under the **MIT License** — see [LICENSE](LICENSE) for details.
