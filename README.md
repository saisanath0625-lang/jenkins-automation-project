# Selenium Cucumber TestNG Automation Framework

## Project Description

This project automates login functionality testing for:

https://the-internet.herokuapp.com/login

The framework is developed using:

- Java
- Selenium WebDriver
- Cucumber BDD
- TestNG
- Maven

The framework validates:

- Valid Login
- Invalid Login
- Empty Fields Validation

---

# Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Selenium WebDriver | Browser Automation |
| Cucumber BDD | Behavior Driven Development |
| TestNG | Test Runner |
| Maven | Dependency Management |
| WebDriverManager | Driver Management |

---

# Project Structure

```text
selenium-cucumber-testng-framework/
│
├── src/test/java
│   ├── hooks
│   │   └── Hooks.java
│   │
│   ├── pages
│   │   └── LoginPage.java
│   │
│   ├── runners
│   │   └── TestRunner.java
│   │
│   ├── stepdefinitions
│   │   └── LoginSteps.java
│   │
│   └── utils
│       └── DriverFactory.java
│
├── src/test/resources
│   └── features
│       └── login.feature
│
├── pom.xml
│
└── README.md
```

---

# Test Scenarios Covered

## 1. Valid Login

- Enter valid username and password
- Verify user navigates to secure page
- Verify success message displayed

---

## 2. Invalid Login

- Enter invalid username and password
- Verify error message displayed

---

## 3. Empty Fields Validation

- Click login without entering credentials
- Verify validation/error message displayed

---

# Design Pattern Used

## Page Object Model (POM)

The framework follows Page Object Model design pattern:

- Separates page locators and actions
- Improves code reusability
- Enhances maintainability

---

# Framework Features

- Cucumber BDD Framework
- TestNG Runner
- Selenium WebDriver
- Maven Dependency Management
- Page Object Model
- Hooks for Setup and Teardown
- Data Driven Testing using Scenario Outline
- HTML Reporting
- Reusable Utility Classes

---

# Prerequisites

Install the following before running the project:

## 1. Java JDK 17

Verify installation:

```bash
java -version
```

---

## 2. Maven

Verify installation:

```bash
mvn -version
```

---

## 3. Eclipse IDE

OR

Any Java IDE.

---

# Setup Instructions

## Step 1

Clone or download the project.

---

## Step 2

Open the project in Eclipse.

---

## Step 3

Update Maven dependencies.

Right-click project:

```text
Maven → Update Project
```

---

## Step 4

Wait until all dependencies are downloaded.

---

# How to Run Tests

## Method 1: Run from Eclipse

Right-click:

```text
TestRunner.java
```

Select:

```text
Run As → TestNG Test
```

---

## Method 2: Run Using Maven

Open terminal in project directory.

Run:

```bash
mvn test
```

---

# Feature File

Location:

```text
src/test/resources/features/login.feature
```

Contains:

- Valid Login Scenario
- Invalid Login Scenario
- Empty Fields Scenario

---

# Reports

Cucumber HTML report generated at:

```text
target/cucumber-report.html
```

Open the file in browser to view execution report.

---

