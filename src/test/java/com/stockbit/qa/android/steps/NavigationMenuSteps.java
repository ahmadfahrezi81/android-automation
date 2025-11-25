// NavigationMenuSteps.java
package com.stockbit.qa.android.steps;

import com.stockbit.qa.android.pages.NavigationMenuPage;
import com.stockbit.qa.android.utils.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Step definitions for Navigation Menu
 * Simple navigation exploration without page assumptions
 */
public class NavigationMenuSteps {

    private NavigationMenuPage navigationMenuPage;
    private AndroidDriver driver;

    public NavigationMenuSteps() {
        this.driver = DriverManager.getDriver();
        this.navigationMenuPage = new NavigationMenuPage(driver);
    }

    /**
     * Simple app launch verification - just checks if fragment_container exists
     * No assumptions about which page we're on
     */
    @Given("the app is launched")
    public void theAppIsLaunched() {
        System.out.println("Verifying app is launched...");
        
        // Wait for the main fragment container to be present
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.id("com.saucelabs.mydemoapp.android:id/fragment_container")
        ));
        
        System.out.println("✓ App is launched and ready");
    }

    @When("I open the navigation menu")
    public void iOpenTheNavigationMenu() {
        System.out.println("Opening navigation menu...");
        navigationMenuPage.openMenu();
        System.out.println("Navigation menu opened successfully");
    }

    @Then("the navigation menu should be displayed")
    public void theNavigationMenuShouldBeDisplayed() {
        Assert.assertTrue("Navigation menu is not displayed", navigationMenuPage.isMenuDisplayed());
        System.out.println("Navigation menu is displayed");
    }

    @And("I wait for {int} seconds")
    public void iWaitForSeconds(int seconds) throws InterruptedException {
        System.out.println("Waiting for " + seconds + " seconds...");
        Thread.sleep(seconds * 1000L);
        System.out.println("Wait completed!");
    }

    @Then("I should see the menu item {string}")
    public void iShouldSeeTheMenuItem(String menuItemText) {
        Assert.assertTrue("Menu item '" + menuItemText + "' is not displayed",
                navigationMenuPage.isMenuItemDisplayed(menuItemText));
        System.out.println("Menu item '" + menuItemText + "' is displayed");
    }

    @When("I click on the menu item {string}")
    public void iClickOnTheMenuItem(String menuItemText) {
        System.out.println("Clicking on menu item: " + menuItemText);
        navigationMenuPage.clickMenuItem(menuItemText);
        System.out.println("Clicked menu item: " + menuItemText);
    }
}
