@smoke @checkout

Feature: Place Order

  Background:
  Given User should log in successfully

  Scenario: User should be able to purchase item successfully

    When User mouse hovers on product and clicks on Add to cart
    Then User should be able to successfully add product into the cart
    When User clicks on view cart
    And user clicks on proceed to checkout
    And User should be able to see the address details
    When User clicks on Place order
    Then User should be proceed to payment page
    When  User enters card details name "Jash" and number on card "1234567654"
    And User add CVC "234"
    And User adds expiration month "12" and year "2026"
    And user clicks on pay and confirm Order
    Then User should see the successful text
    And User should able to download the Invoice
