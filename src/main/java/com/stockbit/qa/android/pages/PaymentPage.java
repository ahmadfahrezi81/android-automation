// PaymentPage.java
package com.stockbit.qa.android.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object for Payment page
 */
public class PaymentPage extends BasePage {

    // Full Name field (on payment page)
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/nameET']")
    private WebElement fullNameField;

    // Card Number field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/cardNumberET']")
    private WebElement cardNumberField;

    // Expiration Date field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/expirationDateET']")
    private WebElement expirationDateField;

    // Security Code field
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.saucelabs.mydemoapp.android:id/securityCodeET']")
    private WebElement securityCodeField;

    // Review Order button
    @AndroidFindBy(accessibility = "Saves payment info and launches screen to review checkout data")
    private WebElement reviewOrderButton;

    public PaymentPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Enter full name on card
     */
    public void enterFullName(String fullName) {
        try {
            sendKeys(fullNameField, fullName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter full name on payment", e);
        }
    }

    /**
     * Enter card number
     */
    public void enterCardNumber(String cardNumber) {
        try {
            sendKeys(cardNumberField, cardNumber);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter card number", e);
        }
    }

    /**
     * Enter expiration date
     */
    public void enterExpirationDate(String expirationDate) {
        try {
            sendKeys(expirationDateField, expirationDate);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter expiration date", e);
        }
    }

    /**
     * Enter security code
     */
    public void enterSecurityCode(String securityCode) {
        try {
            sendKeys(securityCodeField, securityCode);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter security code", e);
        }
    }

    /**
     * Click Review Order button
     */
    public void clickReviewOrder() {
        try {
            click(reviewOrderButton);

            // Wait for review page to load
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Review Order button", e);
        }
    }

    /**
     * Fill complete payment information
     */
    public void fillPaymentInfo(String fullName, String cardNumber,
            String expirationDate, String securityCode) {
        enterFullName(fullName);
        enterCardNumber(cardNumber);
        enterExpirationDate(expirationDate);
        enterSecurityCode(securityCode);
    }

    // TODO: Add verifications for future
    // - Verify payment page is displayed
    // - Verify card number format validation
    // - Verify expiration date format validation
    // - Verify security code validation
}