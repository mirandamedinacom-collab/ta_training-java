package com.miranda;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage extends BasePage{

    public LoginPage(WebDriver driver){
        super(driver);
    }

    @Override 
    public LoginPage openPage(){
        driver.navigate().to(base_url);
	    return this;
    }

    public void enterUsername(String username) {
        //a WebDriverWait is created to wait until the "user name" text box is visible before sending the keys
        //Another way to do it by using WebDriver: driver.findElement(userNamePath).sendKeys(user);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(3000));
        wait.until (ExpectedConditions.visibilityOfElementLocated(userNamePath)).sendKeys(username);
       
    }

    public void enterPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(3000));
        wait.until (ExpectedConditions.visibilityOfElementLocated(passwordPath)).sendKeys(password);
    }

    public void clearUsername() {
        
        WebElement clearUser = driver.findElement(userNamePath);
        //select all
        clearUser.sendKeys(Keys.CONTROL + "a"); 
        //delete
        clearUser.sendKeys(Keys.DELETE);       
    }

    public void clearPassword() {
        WebElement clearPass = driver.findElement(passwordPath);
        clearPass.sendKeys(Keys.CONTROL + "a"); 
        clearPass.sendKeys(Keys.DELETE);  
    }

    public void clickLogin() {
        WebDriverWait clickLoginButton = new WebDriverWait(driver, Duration.ofSeconds(3));
        clickLoginButton.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        //return new MainPage(driver);
    }
    
      public String getError() {
        return driver.findElement(errorMessage).getText();
    }
}
