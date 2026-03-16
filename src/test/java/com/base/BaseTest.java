package com.base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

// Driver init & Threadlocal = helps in run test in parallel
public class BaseTest {

    protected static ThreadLocal <WebDriver> driver = new ThreadLocal<>();

    public void setup(){
        //driver details
        WebDriverManager.chromedriver().setup();

        //using chromeoption to block Password breach warning
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--guest");
        driver.set(new ChromeDriver(options));
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public WebDriver getDriver(){
        return driver.get();
    }
    
    
    public void tearDown(){
        if(getDriver()!=null){
            try{
                getDriver().quit(); //ensure session is killed
            }finally{
                driver.remove(); //clears threadlocal memory
            }
        }
    }
}
