# Android Automation Testing

Automated testing framework for Android applications using Appium, Java, Cucumber, and the Page Object Model pattern.

## 📋 Table of Contents

- [About](#about)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Configuration](#configuration)
- [Running Tests](#running-tests)
- [Project Structure](#project-structure)
- [Test Coverage](#test-coverage)
- [Reports](#reports)
- [Contributing](#contributing)

## 🎯 About

This project provides a robust automated testing framework for the "My Demo App" Android application. It uses:

- **Appium** for mobile automation
- **Java 11** as the programming language
- **Cucumber** for BDD-style test scenarios
- **Maven** for dependency management
- **Page Object Model** design pattern for maintainability

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java Development Kit (JDK)** 11 or higher
  ```bash
  java -version
  ```

- **Maven** 3.6 or higher
  ```bash
  mvn -version
  ```

- **Node.js** and **npm** (for Appium installation)
  ```bash
  node -v
  npm -v
  ```

- **Android Studio** with Android SDK
- **Android Emulator** or a physical Android device

## 🚀 Installation

### 1. Clone the Repository

```bash
git clone https://github.com/ahmadfahrezi81/android-automation.git
cd android-automation
```

### 2. Install Appium

```bash
# Install Appium globally
npm install -g appium

# Install UiAutomator2 driver
appium driver install uiautomator2
```

### 3. Install Project Dependencies

```bash
mvn clean install
```

### 4. Download the Test Application

Download the My Demo App APK (`mda-1.0.13-15.apk`) and place it in your preferred location.

## ⚙️ Configuration

### 1. Set Android SDK Path

Ensure your `ANDROID_HOME` environment variable is set:

```bash
# macOS/Linux
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/tools

# Windows
setx ANDROID_HOME "C:\Users\YourUsername\AppData\Local\Android\Sdk"
```

### 2. Update APK Path

Edit the APK path in `DriverManager.java`:

**File:** `src/main/java/com/stockbit/qa/android/utils/DriverManager.java`

```java
options.setApp("/path/to/your/mda-1.0.13-15.apk");
```

### 3. Start Appium Server

Before running tests, start the Appium server:

```bash
appium
```

The server will start on `http://127.0.0.1:4723` by default.

### 4. Start Android Emulator

Launch your Android emulator or connect a physical device:

```bash
# List available emulators
emulator -list-avds

# Start an emulator
emulator -avd <emulator_name>

# Verify device is connected
adb devices
```

## 🧪 Running Tests

### Run All Tests

```bash
mvn clean test
```

### Run Tests by Tag

```bash
# Smoke tests
mvn test -Dcucumber.filter.tags="@smoke"

# Navigation tests
mvn test -Dcucumber.filter.tags="@navigation"

# Menu navigation tests
mvn test -Dcucumber.filter.tags="@menu-navigation"
```

### Run from IDE

Open and run `src/test/java/com/stockbit/qa/android/runners/TestRunner.java` in your IDE (IntelliJ IDEA or Eclipse).

## 📁 Project Structure

```
android-automation/
├── src/
│   ├── main/
│   │   └── java/com/stockbit/qa/android/
│   │       ├── pages/          # Page Object classes
│   │       └── utils/          # Utility classes (DriverManager, etc.)
│   └── test/
│       ├── java/com/stockbit/qa/android/
│       │   ├── runners/        # Cucumber test runners
│       │   └── steps/          # Step definitions and hooks
│       └── resources/
│           └── features/       # Cucumber feature files (.feature)
├── target/                     # Build output and reports
├── pom.xml                     # Maven configuration
└── README.md
```


## 📊 Reports

After test execution, reports are generated in the `target/` directory:

- **HTML Report:** `target/cucumber-reports.html`
- **JSON Report:** `target/cucumber.json`

Open the HTML report in your browser for a detailed view of test results.

## 🏗️ Design Pattern

This project follows the **Page Object Model (POM)** design pattern:

- **Page Objects:** Encapsulate UI elements and actions for each screen
- **Step Definitions:** Map Gherkin steps to Java code
- **Feature Files:** Describe test scenarios in plain English using Gherkin syntax

### Benefits

- Improved code maintainability
- Reduced code duplication
- Better test readability
- Easier to update when UI changes

---

**Happy Testing! 🚀**
