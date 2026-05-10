# 🚀 Selenium BDD Automation Framework with CI/CD

## 🔧 Tech Stack

- Selenium WebDriver (Java)
- Cucumber (BDD)
- TestNG / JUnit
- Maven
- GitHub Actions (CI/CD)
- Allure Reports

---

## 💡 Overview

This project is a Selenium-based automation framework developed using Java with Behavior-Driven Development (BDD) approach using Cucumber.

The framework is designed with a scalable and maintainable architecture using Page Object Model (POM), and it integrates Continuous Integration using GitHub Actions to automatically execute tests on every code push.

---

## ⚙️ Key Features

- BDD implementation using Cucumber (Gherkin syntax)
- Page Object Model (POM) for maintainability
- Reusable step definitions and utility methods
- Data-driven testing support
- Explicit waits for synchronization
- CI/CD integration using GitHub Actions
- Allure report generation and artifact storage

---

## 📂 Project Structure

```
src/
│
├── main/java
│   ├── pages/
│   ├── base/
│   ├── utils/
│
├── test/java
│   ├── stepdefinitions/
│   ├── runners/
│
├── test/resources
│   ├── features/
│   ├── config/
```

---

## ▶️ How to Run the Project

### Install dependencies
mvn clean install

### Run tests
mvn test

---

## 🔄 CI/CD Integration

- Triggered on every code push
- Steps:
  - Checkout code
  - Setup Java
  - Install dependencies
  - Run tests
  - Generate Allure report
  - Upload report as artifact

---

## 📊 Reporting

- Allure reports generated after execution
- Available as artifacts in GitHub Actions

---

## 👨‍💻 Author

Sri Sai  Kadiyala
Automation Test Engineer  
GitHub: https://github.com/Srisai8686
