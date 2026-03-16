package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// parabank login
public class LoginPage {

    //driver comes here
    private WebDriver driver;
    
    //locators will come here
    private By usernameFiled = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//input[@value='Log In']");
    private By welcomeMessage = By.className("smallText");

    //contructor
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    //actions
    public void enterCredentials(String user, String pass){
        driver.findElement(usernameFiled).sendKeys(user);
        driver.findElement(passwordField).sendKeys(pass);
    }

    public void clickLogin(){
        driver.findElement(loginButton).click();
    }

    public String getWelcomeMessage(){
        return driver.findElement(welcomeMessage).getText();
    }
    
}
