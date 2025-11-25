# Cucumber Tags - Quick Reference Guide

## 📋 Tags Added to Feature Files

### NavigationMenu.feature
- **@navigation** - Feature-level tag (all scenarios in this feature)
- **@menu-test** - Scenario-level tag (basic menu open/close test)
- **@menu-items** - Scenario-level tag (verify menu items are displayed)
- **@menu-navigation** - Scenario-level tag (navigate to different menu sections)
- **@smoke** - Scenario-level tag (smoke test suite)
- **@regression** - Scenario-level tag (regression test suite)

### ProductCatalog.feature
- **@product** - Feature-level tag
- **@regression** - Feature-level tag (regression test suite)
- **@product-list** - Scenario-level tag

---

## 🚀 How to Run Specific Tests

### Method 1: Using Test Runners (Recommended for IDE)

#### Run ONLY Navigation Tests:
Right-click on `NavigationTestRunner.java` and select "Run"

#### Run ALL Tests:
Right-click on `TestRunner.java` and select "Run"

---

### Method 2: Using Maven Command Line

#### Run ONLY Navigation Tests:
```bash
mvn test -Dtest=NavigationTestRunner
```

#### Run ONLY Product Tests:
```bash
mvn test -Dcucumber.filter.tags="@product"
```

#### Run ONLY Smoke Tests:
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

#### Run ONLY Regression Tests:
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

#### Run Specific Scenario:
```bash
mvn test -Dcucumber.filter.tags="@menu-test"
```

#### Run Menu Items Verification Tests:
```bash
mvn test -Dcucumber.filter.tags="@menu-items"
```

#### Run Menu Navigation Tests:
```bash
mvn test -Dcucumber.filter.tags="@menu-navigation"
```


#### Run Multiple Tags (OR - any of these tags):
```bash
mvn test -Dcucumber.filter.tags="@smoke or @regression"
```

#### Run Multiple Tags (AND - must have both tags):
```bash
mvn test -Dcucumber.filter.tags="@navigation and @smoke"
```

#### Exclude Specific Tags:
```bash
mvn test -Dcucumber.filter.tags="not @product"
```

#### Run Everything EXCEPT Product Tests:
```bash
mvn test -Dcucumber.filter.tags="not @product"
```

---

### Method 3: Using IDE (IntelliJ IDEA / VS Code)

1. **Right-click** on any `.feature` file → Run
2. **Right-click** on a specific scenario → Run
3. **Right-click** on a test runner class → Run

---

## 📊 Test Organization

### Smoke Tests (@smoke)
Quick tests to verify basic functionality
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

### Regression Tests (@regression)
Comprehensive tests for regression testing
```bash
mvn test -Dcucumber.filter.tags="@regression"
```

### Feature-Specific Tests
- Navigation: `mvn test -Dcucumber.filter.tags="@navigation"`
- Product: `mvn test -Dcucumber.filter.tags="@product"`

---

## 💡 Pro Tips

1. **Combine tags** for flexible test execution
2. **Use feature-level tags** for grouping related scenarios
3. **Use scenario-level tags** for specific test cases
4. **Create multiple test runners** for different test suites
5. **Use meaningful tag names** that describe the test purpose

---

## 🎯 Quick Commands for Your Project

### Run ONLY the Navigation Menu Test:
```bash
mvn test -Dtest=NavigationTestRunner
```
or
```bash
mvn test -Dcucumber.filter.tags="@menu-test"
```

### Run ONLY the Product Catalog Test:
```bash
mvn test -Dcucumber.filter.tags="@product-list"
```

### Run ALL Tests:
```bash
mvn clean test
```
