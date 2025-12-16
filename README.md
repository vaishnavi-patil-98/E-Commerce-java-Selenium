# bstack-automation
Automation Testing Framework for bstackdemo.com using Java, Selenium, TestNG, and POM.

## What's included
- Page Object Model structure
- Test classes for Login, AddToCart and Checkout
- WebDriverFactory using WebDriverManager
- ExtentReports integration
- testng.xml
- Docker Compose file for Selenium Grid (standalone)
- Jenkinsfile (declarative pipeline)
- pom.xml

## How to run locally
1. Install Java 11+ and Maven
2. From project root run:
   mvn clean test -Dbrowser=chrome

Available browsers: chrome, firefox, edge

## Notes
- Tests are written against https://bstackdemo.com/
- By default tests use local WebDriver via WebDriverManager. For remote execution set -DremoteUrl=<selenium-grid-url>
