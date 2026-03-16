package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


// parabank payment form
public class BillPayPage {
    private WebDriver driver;
    private WebDriverWait wait;

    //Locators
    private By billPayLink = By.linkText("Bill Pay");
    private By payeenameField = By.name("payee.name");
    private By addressField = By.name("payee.address.street");
    private By cityField = By.name("payee.address.city");
    private By statefield = By.name("payee.address.state");
    private By zipcodeField = By.name("payee.address.zipCode");
    private By phoneField = By.name("payee.phoneNumber");
    private By accountField = By.name("payee.accountNumber");
    private By verifyAccountField = By.name("verifyAccount");
    private By AmountField = By.name("amount");
    private By sendPaymentbutton = By.xpath("//input[@value=\"Send Payment\"]");
    private   By succesMsg = By.xpath("//h1[text()=\"Bill Payment Complete\"]");



//this constructor must be public
    public BillPayPage(WebDriver driver) {
        //TODO Auto-generated constructor stub
        this.driver = driver;
        this.wait =new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    public void clickBillPay() {
        wait.until(ExpectedConditions.elementToBeClickable(billPayLink)).click();
    }

    public void fillForm(String name, String address, String city, String state, String zipcode, String phone, String account,String verifyAccount, String  amount) {
                wait.until(ExpectedConditions.visibilityOfElementLocated(payeenameField));
                // System.out.println("Data Map Content: "+data);
                driver.findElement(payeenameField).sendKeys(name); 
                driver.findElement(addressField).sendKeys(address);                              
                driver.findElement(cityField).sendKeys(city);
                driver.findElement(statefield).sendKeys(state);
                driver.findElement(zipcodeField).sendKeys(zipcode);
                driver.findElement(phoneField).sendKeys(phone);
                driver.findElement(accountField).sendKeys(account);
                driver.findElement(verifyAccountField).sendKeys(verifyAccount);
                driver.findElement(AmountField).sendKeys(amount);   
    }

    public void sendPayment() {
        driver.findElement(sendPaymentbutton).click();
    }

    public String getConfirmationMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(succesMsg)).getText();
        // TODO Auto-generated method stub
        
    }


    
    
    
    


    
}
