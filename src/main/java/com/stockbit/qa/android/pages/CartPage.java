// CartPage.java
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
 * Page Object for Cart page
 */
public class CartPage extends BasePage {

    // Proceed to Checkout button
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement proceedToCheckoutButton;

    public CartPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Click Proceed to Checkout button
     * This will navigate to Login page
     */
    public void clickProceedToCheckout() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton));
            
            click(proceedToCheckoutButton);
            
            // Wait for login page to load
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Proceed to Checkout", e);
        }
    }

    // TODO: Add verifications for future
    // - Verify cart items
    // - Verify cart total
    // - Verify product details in cart
    // - Verify quantity in cart
}