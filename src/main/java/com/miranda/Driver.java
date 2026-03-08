package com.miranda;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Driver {

    private static WebDriver driver;


    public static WebDriver getDriver(){
        
        if (null == driver){
            String browser = System.getProperty("browser","chrome");
            switch (browser.toLowerCase()){

                case "firefox": {
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    //add a break so it does not execute chrome
                    break;
                }

                default: {
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    break;
                }
            }
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static void closeDriver(){
        if(driver !=null){
            driver.quit();
            driver = null;
        }
    }


    
}
