package com.automationpractice.steps;

import com.automationpractice.pages.HomePage;
import com.automationpractice.pages.RegistrationPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegistrationSteps {
    @Given("User is on Homepage")
    public void userIsOnHomepage() {
        new HomePage().acceptCookiesIfPresent();

    }
    @When("User mouse hovers to signup button")
    public void userMouseHoversToSignupButton() {
        new HomePage().mousehovertosignup();
    }

    @And("User clicks on signup")
    public void userClicksOnSignup() {
        new HomePage().clickonsignup();
    }

    @And("User clicks on Username Field")
    public void userClicksOnUsernameField() {
        new HomePage().clicksOnUserNameField();
    }

    @And("User enter username {string}")
    public void userEnterUsername(String userNameField) {
        new HomePage().enterUsername(userNameField);
    }

    @And("User Clicks on Email address field")
    public void userClicksOnEmailAddressField() {
        new HomePage().clicksOnEmailField();
    }

    @And("User enters email {string}")
    public void userEntersEmail(String emailField) {
        new HomePage().enteremail(emailField);
    }
    @And("User clicks on signup button")
    public void userClicksOnSignupButton() {
        new HomePage().clickOnSignUpButton();
    }

    @Then("User should successfully signup and see the homepage")
    public void userShouldSuccessfullySignupAndSeeTheHomepage() {

    }


    @Then("User should see the extended registration page")
    public void userShouldSeeTheExtendedRegistrationPage() {
    }

    @And("User clicks on Title")
    public void userClicksOnTitle() {
        new RegistrationPage().selectTitle();
    }

    @And("User enters password {string}")
    public void userEntersPassword(String passwordd){
        new RegistrationPage().enterPassword(passwordd);
    }

    @And("User selects date of birth")
    public void userSelectsDateOfBirth() {
        new RegistrationPage().selectBirthdate();
        new RegistrationPage().selectMonth();
        new RegistrationPage().selectYear();
    }

    @And("User enters Name {string} and last name {string}")
    public void userEntersNameAndLastName(String name, String lastName){
        new RegistrationPage().enterFirstName(name);
        new RegistrationPage().enterLastName(lastName);
    }

    @And("User enters address {string}")
    public void userEntersAddress(String add) {
        new RegistrationPage().enterAddress(add);
    }

    @And("User select country from dropdown")
    public void userSelectCountryFromDropdown() {
        new RegistrationPage().selectCountry();
    }

    @And("User enters State {string} and city {string}")
    public void userEntersStateAndCity(String state, String city) {
        new RegistrationPage().enterState(state);
        new RegistrationPage().enterCity(city);
    }

    @And("User enters Zipcode {string}")
    public void userEntersZipcode(String zip) {
        new RegistrationPage().enterZipcode(zip);
    }

    @And("User enters phone number {string}")
    public void userEntersPhoneNumber(String number) {
        new RegistrationPage().enterMobileNumber(number);
    }

    @And("User Clicks on Create Account")
    public void userClicksOnCreateAccount() {
        new RegistrationPage().clickOnCreate();
    }

    @Then("user should successfully create the account")
    public void userShouldSuccessfullyCreateTheAccount() {
        new RegistrationPage().verifyRegistrationText();
    }
}
