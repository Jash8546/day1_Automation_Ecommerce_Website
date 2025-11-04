package com.automationpractice.pages;

import com.automationpractice.utility.Utility;
import jdk.jshell.execution.Util;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CardDetailsPage extends Utility {

    public CardDetailsPage() {
        PageFactory.initElements(driver, this); // ✅ must be here
    }


    @CacheLookup
    @FindBy(xpath = "//input[@name='name_on_card']")
    WebElement cardName;

    @CacheLookup
    @FindBy(xpath = "//input[@name='card_number']")
    WebElement cardNumber;

    @CacheLookup
    @FindBy(css = "input[placeholder='ex. 311']")
    WebElement cvc;

    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='MM']")
    WebElement expireMonth;

    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='YYYY']")
    WebElement expireYear;

    @CacheLookup
    @FindBy(css = "#submit")
    WebElement submitButton;

    public void enterNameOnCardDetails(String cardHolderName){
        sendTextToElement(cardName, cardHolderName);
    }

    public void enterCardNumber(String enterCardNumber){
        sendTextToElement(cardNumber, enterCardNumber);
    }
    public void enterCvc(String cvcNumber){
        sendTextToElement(cvc, cvcNumber);
    }
    public void enterExpirationMonth(String enterExpireMonth){
        sendTextToElement(expireMonth, enterExpireMonth);
    }
    public void enterExpirationYear(String enterExpireYear){
        sendTextToElement(expireYear,enterExpireYear);
    }
    public void clickOnConfirmOrder(){
        clickOnElement(submitButton);
    }
}
