Selenium Automation Framework – Cucumber BDD

Overview
- This repository contains an end-to-end Selenium Automation Framework built using Java and Cucumber (BDD).
- The framework is designed following industry best practices to ensure scalability, maintainability, and readability for real-world test automation projects.
- This project was developed as part of the “Learn Cucumber BDD with Java – MasterClass Selenium Framework” course.

Tech Stack
- Java
- Selenium WebDriver
- Cucumber (BDD)
- Maven
- TestNG
- Gherkin

Framework Design

- Page Object Model (POM) for better code maintainability
- Behavior Driven Development (BDD) using Cucumber & Gherkin
- Reusable Step Definitions
- Data-driven testing support
- Cross-browser execution
- Centralized configuration management
- Detailed test execution reports

Project Structure

Selenium_Framework_E2E
│
├── src/test/java
│   ├── stepDefinitions
│   ├── pageObjects
│   ├── runners
│   └── utilities
│
├── src/test/resources
│   ├── features
│   └── config
│
├── pom.xml
└── README.md

How to Run the Tests

Prerequisites
Java (JDK 8 or higher)
Maven
Any IDE (IntelliJ / Eclipse)
Chrome / Firefox browser

Steps

1. Clone the repository:
git clone https://github.com/rutujaborkar-dev/Selenium_Framework_E2E.git

2. Import the project as a Maven project

3. Update browser/config values if required

4. Run tests using: mvn test


Reporting
- Generates readable Cucumber reports
- Easy to analyze test execution results
- Supports integration with CI/CD tools

Certification

- This project is aligned with the Udemy certification.
- Learn Cucumber BDD with Java – MasterClass Selenium Framework.

Author

Rutujaborkar
🔗 GitHub: https://github.com/rutujaborkar-dev

