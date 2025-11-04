package com.automationpractice.pages;

import com.automationpractice.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class RegistrationPage extends Utility {

    public RegistrationPage() {
        PageFactory.initElements(driver, this);
    }

    @CacheLookup
    @FindBy(xpath = "//input[@id='id_gender1']")
    WebElement genderButton;

    @CacheLookup
    @FindBy(xpath = "//input[@id='password']")
    WebElement passwordField;

    @CacheLookup
    @FindBy(xpath = "//select[@id='days']")
    WebElement birthDate;

    @CacheLookup
    @FindBy(id = "months")
    WebElement month;

    @CacheLookup
    @FindBy(name = "years")
    WebElement year;

    @CacheLookup
    @FindBy(xpath = "//input[@id='first_name']")
    WebElement firstNameField;

    @CacheLookup
    @FindBy(xpath = "//input[@id='last_name']")
    WebElement lastNameField;

    @CacheLookup
    @FindBy(id = "address1")
    WebElement addressField;

    @CacheLookup
    @FindBy(xpath = "//select[@id='country']")
    WebElement countryField;

    @CacheLookup
    @FindBy(css = "#state")
    WebElement stateField;

    @CacheLookup
    @FindBy(xpath = "//input[@id='city']")
    WebElement cityField;

    @CacheLookup
    @FindBy(css = "#zipcode")
    WebElement zipcodeField;

    @CacheLookup
    @FindBy(xpath = "//input[@id='mobile_number']")
    WebElement numberField;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Create Account']")
    WebElement createButton;

    @CacheLookup
    @FindBy(xpath = "//b[normalize-space()='Account Created!']")
    WebElement accountCreated;

    @CacheLookup
    @FindBy(name = "email")
    WebElement loginName;

    @CacheLookup
    @FindBy(name = "password")
    WebElement loginPassword;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Login']")
    WebElement loginButton;

    @CacheLookup
    @FindBy(css = "a[href='/login']")
    WebElement loginButtonHomePage;

    public void selectTitle() {
        clickOnElement(genderButton);
    }

    public void enterPassword(String password) {
        sendTextToElement(passwordField, password);
    }

    public void selectBirthdate() {
        Select select = new Select(birthDate);
        select.selectByValue("23");
    }

    public void selectMonth() {
        Select select = new Select(month);
        select.selectByIndex(6);
    }

    public void selectYear() {
        Select select = new Select(year);
        select.selectByVisibleText("2002");
    }

    public void enterFirstName(String firstName) {
        sendTextToElement(firstNameField, firstName);
    }
    public void enterLastName(String lastName){
        sendTextToElement(lastNameField,lastName);
    }
    public void enterAddress(String address){
        sendTextToElement(addressField,address);
    }
    public void selectCountry(){
        Select select = new Select(countryField);
        select.selectByValue("India");
    }
    public void enterState(String state){
        sendTextToElement(stateField,state);
    }
    public void enterCity(String city){
        sendTextToElement(cityField,city);
    }
    public void enterZipcode(String zipcode){
        sendTextToElement(zipcodeField, zipcode);
    }
    public void enterMobileNumber(String mobileNumber){
        sendTextToElement(numberField,mobileNumber);
    }
    public void clickOnCreate(){
        clickOnElement(createButton);
    }

    public String verifyRegistrationText(){
        return getTextFromElement(accountCreated);
    }

    public void enterValidLoginName(String name){
        sendTextToElement(loginName,name);
    }
    public void enterValidPassword(String password){
        sendTextToElement(loginPassword,password);
    }
    public void clickOnLogin(){
        clickOnElement(loginButton);
    }
    public void clickOnLoginOnHomepage(){
        clickOnElement(loginButtonHomePage);
    }


}



