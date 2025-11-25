// OrderCompletePage.java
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
 * Page Object for Order Complete page
 */
public class OrderCompletePage extends BasePage {

    // Checkout Complete heading
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/completeTV")
    private WebElement checkoutCompleteHeading;

    // Order description text
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/orderTV")
    private WebElement orderDescriptionText;

    // Continue Shopping button
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/shoopingBt")
    private WebElement continueShoppingButton;

    public OrderCompletePage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Verify checkout complete heading is displayed
     */
    public boolean isCheckoutCompleteDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(checkoutCompleteHeading));
            return isDisplayed(checkoutCompleteHeading);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Get checkout complete heading text
     */
    public String getCheckoutCompleteText() {
        try {
            return getText(checkoutCompleteHeading);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get checkout complete text", e);
        }
    }

    /**
     * Get order description text
     */
    public String getOrderDescriptionText() {
        try {
            return getText(orderDescriptionText);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get order description text", e);
        }
    }

    /**
     * Click Continue Shopping button
     */
    public void clickContinueShopping() {
        try {
            click(continueShoppingButton);

            // Wait for products page to load
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Continue Shopping button", e);
        }
    }

    /**
     * Verify order completion with expected texts
     */
    public boolean verifyOrderCompletion(String expectedHeading, String expectedDescription) {
        try {
            String actualHeading = getCheckoutCompleteText();
            String actualDescription = getOrderDescriptionText();

            return actualHeading.equals(expectedHeading) &&
                    actualDescription.equals(expectedDescription);
        } catch (Exception e) {
            System.err.println("Failed to verify order completion: " + e.getMessage());
            return false;
        }
    }

    // TODO: Add verifications for future
    // - Verify order number
    // - Verify order details
}