// NavigationMenuPage

package com.stockbit.qa.android.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for Navigation Menu/Drawer
 * Handles all navigation menu interactions with smart scrolling and element detection
 */
public class NavigationMenuPage extends BasePage {

    // Navigation menu button (hamburger icon)
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/menuIV")
    private WebElement menuButton;

    // Navigation drawer container
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/container")
    private WebElement navigationDrawer;

    // Base locator for all menu items (they share the same resource-id)
    private static final String MENU_ITEM_ID = "com.saucelabs.mydemoapp.android:id/itemTV";

    public NavigationMenuPage(AndroidDriver driver) {
        super(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    /**
     * Opens the navigation menu
     */
    public void openMenu() {
        try {
            click(menuButton);
            waitForMenuToOpen();
        } catch (Exception e) {
            System.err.println("⚠ Failed to open menu: " + e.getMessage());
            throw new RuntimeException("Could not open navigation menu", e);
        }
    }

    /**
     * Waits for the menu to open
     */
    private void waitForMenuToOpen() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(navigationDrawer));
    }

    /**
     * Checks if the navigation menu is displayed
     */
    public boolean isMenuDisplayed() {
        return isDisplayed(navigationDrawer);
    }

    /**
     * Dynamic method to find any menu item by text
     * Uses AppiumBy locators and handles scrolling automatically
     */
    private WebElement findMenuItem(String menuItemText) {
        // First, try to find the element directly using AppiumBy
        try {
            WebElement element = driver.findElement(
                AppiumBy.xpath(String.format(
                    "//android.widget.TextView[@resource-id='%s' and @text='%s']",
                    MENU_ITEM_ID,
                    menuItemText
                ))
            );
            
            // Check if element is displayed
            if (element.isDisplayed()) {
                return element;
            }
        } catch (NoSuchElementException e) {
            // Element not found, will try scrolling
        }

        // If not found or not visible, try scrolling
        return scrollToMenuItem(menuItemText);
    }

    /**
     * Scrolls to find a menu item using Android UiScrollable
     * This is the proper way to handle scrolling in Android
     */
    private WebElement scrollToMenuItem(String menuItemText) {
        try {
            // Use UiScrollable to scroll to the element
            String uiAutomatorQuery = String.format(
                "new UiScrollable(new UiSelector().scrollable(true).instance(0))" +
                ".scrollIntoView(new UiSelector().resourceId(\"%s\").text(\"%s\"))",
                MENU_ITEM_ID,
                menuItemText
            );

            return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorQuery));
            
        } catch (Exception e) {
            // If UiScrollable fails, try alternative approach
            System.err.println("⚠ UiScrollable failed, trying alternative method...");
            return findMenuItemWithAlternativeScroll(menuItemText);
        }
    }

    /**
     * Alternative scrolling method if UiScrollable doesn't work
     */
    private WebElement findMenuItemWithAlternativeScroll(String menuItemText) {
        // Try using text-based UiSelector as fallback
        try {
            String uiAutomatorQuery = String.format(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                ".scrollIntoView(new UiSelector().text(\"%s\"))",
                menuItemText
            );
            
            return driver.findElement(AppiumBy.androidUIAutomator(uiAutomatorQuery));
        } catch (Exception e) {
            throw new NoSuchElementException(
                "Could not find menu item '" + menuItemText + "' even after scrolling. " +
                "Available methods exhausted."
            );
        }
    }

    /**
     * Checks if a specific menu item is displayed
     */
    public boolean isMenuItemDisplayed(String menuItemText) {
        try {
            WebElement menuItem = findMenuItem(menuItemText);
            return menuItem != null && menuItem.isDisplayed();
        } catch (Exception e) {
            System.err.println("⚠ Menu item '" + menuItemText + "' not found: " + e.getMessage());
            return false;
        }
    }

    /**
     * Clicks on any menu item by text
     * Simple and reliable - handles scrolling automatically
     */
    public void clickMenuItem(String menuItemText) {
        try {
            WebElement menuItem = findMenuItem(menuItemText);
            click(menuItem);
            
            // Small wait for page transition to start
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click menu item: " + menuItemText, e);
        }
    }

    // ========== Convenience methods for commonly used menu items ==========
    
    public void clickCatalog() {
        clickMenuItem("Catalog");
    }

    public void clickWebView() {
        clickMenuItem("WebView");
    }

    public void clickQRCodeScanner() {
        clickMenuItem("QR Code Scanner");
    }

    public void clickGeoLocation() {
        clickMenuItem("Geo Location");
    }

    public void clickDrawing() {
        clickMenuItem("Drawing");
    }

    public void clickAbout() {
        clickMenuItem("About");
    }

    public void clickResetAppState() {
        clickMenuItem("Reset App State");
    }

    public void clickFingerPrint() {
        clickMenuItem("FingerPrint");
    }

    public void clickReportBug() {
        clickMenuItem("Report a Bug");
    }

    public void clickReportBugDebug() {
        clickMenuItem("Report a Bug (debug)");
    }

    public void clickCrashApp() {
        clickMenuItem("Crash app (debug)");
    }

    public void clickLogIn() {
        clickMenuItem("Log In");
    }
}