package com.miranda;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public abstract class BasePage {
    
    protected WebDriver driver;
    public final String base_url = "https://www.saucedemo.com/";
    public final String main_url = "https://www.saucedemo.com/inventory.html";
    public abstract BasePage openPage();

    //protected final By userNamePath = By.xpath("//input[@id='user-name']");
    //protected final By passwordPath = By.xpath("//input[@id='password']");
    //protected final String loginButton = "//input[@data-test='login-button']";
    //protected final By errorMessage = By.xpath("//h3[@data-test='error']");

    protected final By userNamePath = By.cssSelector("#user-name");
    protected final By passwordPath = By.cssSelector("#password");
    protected final By loginButton = By.cssSelector("[data-test='login-button']");
    protected final By errorMessage = By.cssSelector("[data-test='error']");
    protected final By dashboardMessage = By.cssSelector("#header_container .app_logo");

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }
}
