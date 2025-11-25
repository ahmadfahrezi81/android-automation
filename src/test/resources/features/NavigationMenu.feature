# NavigationMenu.feature
@navigation
Feature: Navigation Menu
  As a user
  I want to explore the navigation menu
  So that I can access different sections of the app

  @menu-test @smoke
  Scenario: Open navigation menu and wait
    Given the app is launched
    When I open the navigation menu
    Then the navigation menu should be displayed
    And I wait for 5 seconds

  @menu-items @smoke
  Scenario: Verify all menu items are displayed
    Given the app is launched
    When I open the navigation menu
    Then the navigation menu should be displayed
    And I should see the menu item "Catalog"
    And I should see the menu item "WebView"
    And I should see the menu item "QR Code Scanner"
    And I should see the menu item "Geo Location"
    And I should see the menu item "Drawing"
    And I should see the menu item "About"

  @menu-navigation @regression
  Scenario Outline: Navigate to different menu sections
    Given the app is launched
    When I open the navigation menu
    And I click on the menu item "<MenuItem>"
    Then I wait for 2 seconds

    Examples:
      | MenuItem        |
      | Catalog         |
      | WebView         |
      | QR Code Scanner |
      | Geo Location    |
      | Drawing         |
      | About           |
