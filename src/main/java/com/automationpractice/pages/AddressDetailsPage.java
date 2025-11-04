package com.automationpractice.pages;

import com.automationpractice.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddressDetailsPage extends Utility {

    public AddressDetailsPage() {
        PageFactory.initElements(driver, this); // ✅ must be here
    }


    @CacheLookup
    @FindBy(css = "ul[id='address_delivery'] li[class='address_firstname address_lastname']")
    WebElement verifyName;

    @CacheLookup
    @FindBy(css = "ul[id='address_delivery'] li:nth-child(2)")
    WebElement verifyAddressLine1;

    @CacheLookup
    @FindBy(css = "ul[id='address_delivery'] li[class='address_city address_state_name address_postcode']")
    WebElement verifyAddressLine2;

    @CacheLookup
    @FindBy(css = "ul[id='address_delivery'] li[class='address_country_name']")
    WebElement verifyAddressLine3;

    @CacheLookup
    @FindBy(css = "ul[id='address_delivery'] li[class='address_phone']")
    WebElement contactNumber;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Place Order']")
    WebElement placeOrderButton;

    public String verifyFirstAndLastName(){
        return getTextFromElement(verifyName);
    }

    public String verifyStreetAdress(){
        return getTextFromElement(verifyAddressLine1);
    }

    public String verifyCityAndState(){
        return getTextFromElement(verifyAddressLine2);
    }

    public String verifyCountry(){
        return getTextFromElement(verifyAddressLine3);
    }

    public String verifyPhoneNumber(){
        return getTextFromElement(contactNumber);
    }

    public void clickOnPlaceOrder(){
        safeClick(placeOrderButton);
    }
}
