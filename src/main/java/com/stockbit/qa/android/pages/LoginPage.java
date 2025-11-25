// LoginPage.java
package com.stockbit.qa.android.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for Login page
 */
public class LoginPage extends BasePage {

    // Username field
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/nameET")
    private WebElement usernameField;
    
    // Password field
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/passwordET")
    private WebElement passwordField;
    
    // Login button
    @AndroidFindBy(accessibility = "Tap to login with given credentials")
    private WebElement loginButton;

    public LoginPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Enter username
     */
    public void enterUsername(String username) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(usernameField));
            
            sendKeys(usernameField, username);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter username", e);
        }
    }

    /**
     * Enter password
     */
    public void enterPassword(String password) {
        try {
            sendKeys(passwordField, password);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter password", e);
        }
    }

    /**
     * Click login button
     */
    public void clickLogin() {
        try {
            click(loginButton);
            
            // Wait for checkout page to load
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Login button", e);
        }
    }

    /**
     * Complete login flow
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    // TODO: Add verifications for future
    // - Verify login page is displayed
    // - Verify error messages for invalid credentials
}