# Swag Labs Automation Framework

## Project Overview

The Swag Labs Automation Framework is a Java-based test automation project designed to validate the main functionalities of the Swag Labs e-commerce application.

The framework is built using Selenium WebDriver, TestNG, Maven, and Allure Reports, with Jenkins integration for continuous integration and automated test execution.

It follows the Page Object Model (POM) design pattern to ensure maintainability, code reusability, and separation of concerns.

The framework covers four main application modules:

- Login
- Products
- Shopping Cart
- Checkout

It supports data-driven testing, parallel execution, headless browser execution, automated failure screenshots, and detailed Allure reporting.

## Technologies and Tools

| Technology | Version / Purpose |
|---|---|
| Java | JDK 21 |
| Selenium WebDriver | 4.54.0 |
| TestNG | 7.12.0 |
| Apache Maven | Build Management |
| Allure TestNG | 2.29.1 |
| Maven Surefire | 3.5.6 |
| AspectJ | 1.9.22 |
| Jenkins | Continuous Integration |
| Git | Version Control |
| GitHub | Remote Repository |
| SourceTree | Git Management |
| IntelliJ IDEA | Development Environment |
| Google Chrome | Browser Automation |
| Microsoft Edge | Supported Browser |

## Application Under Test

**Swag Labs**

https://www.saucedemo.com/

The framework automates real user interactions and validates application behavior using actual values retrieved from the web application.

## Framework Features

- Page Object Model (POM).
- Object-Oriented Programming (OOP).
- Data-Driven Testing using TestNG DataProviders.
- Functional Testing.
- Smoke Testing.
- Regression Testing.
- Parallel Test Execution.
- Headless Browser Execution.
- Explicit Waits using WebDriverWait.
- Centralized Configuration.
- Centralized Test Data.
- Reusable Page Classes.
- Product Name and Price Validation.
- Product Sorting Validation.
- Product Image Validation.
- Shopping Cart Validation.
- Checkout Form Validation.
- Dynamic Tax and Total Calculations.
- Hard Assertions and Soft Assertions.
- ThreadLocal WebDriver Management.
- Screenshot Capture on Test Failure.
- Allure Test Reporting.
- TestNG Groups and XML Suites.
- Git Branching and Pull Request Workflow.
- Merge Conflict Resolution using SourceTree.
- Jenkins Pipeline Integration.

## Project Structure

```text
swag-labs-framework/
│
├── pom.xml
├── Jenkinsfile
├── README.md
├── .gitignore
│
├── testng.xml
├── testng-smoke.xml
├── testng-parallel.xml
│
├── docs/
│   ├── jenkins-builds.png
│   └── allure-report.png
│
└── src/
    │
    ├── main/
    │   └── java/
    │       └── com/swaglabs/
    │           │
    │           ├── config/
    │           │   └── Config.java
    │           │
    │           ├── model/
    │           │   └── Product.java
    │           │
    │           ├── utils/
    │           │   └── PriceReader.java
    │           │
    │           └── pages/
    │               ├── BasePage.java
    │               ├── LoginPage.java
    │               ├── ProductsPage.java
    │               ├── CartPage.java
    │               ├── CheckoutInfoPage.java
    │               ├── CheckoutOverviewPage.java
    │               └── CheckoutCompletePage.java
    │
    └── test/
        └── java/
            └── com/swaglabs/
                │
                ├── base/
                │   └── BaseTest.java
                │
                ├── data/
                │   └── TestData.java
                │
                ├── listeners/
                │   └── FailureListener.java
                │
                └── tests/
                    ├── LoginTest.java
                    ├── ProductsTest.java
                    ├── CartTest.java
                    └── CheckoutTest.java
```

## Framework Architecture

### 1. Page Object Model (POM)

The framework uses the Page Object Model design pattern to separate application interactions from test logic.

Page classes contain:

- Private By locators.
- Public reusable methods.
- Explicit waits before browser interactions.
- Allure @Step annotations for readable test execution.

Test classes interact with the application through page methods rather than directly locating WebDriver elements.

The framework does not use Thread.sleep(), PageFactory, or @FindBy annotations.

### 2. BasePage

BasePage provides reusable browser interaction methods:

- click(By locator)
- type(By locator, String value)
- text(By locator)
- isVisible(By locator)

These methods use explicit waits through WebDriverWait.

The type method clears the input field before entering a new value.

### 3. Centralized Configuration

The Config class manages shared application settings.

| Configuration | Value |
|---|---|
| BASE_URL | https://www.saucedemo.com/ |
| PASSWORD | secret_sauce |
| TIMEOUT_SECONDS | 10 |
| TAX_RATE | 0.08 |
| Default Browser | chrome |
| Default Headless Mode | false |

Browser selection and headless execution are configurable through Java system properties.

### 4. Product Model

The Product class represents product information.

It contains:

- Private name field.
- Private price field.
- Constructor.
- Getter methods.
- Constructor validation.
- Custom toString() implementation.

The constructor throws IllegalArgumentException if the product name is empty or the price is below zero.

The product fields are accessed through getters without setters.

Example:

```text
Sauce Labs Onesie ($7.99)
```

### 5. PriceReader Utility

PriceReader provides reusable methods for handling monetary values.

**read(String text)**

Extracts numeric values from displayed price strings.

Examples:

- $29.99
- Item total: $39.98
- Tax: $3.20
- Total: $43.18

**round2(double value)**

Rounds monetary values to two decimal places using Math.round().

### 6. ThreadLocal WebDriver

The BaseTest class manages browser instances using ThreadLocal<WebDriver>.

Each parallel test thread receives an independent browser instance, preventing tests from interfering with each other's browser sessions.

The framework supports Chrome and Edge browsers and configures the browser window to 1920x1080.

The browser is initialized before each test using @BeforeMethod.

After execution, @AfterMethod(alwaysRun = true) closes the browser and removes the WebDriver instance from ThreadLocal, including when a test fails.

### 7. Centralized Test Data

The TestData class stores shared test data, expected values, product information, and TestNG DataProviders.

Centralizing expected values avoids duplication and improves maintainability.

## Test Coverage

### 1. Login Testing

The LoginTest class validates the authentication functionality.

Test scenarios:

- Valid login using standard_user.
- Empty username validation.
- Empty password validation.
- Incorrect password validation.
- Locked-out user validation.

The loginErrors test uses a DataProvider containing four negative login scenarios.

| Username | Password | Expected Message |
|---|---|---|
| Empty | Empty | Epic sadface: Username is required |
| standard_user | Empty | Epic sadface: Password is required |
| standard_user | wrong_pass | Epic sadface: Username and password do not match any user in this service |
| locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out. |

The validLogin test verifies that the application redirects to inventory.html.

### 2. Product Testing

The ProductsTest class validates the product catalog, sorting functionality, and product images.

#### Catalog Validation

The catalogMatches test verifies all six products against centralized test data.

| Product | Expected Price |
|---|---:|
| Sauce Labs Backpack | $29.99 |
| Sauce Labs Bike Light | $9.99 |
| Sauce Labs Bolt T-Shirt | $15.99 |
| Sauce Labs Fleece Jacket | $49.99 |
| Sauce Labs Onesie | $7.99 |
| Test.allTheThings() T-Shirt (Red) | $15.99 |

The test uses SoftAssert to validate product names, prices, and the total number of products.

#### Product Sorting

The sorting test validates four sorting options using a DataProvider:

- Name (A to Z).
- Name (Z to A).
- Price (low to high).
- Price (high to low).

After applying the selected sorting option, the framework retrieves the displayed products, creates a copy of the list, sorts the copy using Java Comparator, and compares both lists.

The expected order is calculated programmatically rather than manually hard-coded.

#### Product Image Validation

The productImages test uses two user accounts:

- standard_user
- problem_user

The test retrieves all six rendered image sources and uses SoftAssert to verify that each image source is unique.

Actual results:

| User | Total Images | Unique Images | Duplicate Images | Result |
|---|---:|---:|---:|---|
| standard_user | 6 | 6 | 0 | PASS |
| problem_user | 6 | 1 | 5 | FAIL |

The failure for problem_user is expected because the application displays the same incorrect image for all six products.

The test detects this defect through actual application behavior rather than hard-coding a failed result.

### 3. Shopping Cart Testing

The CartTest class validates the shopping cart functionality.

Test scenarios:

1. Add Sauce Labs Backpack.
2. Add Sauce Labs Bike Light.
3. Add Sauce Labs Onesie.
4. Verify that the cart badge displays 3.
5. Open the shopping cart.
6. Verify that the cart contains three products.
7. Remove Sauce Labs Bike Light.
8. Verify that the cart contains only two products.
9. Verify that Bike Light is no longer present.
10. Verify that Backpack and Onesie remain.
11. Return to the products page.
12. Verify that the cart badge displays 2.

SoftAssert is used to validate multiple cart conditions within the same test.

Expected cart counts are stored in TestData.

### 4. Checkout Testing

The CheckoutTest class validates the checkout form and complete order workflow.

#### Checkout Form Validation

The checkoutFormErrors test uses a DataProvider containing three scenarios.

| First Name | Last Name | Postal Code | Expected Error |
|---|---|---|---|
| Empty | Empty | Empty | Error: First Name is required |
| Sara | Empty | Empty | Error: Last Name is required |
| Sara | Ali | Empty | Error: Postal Code is required |

#### Full Order Validation

The fullOrder test performs a complete purchase using:

- Sauce Labs Backpack.
- Sauce Labs Bike Light.

The framework calculates the expected checkout values dynamically using the actual displayed product prices and Config.TAX_RATE.

The following calculations are validated:

**Item Total**

Sum of the displayed product prices.

**Tax**

```java
round2(itemTotal * TAX_RATE)
```

**Total**

```java
round2(itemTotal + tax)
```

Reference values for this scenario:

| Calculation | Expected Value |
|---|---:|
| Item Total | $39.98 |
| Tax | $3.20 |
| Total | $43.18 |

These values are provided as reference results only. The test calculates them dynamically rather than hard-coding them.

SoftAssert validates the item total, tax, and final total.

Finally, the test clicks Finish and uses a hard assertion to verify the confirmation header:

```text
Thank you for your order!
```

## TestNG Configuration

The framework uses three TestNG XML suites.

### 1. Full Test Suite

**File:** testng.xml

- Executes all four test classes.
- Registers the FailureListener.
- Runs all smoke and regression tests.
- Executes 17 test cases.

### 2. Smoke Test Suite

**File:** testng-smoke.xml

Runs the following three tests using the smoke group:

- validLogin
- catalogMatches
- fullOrder

### 3. Parallel Test Suite

**File:** testng-parallel.xml

Configuration:

- parallel="methods"
- thread-count="3"
- data-provider-thread-count="3"
- DataProvider parallel execution enabled.

The parallel suite executes the same 17 test cases using independent WebDriver instances.

### Test Case Distribution

| Test Class | Test Cases |
|---|---:|
| LoginTest | 5 |
| ProductsTest | 7 |
| CartTest | 1 |
| CheckoutTest | 4 |
| Total | 17 |

### Expected and Verified Test Results

| Test Suite | Total | Passed | Failed | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| Full Suite | 17 | 16 | 1 | 0 | 0 |
| Smoke Suite | 3 | 3 | 0 | 0 | 0 |
| Parallel Suite | 17 | 16 | 1 | 0 | 0 |

The single expected failure in the full and parallel suites is the productImages test for problem_user.

This failure represents an existing application defect, not a framework implementation failure.

## Test Execution

### Prerequisites

- Java JDK 21.
- Apache Maven.
- Google Chrome or Microsoft Edge.
- Git.
- Jenkins for continuous integration execution.

### Clone the Repository

```bash
git clone https://github.com/shahadalmutairi8/swag-labs-framework.git
```

Navigate to the project directory:

```bash
cd swag-labs-framework
```

### 1. Run the Default Test Suite

```bash
mvn clean test
```

### 2. Run the Full Test Suite

```bash
mvn clean test "-DsuiteXmlFile=testng.xml"
```

Expected result:

```text
Tests run: 17
Passed: 16
Failures: 1
Errors: 0
Skipped: 0
BUILD SUCCESS
```

### 3. Run the Smoke Test Suite

```bash
mvn clean test "-DsuiteXmlFile=testng-smoke.xml"
```

Expected result:

```text
Tests run: 3
Passed: 3
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```

### 4. Run the Parallel Test Suite

```bash
mvn clean test "-DsuiteXmlFile=testng-parallel.xml"
```

Expected result:

```text
Tests run: 17
Passed: 16
Failures: 1
Errors: 0
Skipped: 0
BUILD SUCCESS
```

### 5. Run Tests in Headless Mode

```bash
mvn clean test "-DsuiteXmlFile=testng.xml" "-Dbrowser=chrome" "-Dheadless=true"
```

### 6. Run Tests with Browser Window

```bash
mvn clean test "-DsuiteXmlFile=testng.xml" "-Dbrowser=chrome" "-Dheadless=false"
```

### 7. Select Browser

Chrome:

```bash
mvn clean test "-Dbrowser=chrome"
```

Edge:

```bash
mvn clean test "-Dbrowser=edge"
```

### 8. Run Parallel Tests in Headless Mode

```bash
mvn clean test "-DsuiteXmlFile=testng-parallel.xml" "-Dbrowser=chrome" "-Dheadless=true"
```

### Maven Build Behavior

The Maven Surefire plugin is configured with:

```xml
<testFailureIgnore>true</testFailureIgnore>
```

This allows Maven to complete the build and preserve test results when the expected application defect is detected.

The failed test remains visible in TestNG, Surefire, Allure, and Jenkins reports.

## Parallel Execution Performance

The full and parallel suites were executed from a fresh clone of the GitHub repository on December 23, 2026.

Both suites were executed using the same local environment, with Chrome and the default non-headless configuration.

### Actual Execution Results

| Metric | Full Suite | Parallel Suite |
|---|---:|---:|
| Total Tests | 17 | 17 |
| Passed | 16 | 16 |
| Failed | 1 | 1 |
| Errors | 0 | 0 |
| Skipped | 0 | 0 |
| Test Execution Time | 59.90 seconds | 55.42 seconds |
| Total Maven Time | 1 minute 6 seconds | 1 minute 1 second |
| Maven Build | SUCCESS | SUCCESS |

### Performance Comparison

```text
Full Suite:     59.90 seconds
Parallel Suite: 55.42 seconds
Time Saved:      4.48 seconds
```

Percentage reduction in test execution time:

```text
((59.90 - 55.42) / 59.90) * 100 = 7.48%
```

In this comparison, the parallel suite completed approximately 7.48% faster than the full suite while maintaining identical test results.

The single failure in both suites was productImages for problem_user.

Execution times may vary depending on system resources, browser performance, and network conditions.

## Allure Reporting

Allure is integrated with TestNG to provide detailed and interactive test execution reports.

The report includes:

- Test execution summary.
- Passed and failed test cases.
- Test execution duration.
- Test steps.
- Failure details.
- Assertion messages.
- Screenshots captured on failure.
- Test features and severity levels.

### Allure Annotations

The framework uses:

- @Step
- @Feature
- @Severity
- @Description

Public page operations are documented using readable Allure steps.

AspectJ is configured through Maven Surefire to support Allure step reporting.

### FailureListener

The FailureListener implements TestNG's ITestListener interface.

When a test fails:

1. The listener identifies the failed test.
2. Retrieves the corresponding WebDriver instance.
3. Captures a screenshot.
4. Attaches the screenshot to the Allure report using Allure.addAttachment().

The listener is registered in all three TestNG XML suites.

### Generate and Open the Report

After executing a test suite, run:

```bash
mvn allure:serve
```

Allure provides detailed visibility into the execution steps and the reason behind each failure.

The failure screenshot for problem_user shows the repeated incorrect product images, confirming the detected application defect.

## Continuous Integration - Jenkins

Jenkins is integrated with the Swag Labs Automation Framework through a declarative pipeline.

The pipeline retrieves the project directly from GitHub, builds the framework using Maven, executes the selected TestNG suite, and publishes the Allure report.

### Jenkins Pipeline Parameters

The Jenkinsfile defines three parameters.

| Parameter | Available Values |
|---|---|
| SUITE | testng.xml, testng-smoke.xml, testng-parallel.xml |
| BROWSER | chrome, edge |
| HEADLESS | true, false |

The default value of HEADLESS is true.

### Pipeline Stages

The Jenkins pipeline contains four stages.

**1. Checkout**

Retrieves the latest committed source code from the GitHub repository.

**2. Build**

Builds and compiles the project using Maven.

```bash
mvn clean test-compile
```

**3. Test**

Executes the selected TestNG suite using the configured browser and headless parameters.

The Maven command receives the following system properties:

- suiteXmlFile
- browser
- headless

**4. Report**

Prepares the reporting stage.

Test results and Allure reports are published in the post-always section of the pipeline.

### Post-Build Reporting

The Jenkins pipeline uses the post-always section to:

- Publish JUnit test results.
- Archive Allure result artifacts.
- Generate and publish the Allure report.

This ensures that report publishing is attempted even when automated tests fail.

### Jenkins Job Configuration

The Jenkins job uses Pipeline script from SCM.

| Configuration | Value |
|---|---|
| Job Name | Swag-Labs-Automation |
| Definition | Pipeline script from SCM |
| SCM | Git |
| Repository URL | https://github.com/shahadalmutairi8/swag-labs-framework.git |
| Branch | main |
| Script Path | Jenkinsfile |

Jenkins retrieves the Jenkinsfile directly from GitHub rather than using a local pipeline script.

### Jenkins Execution Results

All three TestNG suites were executed through the Jenkins pipeline using Chrome in headless mode.

Execution date: December 23, 2026.

| Build | Test Suite | Total | Passed | Failed | Jenkins Status |
|---|---|---:|---:|---:|---|
| #2 | Full Suite | 17 | 16 | 1 | UNSTABLE |
| #3 | Smoke Suite | 3 | 3 | 0 | SUCCESS |
| #4 | Parallel Suite | 17 | 16 | 1 | UNSTABLE |

The full and parallel suites detected the same expected application defect in productImages for problem_user.

Allure report generation completed for all three builds.

The full suite report was also regenerated from Build #2 results using the Maven Allure reporting command to verify the current execution results and failure attachment.

### Jenkins Build Status

- SUCCESS (Green): All executed tests passed.
- UNSTABLE (Yellow): The pipeline completed, but one or more tests failed.
- FAILURE (Red): A technical or pipeline execution failure occurred.

The yellow status of the full and parallel suites is expected because the problem_user image validation test detects an existing application defect.

### CI Workflow

```text
GitHub Repository
       |
       v
     Jenkins
       |
       v
     Checkout
       |
       v
      Build
       |
       v
      Test
       |
       v
   Allure Report
```

## Known Application Defect

### Bug: Incorrect Product Images for problem_user

**Title:**

All six products display the same incorrect image for problem_user.

**Description:**

The problem_user account displays the same incorrect product image for all six products instead of displaying the correct image for each product.

**Severity:** Minor.

**Steps to Reproduce:**

1. Open https://www.saucedemo.com/.
2. Enter problem_user as the username.
3. Enter secret_sauce as the password.
4. Click the Login button.
5. Inspect all six product images on the inventory page.

**Expected Result:**

Each product should display its correct and unique image.

**Actual Result:**

All six products display the same incorrect image.

Repeated image source:

```text
https://www.saucedemo.com/assets/sl-404-Cq1a9k9X.jpg
```

**Automation Result:**

- Total images: 6.
- Unique images: 1.
- Duplicate images: 5.
- Test result: FAILED.

The productImages test detects the duplicated image sources and reports all five duplicate image assertions through SoftAssert.

The standard_user account passes the same validation with six unique images.

A failure screenshot is automatically attached to the Allure report.

## Version Control and Git Workflow

Git and GitHub are used for source code management and version control.

The public GitHub repository was initialized with a README file and cloned using SourceTree.

SourceTree is used to manage repository operations, including:

- Branch creation.
- Commit management.
- Push and Pull operations.
- Branch merging.
- Merge Conflict Resolution.

Development changes are integrated into main through GitHub Pull Requests rather than direct development commits to main.

### Branching Strategy

The project follows a feature-based branching workflow with one development branch for each project level.

| Branch | Purpose |
|---|---|
| main | Main project branch |
| feature/foundation | Level 1 - Java foundation and Maven configuration |
| feature/pages | Level 2 - Selenium Page Objects and BaseTest |
| feature/tests | Level 3 - TestNG tests, test data, listener, and XML suites |
| feature/pipeline | Level 4 - Jenkins pipeline and project documentation |

### Pull Request Workflow

The project development was organized through the following merged Pull Requests:

| Pull Request | Purpose |
|---|---|
| #1 | Level 1 - Project Foundation |
| #2 | Level 2 - Page Objects and BaseTest |
| #3 | Update README project title |
| #4 | Resolve README merge conflict |
| #5 | Level 3 - Test Implementation |
| #6 | Level 4 - Jenkins Pipeline |

The foundation, page objects, test implementation, and Jenkins pipeline were integrated into main through their corresponding feature branches.

The README conflict was demonstrated and resolved through separate Pull Requests.

### Git Repository Verification

Before the final documentation update, the Git repository was verified using the following commands:

```bash
git rev-list --count HEAD
```

Verified result:

```text
20
```

```bash
git branch -a
```

Verified branches:

```text
main
origin/main
origin/feature/foundation
origin/feature/pages
origin/feature/tests
origin/feature/pipeline
```

The repository contained five branches, including main, and six merged Pull Requests at the time of verification.

These results satisfy the minimum requirements of 12 commits and four merged Pull Requests.

Examples of development commit messages:

- Initialize Maven project and configure gitignore
- Add centralized framework configuration
- Add product model and price parsing utility
- Add base page and login page objects
- Add products and cart page objects
- Add checkout page objects and thread-safe BaseTest
- Update README project title
- Resolve README merge conflict
- Add centralized test data and login tests
- Add product, cart and checkout tests
- Add failure listener and TestNG suite configurations
- Add Jenkins declarative pipeline with Allure reporting

### Merge Conflict Resolution

A deliberate merge conflict was created between the feature/tests and feature/pipeline branches by modifying the same line in README.md.

Conflict details:

- **Conflicted file:** README.md
- **Conflicted line:** Line 1.
- **Cause:** Both branches modified the project title.
- **Resolution tool:** SourceTree.
- **Resolution method:** Resolve Using Mine.

The feature/tests branch changed the project title to:

```text
# Swag Labs - Automated Testing Framework
```

The feature/pipeline branch changed the same line to:

```text
# Swag Labs - Selenium Test Automation Framework
```

The feature/tests branch was merged into main first through Pull Request #3.

The latest changes from main were then merged into feature/pipeline using SourceTree, producing a merge conflict in README.md.

The conflict was resolved using SourceTree by selecting Resolve Using Mine and retaining the feature/pipeline version.

The merge was completed using Git Terminal with the following commit message:

```text
Resolve README merge conflict
```

The resolved branch was pushed to GitHub and merged into main through Pull Request #4.

### Git Ignore Configuration

The .gitignore file excludes generated build output, IDE configuration, and generated Allure report directories.

```gitignore
target/
.idea/
*.iml
allure-results/
allure-report/
```

Generated build files and reports must not be committed to the repository.

The tracked files were checked using the following PowerShell command:

```powershell
git ls-files | Select-String -Pattern '(^|/)(target|\.idea|allure-results|allure-report|\.allure)(/|$)|\.iml$'
```

The docs directory is reserved for the two required execution screenshots.

## Assert vs. SoftAssert

### Hard Assert

- Stops test execution immediately when an assertion fails.
- Prevents remaining assertions from being executed.
- Suitable when continuing the test after a failure is unnecessary.

### SoftAssert

- Continues test execution when an assertion fails.
- Collects multiple assertion failures.
- Reports all collected failures when assertAll() is called.
- Provides more comprehensive validation and easier debugging.

### Practical Comparison

During framework development, both approaches were tested in the catalogMatches() method by intentionally changing the expected Backpack price in TestData from $29.99 to $99.99.

**Hard Assert:**

Execution stopped immediately after the failed price assertion, preventing the remaining product validations from being executed.

**SoftAssert:**

Execution continued through the remaining product validations and reported the collected failure when assertAll() was called.

The original expected price was restored to $29.99 after the comparison.

**Conclusion:**

SoftAssert is more suitable for validating multiple products because it allows the framework to continue checking the remaining products and collect multiple failures within a single test execution.

## Answers

### 1. Write the problem_user image bug as a bug report.

**Title:** Incorrect Product Images for problem_user.

**Steps:** Log in using problem_user and secret_sauce, then inspect all six product images on the inventory page.

**Expected Result:** Each product displays its correct and unique image.

**Actual Result:** All six products display the same incorrect image (sl-404-Cq1a9k9X.jpg).

### 2. What would you lose by using normal Assert instead of SoftAssert in catalogMatches?

Normal Assert stops execution immediately after the first failed assertion, preventing the remaining products from being validated.

During the practical comparison, changing the expected Backpack price from $29.99 to $99.99 caused Hard Assert to stop immediately, while SoftAssert continued checking the remaining products and reported the collected failure through assertAll().

The original expected price was restored to $29.99 after the experiment.

### 3. Why must WebDriver be stored in ThreadLocal for parallel execution?

ThreadLocal provides each parallel test thread with its own independent WebDriver instance.

Without ThreadLocal, multiple tests could share the same browser instance, causing navigation conflicts, unexpected browser closures, and unreliable execution results.

### 4. If the login button ID changes, how many files need to be modified and why?

Only one file needs to be modified: LoginPage.java.

The login button locator is centralized inside the page class, so updating it there automatically affects all tests that use the login page methods without requiring changes to individual test classes.

### 5. Why is the Jenkins build yellow instead of red? When would it be red?

The Jenkins build is yellow (UNSTABLE) because the problem_user image validation test detects an existing application defect, while testFailureIgnore allows Maven to complete and Jenkins records the failed test through JUnit reporting.

A red build indicates a technical failure, such as a compilation error, a Git checkout failure, or a failed pipeline execution stage.

Builds #2 and #4 demonstrate the expected yellow status, while Build #3 demonstrates a successful green build.

### 6. Why does Jenkins read the Jenkinsfile from GitHub instead of from your PC?

Jenkins reads the Jenkinsfile directly from GitHub to ensure that the pipeline configuration is version-controlled and shared across the development team.

This prevents inconsistencies between local pipeline configurations and the shared repository and ensures that Jenkins executes the committed pipeline version.

## Screenshots and Documentation

The docs directory contains the two required screenshots demonstrating Jenkins execution and Allure reporting.

### 1. Jenkins Build History

The screenshot shows the Jenkins job page containing the three completed test suite executions:

- Build #2: Full Suite - UNSTABLE.
- Build #3: Smoke Suite - SUCCESS.
- Build #4: Parallel Suite - UNSTABLE.

![Jenkins Build History](docs/jenkins-builds.png)

### 2. Allure Full Suite Report

The screenshot shows the Allure report generated from the full TestNG suite using the results of Jenkins Build #2.

The report demonstrates:

- Total tests: 17.
- Passed tests: 16.
- Failed tests: 1.
- Pass rate: approximately 94.12%.

The single failed test represents the expected problem_user image defect.

![Allure Full Suite Report](docs/allure-report.png)

## Fresh Clone Verification

The framework was independently verified by cloning the GitHub repository into a new local directory without modifying the source code.

Verification date: December 23, 2026.

The following commands were executed:

```bash
git clone https://github.com/shahadalmutairi8/swag-labs-framework.git swag-labs-verification
```

```bash
cd swag-labs-verification
```

```bash
mvn clean test
```

### Verified Source Code

```text
49ce4b6
Merge pull request #6 from shahadalmutairi8/feature/pipeline
```

### Compilation Results

| Component | Result |
|---|---|
| Main Java Source Files | 10 compiled |
| Test Java Source Files | 7 compiled |
| Java Release | 21 |
| Maven Surefire | 3.5.6 |
| Compilation | SUCCESS |

### Fresh Clone Test Results

| Metric | Result |
|---|---|
| Total Tests | 17 |
| Passed | 16 |
| Failed | 1 |
| Errors | 0 |
| Skipped | 0 |
| Test Execution Time | 59.90 seconds |
| Total Maven Time | 1 minute 6 seconds |
| Maven Build | SUCCESS |

The only failed test was:

```text
ProductsTest.productImages[problem_user]
```

The failure was caused by the expected duplicated product image defect.

The parallel suite was also executed from the same fresh clone and completed with 17 tests, 16 passed, one expected failure, zero errors, and zero skipped tests.

Both Maven builds completed successfully without requiring source code modifications.

The execution produced non-blocking Selenium CDP compatibility and SLF4J logging warnings, which did not prevent successful compilation or test execution.

## Public Repository Verification

The GitHub repository was opened in a Chrome Incognito window without signing in to GitHub.

The repository was accessible publicly, and the source code, branches, and commit history were visible.

Repository URL:

https://github.com/shahadalmutairi8/swag-labs-framework

## Final Project Validation

The following requirements were verified during project development and execution:

- [x] Level 1 - Java Foundation and Maven Configuration.
- [x] Level 2 - Selenium Page Objects and BaseTest.
- [x] Level 3 - TestNG Tests, Test Data, Suites, and Allure Listener.
- [x] Level 4 - Jenkins Pipeline and Git Workflow.
- [x] Required dependency versions are configured.
- [x] All four application modules are covered.
- [x] Full suite executes 17 tests.
- [x] Full suite reports 16 passed and one expected failure.
- [x] Smoke suite executes three tests, all passing.
- [x] Parallel suite executes 17 tests.
- [x] Parallel suite reports 16 passed and one expected failure.
- [x] Parallel execution completed faster in the recorded comparison.
- [x] ThreadLocal is used for independent browser execution.
- [x] Expected values are centralized.
- [x] Product sorting is validated using Java Comparator.
- [x] Checkout totals are calculated dynamically.
- [x] Allure captures failure details and screenshots.
- [x] All four required feature branches are present.
- [x] The minimum requirement of 12 commits is satisfied.
- [x] The minimum requirement of four merged Pull Requests is satisfied.
- [x] The deliberate README merge conflict was resolved using SourceTree.
- [x] Jenkins retrieves the Jenkinsfile from GitHub.
- [x] Jenkins executes all three TestNG suites.
- [x] Allure reports are generated through Jenkins.
- [x] The two required documentation screenshots are prepared.
- [x] A fresh clone builds and runs successfully without source code changes.
- [x] The repository is public and accessible without authentication.
- [x] All six required questions are answered in README.md.

## Submission

**Project Name:** Swag Labs Automation Framework

**Prepared by:** Shahad Almutairi

**GitHub Repository:**

https://github.com/shahadalmutairi8/swag-labs-framework

**Project Technologies:** Java, Selenium WebDriver, TestNG, Maven, Allure, Jenkins, Git, GitHub, and SourceTree.