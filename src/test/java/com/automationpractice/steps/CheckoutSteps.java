package com.automationpractice.steps;

import com.automationpractice.pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckoutSteps {
    @When("User mouse hovers on product and clicks on Add to cart")
    public void userMouseHoversOnProductAndClicksOnAddToCart() {
        new HomePage().acceptCookiesIfPresent();
        new HomePage().mouseHoverToProduct();

    }

    @Then("User should be able to successfully add product into the cart")
    public void userShouldBeAbleToSuccessfullyAddProductIntoTheCart() {
        new HomePage().clickOnAddToCart();
    }

    @When("User clicks on view cart")
    public void userClicksOnViewCart() {
        new HomePage().verifySuccessfullyAddedButton();
    }

    @And("user clicks on proceed to checkout")
    public void userClicksOnProceedToCheckout() {
        new HomePage().clickOnViewCart();
        new CheckOutPage().clickOnProceed();
    }

    @And("User should be able to see the address details")
    public void userShouldBeAbleToSeeTheAddressDetails() {
        new AddressDetailsPage().verifyCityAndState();
        new AddressDetailsPage().verifyCountry();
        new AddressDetailsPage().verifyStreetAdress();
        new AddressDetailsPage().verifyFirstAndLastName();
        new AddressDetailsPage().verifyPhoneNumber();
    }

    @When("User clicks on Place order")
    public void userClicksOnPlaceOrder() {
        new AddressDetailsPage().clickOnPlaceOrder();
    }

    @Then("User should be proceed to payment page")
    public void userShouldBeProceedToPaymentPage() {
    }

    @When("User enters card details name {string} and number on card {string}")
    public void userEntersCardDetailsNameAndNumberOnCard(String name, String number) {
        new CardDetailsPage().enterNameOnCardDetails(name);
        new CardDetailsPage().enterCardNumber(number);
    }

    @And("User add CVC {string}")
    public void userAddCVC(String cvcNumber){
        new CardDetailsPage().enterCvc(cvcNumber);
    }

    @And("User adds expiration month {string} and year {string}")
    public void userAddsExpirationMonthAndYear(String month, String year) {
        new CardDetailsPage().enterExpirationMonth(month);
        new CardDetailsPage().enterExpirationYear(year);
    }

    @And("user clicks on pay and confirm Order")
    public void userClicksOnPayAndConfirmOrder() {
        new CardDetailsPage().clickOnConfirmOrder();
    }

    @Then("User should see the successful text")
    public void userShouldSeeTheSuccessfulText() {
        new SuccessfulOrderPlacedPage().verifyConfirmationText();
    }

    @And("User should able to download the Invoice")
    public void userShouldAbleToDownloadTheInvoice() {
        new SuccessfulOrderPlacedPage().clickOnInvoice();
    }
}
