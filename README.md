# miniautomationproject
Selenium Automation Testing Framework
 
This project is a Selenium-based automation testing framework developed using Java, Selenium WebDriver, TestNG, and Page Object Model (POM) design pattern. The framework is designed to automate real-world web applications with reusable components, dynamic waits, assertions, and modular test execution.
 
Features
 
- Implemented Page Object Model (POM) for better code maintainability and reusability.
- Used Selenium WebDriver for browser automation.
- Integrated TestNG for test execution and reporting.
- Created reusable WaitUtils for handling dynamic web elements using explicit waits.
- Implemented Utility class for reading configuration properties dynamically.
- Added assertions for validation of expected vs actual results.
- Used JavaScriptExecutor for handling dynamic elements and scrolling.
- Automated real-world scenarios including:
  - Amazon Website Automation
    - Search Dell laptops and Motorola 5G phones
    - Validate search results
    - Add multiple products to cart
    - Fetch individual product prices
    - Calculate total price and validate against subtotal using assertions
 
Tech Stack
- Language: Java
- Automation Tool: Selenium WebDriver
- Testing Framework: TestNG
- Build Tool: Maven
- Design Pattern: Page Object Model (POM)
- IDE: Eclipse / IntelliJ
 
Framework Structure
 
- BaseTest → Browser setup and teardown
- Pages → Page classes for web elements and actions
- WaitUtils → Reusable explicit waits
- Utility → Config file handling
- Test Classes → End-to-end automation scenarios
 
Key Learnings
 
This project helped in understanding:
 
- Real-time Selenium automation
- Dynamic element handling
- CSS Selectors & XPath strategies
- Explicit waits vs Thread.sleep
- Assertions and validations
- Framework design using reusable components
 
