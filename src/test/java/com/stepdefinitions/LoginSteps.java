package com.stepdefinitions;

import org.junit.Assert;
import org.openqa.selenium.By;

import com.base.BaseTest;
import com.pages.LoginPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends BaseTest{
    LoginPage loginpage;

@Given("the user navigates to the ParaBank login page")
public void the_user_navigates_to_the_para_bank_login_page() {
    setup(); //starts browser via basetest
    getDriver().manage().deleteAllCookies();
    // getDriver().get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");
    loginpage = new LoginPage(getDriver());
    //Check if we already logged in
boolean isLoggedOut = getDriver().findElements(By.linkText("Log Out")).isEmpty();  
if(isLoggedOut){
    getDriver().get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");
}  else{
    System.out.println("LOG: already logged in");
}
}
@When("the user enters {string} and password {string}")
public void the_user_enters_and_password(String user, String pass) {
    loginpage.enterCredentials(user, pass);
    
}
@When("click on login buttone")
public void click_on_login_buttone() {
    loginpage.clickLogin();
    
}
@Then("the user should be redirected to the {string} page")
public void the_user_should_be_redirected_to_the_page(String string) {
   
}
@Then("the welcome message should display {string}")
public void the_welcome_message_should_display(String expectedMessage) {
String actualMessage = loginpage.getWelcomeMessage();
System.out.println("DEBUG: Found actual text: " + actualMessage);

// Check if the actual text contains "Welcome"
Assert.assertTrue("Assertion Failed! Expected Welcome but got: " + actualMessage, 
actualMessage.contains("Welcome"));}

    
}
