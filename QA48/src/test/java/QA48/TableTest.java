package QA48;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class TableTest {
    WebDriver driver;
    @BeforeMethod
    public void SetUp(){
        driver = new ChromeDriver();
        driver.get("https://www.w3schools.com/css/css_table.asp");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    @AfterMethod
    public void tearDown(){
        driver.quit();
    }

    @Test
    public void findElementInTableWithCssTest(){
//        print number of rows
        List<WebElement> tr = driver.findElements(By.cssSelector("tr"));
        System.out.println(tr.size());
        for (WebElement element:tr){
            System.out.println(element.getText());

        }


    }
}
