// CheckoutPage.java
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
 * Page Object for Checkout page (Shipping Address)
 */
public class CheckoutPage extends BasePage {

    // Checkout page title
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/checkoutTitleTV")
    private WebElement checkoutTitle;

    // Full Name field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/fullNameET']")
    private WebElement fullNameField;

    // Address Line 1 field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/address1ET']")
    private WebElement address1Field;

    // City field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/cityET']")
    private WebElement cityField;

    // Zip Code field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/zipET']")
    private WebElement zipField;

    // Country field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/countryET']")
    private WebElement countryField;

    // To Payment button
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/paymentBtn")
    private WebElement toPaymentButton;

    public CheckoutPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Verify checkout page is displayed
     */
    public boolean isCheckoutPageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(checkoutTitle));
            return isDisplayed(checkoutTitle);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Enter full name
     */
    public void enterFullName(String fullName) {
        try {
            sendKeys(fullNameField, fullName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter full name", e);
        }
    }

    /**
     * Enter address line 1
     */
    public void enterAddress1(String address) {
        try {
            sendKeys(address1Field, address);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter address", e);
        }
    }

    /**
     * Enter city
     */
    public void enterCity(String city) {
        try {
            sendKeys(cityField, city);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter city", e);
        }
    }

    /**
     * Enter zip code
     */
    public void enterZipCode(String zipCode) {
        try {
            sendKeys(zipField, zipCode);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter zip code", e);
        }
    }

    /**
     * Enter country
     */
    public void enterCountry(String country) {
        try {
            sendKeys(countryField, country);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter country", e);
        }
    }

    /**
     * Click To Payment button
     */
    public void clickToPayment() {
        try {
            click(toPaymentButton);

            // Wait for payment page to load
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click To Payment button", e);
        }
    }

    /**
     * Fill complete shipping address
     */
    public void fillShippingAddress(String fullName, String address, String city,
            String zipCode, String country) {
        enterFullName(fullName);
        enterAddress1(address);
        enterCity(city);
        enterZipCode(zipCode);
        enterCountry(country);
    }

    // TODO: Add verifications for future
    // - Verify all fields are displayed
    // - Verify field validations
    // - Verify required fields
}