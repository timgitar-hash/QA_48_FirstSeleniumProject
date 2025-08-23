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

public class FindElementTests {
    WebDriver driver;


    @BeforeMethod
    public void setUp(){
        driver=new ChromeDriver();
        driver.get("https://icarro-v1.netlify.app/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
    @Test
    public void findElementByTagname(){
        WebElement h1 = driver.findElement(By.tagName("h1"));
        System.out.printf(h1.getText());
        WebElement a = driver.findElement(By.tagName("a"));
        System.out.printf(a.getText());
        List<WebElement> a1 = driver.findElements(By.tagName("a"));
        System.out.println(a1.size());

    }

    @Test
    public void findElementBySimpleLocators(){
        driver.findElement(By.id("root"));
//        by link text
        driver.findElement(By.linkText("Let car work"));
//        partialLink
        driver.findElement(By.partialLinkText("car"));

    }
@Test
    public void findElByCssSelectorTest(){
//        id->SCC(#)
    driver.findElement(By.cssSelector("#root"));

//    class name->(.)
    driver.findElement(By.cssSelector(".mobile-header"));
//    tagName==css
    driver.findElements(By.cssSelector("h1"));
//    [attr = 'value']
    driver.findElement(By.cssSelector("[href='/login']"));
//    contains->*
    driver.findElement(By.cssSelector("[href*='/let']"));
//    start ->^
    driver.findElement(By.cssSelector("[href*='/le']"));
//    end on ->$
//    tag+id
    //tag + id
    driver.findElement(By.cssSelector("div#root"));
//    tag + class
    driver.findElement(By.cssSelector("div.search-card"));

    }

    //   //*[@att='value']
    @Test
    public void findElementBypath(){
        //id->xpath
//        driver.findElement(By.cssSelector("#root"));
        driver.findElement(By.xpath("//div[@id='root']"));
        driver.findElement(By.xpath("//div[@class='mobile-header']"));
        driver.findElement(By.xpath("//h2[contains(.,'Yalla')]"));
//        contains->text
//       equal ->text
        driver.findElement(By.xpath("//h2[text()='Type your data and hit Yalla!']"));
        driver.findElement(By.xpath("//h2[.='Type your data and hit Yalla!']"));
        driver.findElement(By.xpath("//a[@class='navigation-link']/.."));
//        parent
        driver.findElement(By.xpath("//h1/parent::*"));
//        ancestors
        driver.findElement(By.xpath("//h1/ansestor::*"));



    }
}
