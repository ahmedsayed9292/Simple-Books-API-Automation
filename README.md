# SimpleBooks API Testing Framework

## Project Overview

### Purpose
This project is a comprehensive API testing framework designed to test the SimpleBooks API. It provides automated testing capabilities using Behavior-Driven Development (BDD) approach with Cucumber, ensuring reliable and maintainable test scenarios.

### Technologies Used
- **Java 17** - Primary programming language
- **Rest Assured 5.4.0** - HTTP client for API testing
- **Cucumber 7.14.0** - BDD framework for test scenarios
- **TestNG 7.8.0** - Testing framework for test execution
- **Maven** - Build automation and dependency management
- **Allure 2.24.0** - Test reporting framework
- **Jackson 2.16.1** - JSON serialization/deserialization
- **SLF4J & Logback** - Logging framework

### Testing Approach
The framework follows a layered architecture:
- **Feature Layer**: Cucumber feature files written in Gherkin syntax
- **Step Definition Layer**: Java classes implementing the step definitions
- **Base Layer**: Core API interaction methods and utilities
- **Configuration Layer**: Environment-specific configurations and specifications

