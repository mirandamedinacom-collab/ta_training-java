package com.miranda;

import org.openqa.selenium.WebDriver;

public class Main {
    public static void main(String[] args) {

        WebDriver driver = Driver.getDriver();
        LoginPage login = new LoginPage(driver);
        login.openPage();
        login.enterUsername("standard_user");
        login.enterPassword("secret_sauce");
        login.clearUsername(); 
        login.clearPassword();
        login.clickLogin();
        System.out.println(login.getError());
        

        try {
            Thread.sleep(3000); // 3 segundos
        } 
        catch (InterruptedException e) {
             e.printStackTrace();
         }
        
        Driver.closeDriver();
    }
    
}
