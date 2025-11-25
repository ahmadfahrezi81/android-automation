# Navigation Menu Test Suite

## 📱 Overview
This test suite validates the navigation menu functionality of the Android app. Tests start from app launch and explore the navigation menu without making assumptions about the current page.

## 🎯 Test Scenarios

### 1. Basic Menu Test (@menu-test @smoke)
- Verifies the app is launched
- Opens the navigation menu
- Verifies the menu is displayed
- Waits for 5 seconds (useful for manual inspection)

### 2. Menu Items Verification (@menu-items @smoke)
- Verifies the app is launched
- Opens the navigation menu
- Verifies all menu items are displayed:
  - Catalog
  - WebView
  - QR Code Scanner
  - Geo Location
  - Drawing
  - About

### 3. Menu Navigation Tests (@menu-navigation @regression)
- Navigate to different sections using Scenario Outline:
  - Catalog
  - WebView
  - QR Code Scanner
  - Geo Location
  - Drawing
  - About

## 🔧 Available Menu Items

The app supports the following menu items:
- **Catalog** - Product catalog page
- **WebView** - WebView demonstration
- **QR Code Scanner** - QR code scanning functionality
- **Geo Location** - Geolocation features
- **Drawing** - Drawing functionality
- **About** - About page
- **Reset App State** - Reset application state
- **FingerPrint** - Fingerprint authentication
- **Report a Bug** - Bug reporting
- **Report a Bug (debug)** - Debug bug reporting
- **Crash app (debug)** - Debug crash testing
- **Log In** - Login page

## 🚀 Running the Tests

### Run ALL Tests
```bash
mvn clean test
```

### Run Specific Test Scenarios

#### Only the basic menu test (5-second wait)
```bash
mvn test -Dcucumber.filter.tags="@menu-test"
```

#### Only menu items verification
```bash
mvn test -Dcucumber.filter.tags="@menu-items"
```

#### Only menu navigation tests
```bash
mvn test -Dcucumber.filter.tags="@menu-navigation"
```

#### All smoke tests
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

#### All regression tests
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

## 📝 Writing New Test Scenarios

### Basic Navigation Test
```gherkin
Scenario: My custom navigation test
  Given the app is launched
  When I open the navigation menu
  And I click on the menu item "About"
  Then I wait for 5 seconds
```

### Verify Specific Menu Items
```gherkin
Scenario: Check specific menu items
  Given the app is launched
  When I open the navigation menu
  Then I should see the menu item "Catalog"
  And I should see the menu item "About"
```

## 🔍 Element Locators Used

### Fragment Container (App Launch Detection)
```java
By.id("com.saucelabs.mydemoapp.android:id/fragment_container")
```

### Menu Button (Hamburger Icon)
```java
@AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
```

### Navigation Drawer Container
```java
@AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/container")
```

### Menu Items
All menu items share the same resource ID:
```java
private static final String MENU_ITEM_ID = "com.saucelabs.mydemoapp.android:id/itemTV";
```

Dynamic XPath for finding specific menu items:
```java
//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/itemTV' and @text='<MenuItem>']
```

## 🎨 Features

### Simple App Launch Detection
The test simply waits for the `fragment_container` to be present. No assumptions about which page is displayed.

### Auto-Scrolling
The `NavigationMenuPage` automatically handles scrolling if a menu item is not immediately visible using Android's `UiScrollable`.

### Wait for Menu
The page object automatically waits for the menu to open after clicking the menu button (5-second timeout).

### Logging
All step definitions include console logging with emojis for better visibility:
- 📱 App launch verification
- ⏳ Waiting indicators
- ✓ Success confirmations
- 🎯 Action descriptions

## 📊 Test Reports

After running tests, reports are generated in:
- **HTML Report**: `target/cucumber-reports.html`
- **JSON Report**: `target/cucumber.json`

## 💡 Tips

1. **Use @smoke tags** for quick validation tests
2. **Use @regression tags** for comprehensive test coverage
3. **Adjust wait times** in feature files as needed for your environment
4. **Add new menu items** easily by using the generic `I click on the menu item "<MenuItem>"` step

## 🐛 Troubleshooting

### App doesn't launch
- Ensure Appium server is running
- Verify the APK path in `DriverManager.java`
- Check that an Android emulator or device is available

### Menu doesn't open
- Verify the menu button locator: `com.saucelabs.mydemoapp.android:id/menuIV`
- Ensure the app has fully loaded
- Check Appium server logs for errors

### Menu item not found
- Verify the exact text of the menu item (case-sensitive)
- Check if the item requires scrolling
- Verify the resource ID: `com.saucelabs.mydemoapp.android:id/itemTV`

### Tests run too fast
- Increase wait times in the feature file: `And I wait for 10 seconds`
- Add implicit waits in `BasePage` if needed
