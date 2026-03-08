package com.miranda;

import org.openqa.selenium.WebDriver;

public class MainPage extends BasePage{


    public MainPage(WebDriver driver){
        super(driver);
    }

    @Override
    public MainPage openPage(){
        driver.navigate().to(main_url);
        return this;
    }

    public String getDashboardInfo(){
       return driver.findElement(dashboardMessage).getText();

    }
    
}
