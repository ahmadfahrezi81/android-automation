# ProductPurchase.feature
@purchase
Feature: Product Purchase Flow
  As a customer
  I want to purchase products from the app
  So that I can complete an end-to-end shopping experience

  Background:
    Given the app is launched

  @complete-purchase @smoke
  Scenario: Complete product purchase flow - Backpack
    # Select Product
    When I click on the Backpack product
    Then I should be on the product detail page
    # Adjust Quantity
    When I increase the quantity to 10
    And I decrease the quantity by 5
    # Add to Cart
    When I click Add to Cart button
    And I click on the cart icon
    # Proceed to Checkout (triggers login)
    When I click Proceed to Checkout
    # Login
    When I login with username "bod@example.com" and password "10203040"
    Then I should be on the checkout page
    # Fill Shipping Address
    When I fill in the shipping address:
      | Full Name | Rebecca Winter |
      | Address   | Mandorley 112  |
      | City      | Truro          |
      | Zip Code  |          89750 |
      | Country   | United Kingdom |
    And I click To Payment button
    # Fill Payment Information
    When I fill in the payment information:
      | Full Name       | Rebecca Winter      |
      | Card Number     | 3258 1256 7568 7891 |
      | Expiration Date |               03/25 |
      | Security Code   |                 123 |
    And I click Review Order button
    # Review and Place Order
    Then I should be on the review order page
    When I click Place Order button
    # Verify Order Completion
    Then I should see the checkout complete page
    And the heading should say "Checkout Complete"
    And the description should say "Your order has been dispatched and will arrive as fast as the pony gallops!"
    # Return to Shopping
    When I click Continue Shopping
    And I wait for 2 seconds
  # TODO: Future test scenarios to add:
  # - Purchase with different quantities
  # - Purchase different products
  # - Purchase multiple products
  # - Verify cart calculations
  # - Test invalid payment information
  # - Test invalid shipping address
  # - Test login with invalid credentials
  # - Verify order summary details
  # - Test removing items from cart
