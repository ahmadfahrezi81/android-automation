# Android Automation Test Project

This project contains automated tests for the "My Demo App" Android application using Appium, Java, and Cucumber.

## Prerequisites

1.  **Java Development Kit (JDK)**: Version 11 or higher.
2.  **Maven**: For dependency management and building the project.
3.  **Appium Server**: Version 2.x or higher.
    *   Install via npm: `npm install -g appium`
    *   Install UiAutomator2 driver: `appium driver install uiautomator2`
4.  **Android Studio & SDK**: For Android Emulator and `adb`.
5.  **Demo App**: Download the `mda-1.0.13-15.apk` and place it in a known location (configured in `DriverManager.java`).

## Project Structure

*   `src/main/java/com/stockbit/qa/android/pages`: Page Object classes representing app screens.
*   `src/main/java/com/stockbit/qa/android/utils`: Utility classes (e.g., `DriverManager`).
*   `src/test/java/com/stockbit/qa/android/runners`: Cucumber Test Runner class.
*   `src/test/java/com/stockbit/qa/android/steps`: Cucumber Step Definitions and Hooks.
*   `src/test/resources/features`: Cucumber Feature files (`.feature`).

## Setup

1.  Clone the repository.
2.  Open the project in your IDE (IntelliJ IDEA recommended).
3.  Update the `DriverManager.java` file with the correct path to your APK if it differs from the default.
    *   File: `src/main/java/com/stockbit/qa/android/utils/DriverManager.java`
    *   Property: `options.setApp("/path/to/your/app.apk");`

## Running Tests

### From Command Line

To run all tests:

```bash
mvn clean test
```

### Run specific tags

```bash
# Run only smoke tests
mvn test -Dcucumber.filter.tags="@smoke"

# Run only navigation tests
mvn test -Dcucumber.filter.tags="@navigation"

# Run only menu navigation tests
mvn test -Dcucumber.filter.tags="@menu-navigation"
```

### From IDE

Run the `TestRunner` class located in `src/test/java/com/stockbit/qa/android/runners/TestRunner.java`.

## Current Test Coverage

### Navigation Menu Tests
- **Basic Menu Test**: Opens navigation menu and verifies it's displayed
- **Menu Items Verification**: Verifies all menu items are present
- **Menu Navigation**: Tests navigation to different app sections (Catalog, WebView, QR Code Scanner, Geo Location, Drawing, About)

## Reports

After execution, Cucumber reports are generated in the `target` directory:
*   `target/cucumber-reports.html`: HTML Report
*   `target/cucumber.json`: JSON Report

## Design Pattern

This project uses the **Page Object Model (POM)** design pattern.
*   **Page Objects**: Encapsulate the elements and actions of a specific screen.
*   **Step Definitions**: Connect the Gherkin steps in feature files to the code in Page Objects.
*   **Features**: Readable test scenarios written in Gherkin syntax.

## Philosophy

This project focuses on **simple, exploratory testing** without making assumptions about the current app state. Tests start from app launch and explore navigation one step at a time.
