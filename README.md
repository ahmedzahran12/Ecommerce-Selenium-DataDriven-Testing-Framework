# Automation Exercise - Selenium Test Framework

A robust, scalable, and data-driven Selenium test automation framework built using Java, TestNG, and Maven. This project goes beyond basic automation by implementing advanced design patterns such as the **Page Object Model (POM)** and **Fluent Interface**, resulting in highly readable, maintainable, and reliable test code.

## 🚀 Key Framework Features & Design Patterns

*   **Fluent Interface Pattern:** Page objects are designed using the fluent pattern, allowing for method chaining. This creates clean, readable test scripts that read almost like plain English.
    ```java
    // Example of Fluent usage in tests
    new RegisterPage(getDriver())
        .enterFirstName("John")
        .enterLastName("Doe")
        .enterEmail("john@example.com")
        .clickRegisterButton();
    ```
*   **Custom Verification/Validator Layer:** Assertions are completely decoupled from Page Object actions. Each page has a dedicated Validator class (e.g., `LoginPageValidator`, `RegisterPageValidator`) accessed via a `.verifyThat()` method. This significantly improves test clarity and separation of concerns.
*   **Page Object Model (POM):** Ensures a clear separation between test logic and page UI elements, making the framework resilient to UI changes.
*   **Data-Driven Testing (JSON):** Utilizes Jackson Databind to parse complex JSON data files into Java Data Transfer Objects (DTOs). TestNG DataProviders inject this data into test methods, enabling execution of the same test with diverse data sets (even in parallel).
*   **Parallel Execution:** Designed for speed. Supports parallel execution of test classes and DataProviders through TestNG, utilizing a thread-safe `ThreadLocal<WebDriver>` setup to prevent race conditions during concurrent runs.
*   **Cross-Browser Support:** Easily configurable to run tests on modern browsers like Chrome, Firefox, or Edge simply by updating the `environment.properties` file.
*   **Comprehensive Reporting:** Integrated with **ExtentReports** (via TestNG Listeners) to generate visually appealing, detailed HTML reports.
*   **Failure Handling:** Automatically captures screenshots on test failures and embeds them directly into the Extent HTML reports for easier debugging.

## 🛠️ Tech Stack

*   **Programming Language:** Java
*   **Browser Automation:** Selenium WebDriver (v4.41.0)
*   **Testing Framework:** TestNG (v7.11.0)
*   **Build Tool & Dependency Management:** Maven
*   **Reporting:** ExtentReports (v5.0.9)
*   **JSON Parsing:** Jackson-databind (v3.1.2)

## 📂 Project Structure

```
Automation-exercise/
├── pom.xml                                      # Maven dependencies and build configuration
├── reports/                                     # Generated Extent HTML reports and failure screenshots
├── src/
│   ├── main/java/
│   │   ├── dtos/                                # Data Transfer Objects for JSON mapping
│   │   ├── pages/                               # Page Object classes containing locators and fluent actions
│   │   ├── reporting/                           # Extent reports manager and utilities
│   │   ├── resources/                           # Configuration files (e.g., environment.properties)
│   │   ├── validators/                          # Custom assertion/validation logic separated from pages
│   │   └── waits/                               # Explicit wait strategies and abstract components
│   └── test/java/
│       ├── base/                                # BaseTest containing driver setup/teardown and common utilities
│       ├── listeners/                           # TestNG listeners for generating reports and capturing screenshots
│       ├── resources/test-data/                 # JSON files used for data-driven testing
│       ├── retry/                               # Retry analyzer for flaky tests
│       ├── tests/                               # TestNG test scripts grouped by feature
│       └── testsuites/                          # TestNG XML runner files (e.g., regression.xml)
```

## ⚙️ Configuration & Execution

### Prerequisites
*   **JDK:** Ensure Java Development Kit is installed and configured in your system path.
*   **Maven:** Ensure Apache Maven is installed and configured.

### Setup
1. Clone or download the project to your local machine.
2. Open the project in your preferred IDE (e.g., IntelliJ IDEA, Eclipse, VS Code).
3. Update the browser configuration (if desired) in:
   `src/main/java/resources/environment.properties`
   ```properties
   browser=chrome  # Options: chrome, firefox, edge
   ```

### Running the Tests
You can run the tests using Maven from the command line. Since the project uses the Surefire plugin, executing the following command will trigger the test suite defined in the `pom.xml`:

```bash
mvn clean test
```

Alternatively, you can run the test suite directly from your IDE:
1. Navigate to `src/test/java/testsuites/regression.xml`.
2. Right-click the file and select **Run '.../regression.xml'**.

## 📊 Viewing Reports
After the test execution is complete, a detailed Extent HTML report will be generated.
1. Navigate to the `reports/` directory in the project root.
2. Open the generated `.html` report file in any web browser to view the test execution summary, individual test steps, and attached screenshots for any failed tests.
