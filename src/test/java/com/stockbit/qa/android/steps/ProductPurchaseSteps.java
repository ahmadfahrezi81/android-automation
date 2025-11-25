// ProductPurchaseSteps.java
package com.stockbit.qa.android.steps;

import com.stockbit.qa.android.pages.*;
import com.stockbit.qa.android.utils.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;

/**
 * Step definitions for Product Purchase flow
 * Optimistic flow - minimal verifications for now
 */
public class ProductPurchaseSteps {

    private AndroidDriver driver;
    private ProductPage productPage;
    private CartPage cartPage;
    private LoginPage loginPage;
    private CheckoutPage checkoutPage;
    private PaymentPage paymentPage;
    private ReviewOrderPage reviewOrderPage;
    private OrderCompletePage orderCompletePage;

    public ProductPurchaseSteps() {
        this.driver = DriverManager.getDriver();
        this.productPage = new ProductPage(driver);
        this.cartPage = new CartPage(driver);
        this.loginPage = new LoginPage(driver);
        this.checkoutPage = new CheckoutPage(driver);
        this.paymentPage = new PaymentPage(driver);
        this.reviewOrderPage = new ReviewOrderPage(driver);
        this.orderCompletePage = new OrderCompletePage(driver);
    }

    // ========== Product Selection ==========

    @When("I click on the Backpack product")
    public void iClickOnTheBackpackProduct() {
        System.out.println("Clicking on Backpack product...");
        productPage.clickBackpackProduct();
        System.out.println("✓ Clicked on Backpack product");
    }

    @Then("I should be on the product detail page")
    public void iShouldBeOnTheProductDetailPage() {
        Assert.assertTrue("Product detail page is not displayed",
                productPage.isProductDetailPageDisplayed());
        System.out.println("✓ Product detail page is displayed");
    }

    // ========== Quantity Management ==========

    @When("I increase the quantity to {int}")
    public void iIncreaseTheQuantityTo(int times) {
        System.out.println("Increasing quantity " + times + " times...");
        productPage.increaseQuantity(times);
        System.out.println("✓ Increased quantity " + times + " times");
    }

    @When("I decrease the quantity by {int}")
    public void iDecreaseTheQuantityBy(int times) {
        System.out.println("Decreasing quantity " + times + " times...");
        productPage.decreaseQuantity(times);
        System.out.println("✓ Decreased quantity " + times + " times");
    }

    // ========== Add to Cart ==========

    @When("I click Add to Cart button")
    public void iClickAddToCartButton() {
        System.out.println("Clicking Add to Cart...");
        productPage.clickAddToCart();
        System.out.println("✓ Added to cart");
    }

    @When("I click on the cart icon")
    public void iClickOnTheCartIcon() {
        System.out.println("Clicking cart icon...");
        productPage.clickCartIcon();
        System.out.println("✓ Clicked cart icon");
    }

    // ========== Cart & Checkout ==========

    @When("I click Proceed to Checkout")
    public void iClickProceedToCheckout() {
        System.out.println("Clicking Proceed to Checkout...");
        cartPage.clickProceedToCheckout();
        System.out.println("✓ Clicked Proceed to Checkout");
    }

    // ========== Login ==========

    @When("I login with username {string} and password {string}")
    public void iLoginWithUsernameAndPassword(String username, String password) {
        System.out.println("Logging in with username: " + username);
        loginPage.login(username, password);
        System.out.println("✓ Logged in successfully");
    }

    @Then("I should be on the checkout page")
    public void iShouldBeOnTheCheckoutPage() {
        Assert.assertTrue("Checkout page is not displayed",
                checkoutPage.isCheckoutPageDisplayed());
        System.out.println("✓ Checkout page is displayed");
    }

    // ========== Shipping Address ==========

    @When("I fill in the shipping address:")
    public void iFillInTheShippingAddress(io.cucumber.datatable.DataTable dataTable) {
        var data = dataTable.asMap(String.class, String.class);

        String fullName = data.get("Full Name");
        String address = data.get("Address");
        String city = data.get("City");
        String zipCode = data.get("Zip Code");
        String country = data.get("Country");

        System.out.println("Filling shipping address...");
        checkoutPage.fillShippingAddress(fullName, address, city, zipCode, country);
        System.out.println("✓ Filled shipping address");
    }

    @When("I click To Payment button")
    public void iClickToPaymentButton() {
        System.out.println("Clicking To Payment...");
        checkoutPage.clickToPayment();
        System.out.println("✓ Clicked To Payment");
    }

    // ========== Payment Information ==========

    @When("I fill in the payment information:")
    public void iFillInThePaymentInformation(io.cucumber.datatable.DataTable dataTable) {
        var data = dataTable.asMap(String.class, String.class);

        String fullName = data.get("Full Name");
        String cardNumber = data.get("Card Number");
        String expirationDate = data.get("Expiration Date");
        String securityCode = data.get("Security Code");

        System.out.println("Filling payment information...");
        paymentPage.fillPaymentInfo(fullName, cardNumber, expirationDate, securityCode);
        System.out.println("✓ Filled payment information");
    }

    @When("I click Review Order button")
    public void iClickReviewOrderButton() {
        System.out.println("Clicking Review Order...");
        paymentPage.clickReviewOrder();
        System.out.println("✓ Clicked Review Order");
    }

    // ========== Review & Place Order ==========

    @Then("I should be on the review order page")
    public void iShouldBeOnTheReviewOrderPage() {
        Assert.assertTrue("Review Order page is not displayed",
                reviewOrderPage.isReviewOrderPageDisplayed());
        System.out.println("✓ Review Order page is displayed");
    }

    @When("I click Place Order button")
    public void iClickPlaceOrderButton() {
        System.out.println("Placing order...");
        reviewOrderPage.clickPlaceOrder();
        System.out.println("✓ Clicked Place Order");
    }

    // ========== Order Completion ==========

    @Then("I should see the checkout complete page")
    public void iShouldSeeTheCheckoutCompletePage() {
        Assert.assertTrue("Checkout Complete page is not displayed",
                orderCompletePage.isCheckoutCompleteDisplayed());
        System.out.println("✓ Checkout Complete page is displayed");
    }

    @Then("the heading should say {string}")
    public void theHeadingShouldSay(String expectedHeading) {
        String actualHeading = orderCompletePage.getCheckoutCompleteText();
        Assert.assertEquals("Checkout heading doesn't match", expectedHeading, actualHeading);
        System.out.println("✓ Heading verified: " + actualHeading);
    }

    @Then("the description should say {string}")
    public void theDescriptionShouldSay(String expectedDescription) {
        String actualDescription = orderCompletePage.getOrderDescriptionText();
        Assert.assertEquals("Order description doesn't match",
                expectedDescription, actualDescription);
        System.out.println("✓ Description verified: " + actualDescription);
    }

    @When("I click Continue Shopping")
    public void iClickContinueShopping() {
        System.out.println("Clicking Continue Shopping...");
        orderCompletePage.clickContinueShopping();
        System.out.println("✓ Clicked Continue Shopping");
    }

    // TODO: Future enhancements
    // - Add quantity verification after increase/decrease
    // - Add cart badge verification
    // - Add product price verification
    // - Add order total verification
    // - Add error handling for failed transactions
}