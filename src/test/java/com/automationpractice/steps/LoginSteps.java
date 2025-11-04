package com.automationpractice.steps;

import com.automationpractice.pages.HomePage;
import com.automationpractice.pages.RegistrationPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    @Given("User is on homepage")
    public void userIsOnHomepage() {
        new HomePage().acceptCookiesIfPresent();
    }

    @When("User clicks on login button on Homepage")
    public void userClicksOnLoginButtonOnHomepage() {
        new HomePage().clickOnLoginButton();
    }

    @And("User enters email {string} and password {string}")
    public void userEntersEmailAndPassword(String name, String password) {

        new RegistrationPage().enterValidLoginName(name);
        new RegistrationPage().enterValidPassword(password);

    }

    @And("user clicks on Login button")
    public void userClicksOnLoginButton() {
        new RegistrationPage().clickOnLogin();
    }

    @Then("User should log in successfully")
    public void userShouldLogInSuccessfully() {
    }



}
