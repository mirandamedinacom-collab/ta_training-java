package com.miranda;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.MatcherAssert.assertThat;

public class TestExercise {

    WebDriver driver;
    LoginPage login;
    MainPage mainPage;



    @BeforeMethod
    public void setup(){
        driver = Driver.getDriver();
        login = new LoginPage(driver);
        login.openPage();
    }

    @Test (dataProvider = "loginData", dataProviderClass = Data.class )
    public void verifyUserNameError(String username, String password){
        login.enterUsername(username);
        login.enterPassword(password);
        login.clearUsername();
        login.clearPassword();
        login.clickLogin();
        String errorMessage = login.getError();
        assertThat(errorMessage, is("Epic sadface: Username is required"));
        //Assert.assertEquals(errorMessage, "Epic sadface: Username is required");
    
    }

    @Test (dataProvider = "loginData", dataProviderClass = Data.class)
    public void verifyPasswordError(String username, String password){
        login.enterUsername(username);
        login.enterPassword(password);
        login.clearPassword();
        login.clickLogin();
        String errorMessage = login.getError();
        assertThat(errorMessage, is ("Epic sadface: Password is required"));
        //Assert.assertEquals(errorMessage, "Epic sadface: Password is required");

    }

    @Test (dataProvider = "loginData", dataProviderClass = Data.class)
    public void loginSuccess(String username, String password){
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();
        MainPage mainPage = new MainPage(driver);
        String dashboardMessage = mainPage.getDashboardInfo();
        assertThat(dashboardMessage,is("Swag Labs"));
        //Assert.assertEquals(dashboardMessage, "Swag Labs");
    }


    @AfterMethod
    public void close(){
        Driver.closeDriver();
    }


    
}
