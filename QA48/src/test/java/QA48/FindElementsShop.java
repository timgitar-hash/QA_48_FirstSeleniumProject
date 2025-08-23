package QA48;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FindElementsShop {
    WebDriver driver;


    @BeforeMethod
    public void SetUp(){
        driver = new ChromeDriver();
        driver.get("https://demowebshop.tricentis.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void FindElByCssSelector(){
//        id
        driver.findElement(By.cssSelector("#bar-notification"));
//        class
        driver.findElement(By.cssSelector(".search-box"));
//        tag
        driver.findElement(By.cssSelector("ul"));
//        att - value
        driver.findElement(By.cssSelector("[id='bar-notification']"));


    }

    @Test
    public void FindElByXpath(){
        driver.findElement(By.xpath("//div[@id='nivo-slider']"));
        driver.findElement(By.xpath("//h3[text()='Customer service']"));
        driver.findElement(By.xpath("//h3/parent::*"));

    }
}
