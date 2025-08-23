package HW_QA48;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class demowebshop {
    WebDriver driver;

   @BeforeMethod
    public void setUp(){
       driver = new ChromeDriver();
       driver.get("https://demowebshop.tricentis.com");
   }


   @Test
    public void OpenShop(){
       System.out.println("Successfully opened :)");
   }
}
