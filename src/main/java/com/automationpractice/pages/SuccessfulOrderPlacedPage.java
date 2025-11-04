package com.automationpractice.pages;

import com.automationpractice.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SuccessfulOrderPlacedPage extends Utility {

    public SuccessfulOrderPlacedPage() {
        PageFactory.initElements(driver, this); // ✅ must be here
    }


    @CacheLookup
    @FindBy(xpath = "//p[normalize-space()='Congratulations! Your order has been confirmed!']")
    WebElement confirmationText;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Download Invoice']")
    WebElement invoice;

    public String verifyConfirmationText(){
        return getTextFromElement(confirmationText);
    }
    public void clickOnInvoice(){
        clickOnElement(invoice);
    }
}
