package com.automationpractice.pages;

import com.automationpractice.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends Utility {
    public HomePage(){
     PageFactory.initElements(driver, this);
    }

    private static final Logger log = LogManager.getLogger(HomePage.class.getName());

    @CacheLookup
    @FindBy(xpath = "//p[text()='Consent']")
    WebElement acceptCookiesButton;


    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    WebElement signup;

    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement username;

    @CacheLookup
    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement emailAddress;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Signup']")
    WebElement signupButton;

    @CacheLookup
    @FindBy(xpath = "//img[@alt='Website for automation practice']")
    WebElement homePage;

    @CacheLookup
    @FindBy(xpath = "//div[@class='features_items']//div[2]//div[1]//div[1]//div[2]")
    WebElement product;

    @CacheLookup
    @FindBy(linkText = "Add to cart")
    WebElement addToCartButton;

    @CacheLookup
    @FindBy(xpath = "//h4[normalize-space()='Added!']")
    WebElement verifyAdded;

    @CacheLookup
    @FindBy(xpath = "//u[normalize-space()='View Cart']")
    WebElement viewCart;

    @CacheLookup
    @FindBy(css = "a[href='/login']")
    WebElement Login;

    // 🧩 Step 1: Add this helper method
    public void closeAdsIfPresent() {
        try {
            driver.switchTo().frame("aswift_2");
            System.out.println("⚠️ Ad iframe found - switching context");
            driver.switchTo().defaultContent();
            System.out.println("✅ Returned to main content after closing ad");
        } catch (Exception ignored) {
            driver.switchTo().defaultContent();
        }
    }

    // 🧩 Step 2: Modify your click method
    public void clickOnAddToCart() {
        closeAdsIfPresent();
        try {
            waitForElementToBeClickable(addToCartButton, 10);
            clickOnElement(addToCartButton);
            System.out.println("✅ Clicked on 'Add to Cart' button successfully");
        } catch (ElementClickInterceptedException e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", addToCartButton);
            System.out.println("⚠️ Element was intercepted - clicked using JS instead");
        }
    }



    public void mousehovertosignup() {
        mouseHoverToElement(signup);
    }

    public void clickonsignup() {
        clickOnElement(signup);
    }

    public void clicksOnUserNameField() {
        clickOnElement(username);
    }

    public void enterUsername(String user) {
        sendTextToElement(username, user);
    }

    public void clicksOnEmailField() {
        clickOnElement(emailAddress);
    }

    public void enteremail(String email) {
        sendTextToElement(emailAddress, email);
    }

    public void clickOnSignUpButton() {
        clickOnElement(signupButton);
    }

    public void acceptCookiesIfPresent() {
        try {
            if (acceptCookiesButton.isDisplayed()) {
                clickOnElement(acceptCookiesButton);
                log.info("✅ Cookies accepted successfully");
            }
        } catch (Exception e) {
            log.info("ℹ️ No cookie popup found — continuing without action");
        }
    }

    public String verifyHomePage() {
        return getTextFromElement(homePage);

    }

    public void mouseHoverToProduct() {
        mouseHoverToElement(product);
    }



    public String verifySuccessfullyAddedButton() {
        return getTextFromElement(verifyAdded);
    }

    public void clickOnViewCart(){
        clickOnElement(viewCart);
    }

    public void clickOnLoginButton(){
        waitForElementToBeClickable(Login, 10);
        clickOnElement(Login);
    }


}







