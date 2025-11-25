// ReviewOrderPage.java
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
 * Page Object for Review Order page
 */
public class ReviewOrderPage extends BasePage {

    // Review Order page heading
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/enterShippingAddressTV")
    private WebElement reviewOrderHeading;

    // Place Order button
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/paymentBtn")
    private WebElement placeOrderButton;

    public ReviewOrderPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Verify we're on Review Order page
     */
    public boolean isReviewOrderPageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(reviewOrderHeading));
            return isDisplayed(reviewOrderHeading);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Click Place Order button to complete the purchase
     */
    public void clickPlaceOrder() {
        try {
            click(placeOrderButton);

            // Wait for checkout complete page to load
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Place Order button", e);
        }
    }

    // TODO: Add verifications for future
    // - Verify order summary details
    // - Verify shipping address
    // - Verify payment method
    // - Verify total amount
}