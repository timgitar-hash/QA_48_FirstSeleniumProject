package com.telran.qa48;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstSeleniumTest {

    WebDriver driver;
    //before method -set up
    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
//        maximize browser window
        driver.manage().window().maximize();
        driver.get("https://www.tel-ran.com");
//        wait for all elements on  the site to load before test starting
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//
        driver.navigate().to("https://www.google.com");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();


    }
    @Test
    public void openGoogle(){
        System.out.println("Opened");
    }

    //test

    //after - tearDown

    @AfterMethod(enabled = true)
    public void tearDown(){
//        driver.quit(); all tabs and browser
        driver.close();
    }
}
