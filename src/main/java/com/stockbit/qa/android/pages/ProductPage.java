// ProductPage.java
package com.stockbit.qa.android.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for Product Listing and Product Detail pages
 */
public class ProductPage extends BasePage {

    // Product item on listing page - Sauce Lab Back Packs
    private static final String BACKPACK_CONTENT_DESC = "Sauce Lab Back Packs";
    
    // Product Detail page elements
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/productTV")
    private WebElement productTitle;
    
    // Quantity controls - using content-desc
    private static final String INCREASE_QTY_DESC = "Increase item quantity";
    private static final String DECREASE_QTY_DESC = "Decrease item quantity";
    
    // Add to Cart button
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement addToCartButton;
    
    // Cart icon on top right
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartCircleRL")
    private WebElement cartIcon;

    public ProductPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Click on the Backpack product from listing page
     */
    public void clickBackpackProduct() {
        try {
            WebElement backpack = driver.findElement(
                AppiumBy.xpath(String.format(
                    "//android.widget.ImageView[@content-desc='%s']",
                    BACKPACK_CONTENT_DESC
                ))
            );
            click(backpack);
            waitForProductDetailPage();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on Backpack product", e);
        }
    }

    /**
     * Wait for product detail page to load
     */
    private void waitForProductDetailPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(productTitle));
    }

    /**
     * Verify we're on product detail page
     */
    public boolean isProductDetailPageDisplayed() {
        return isDisplayed(productTitle);
    }

    /**
     * Increase quantity by clicking the increase button multiple times
     * @param times number of times to click increase
     */
    public void increaseQuantity(int times) {
        try {
            WebElement increaseButton = driver.findElement(
                AppiumBy.xpath(String.format(
                    "//android.widget.ImageView[@content-desc='%s']",
                    INCREASE_QTY_DESC
                ))
            );
            
            for (int i = 0; i < times; i++) {
                click(increaseButton);
                // Small delay between clicks
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to increase quantity", e);
        }
    }

    /**
     * Decrease quantity by clicking the decrease button multiple times
     * @param times number of times to click decrease
     */
    public void decreaseQuantity(int times) {
        try {
            WebElement decreaseButton = driver.findElement(
                AppiumBy.xpath(String.format(
                    "//android.widget.ImageView[@content-desc='%s']",
                    DECREASE_QTY_DESC
                ))
            );
            
            for (int i = 0; i < times; i++) {
                click(decreaseButton);
                // Small delay between clicks
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to decrease quantity", e);
        }
    }

    /**
     * Click Add to Cart button
     */
    public void clickAddToCart() {
        try {
            click(addToCartButton);
            // Wait a bit for cart update
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Add to Cart", e);
        }
    }

    /**
     * Click on the cart icon to view cart
     */
    public void clickCartIcon() {
        try {
            click(cartIcon);
            // Wait for cart page to load
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click cart icon", e);
        }
    }

    // TODO: Add verifications for future
    // - Verify product name
    // - Verify product price
    // - Verify quantity value
    // - Verify cart badge count
}