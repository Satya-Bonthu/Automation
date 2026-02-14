import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class TestAutomationPractice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver= new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));

        System.out.println("text: "+driver.findElement(By.className("title")).getText());
        System.out.println("text: "+driver.findElement(By.xpath("//p[@class='description']/span")).getText());   //getText()

        driver.findElement(By.id("name")).sendKeys("Prachi");
        Thread.sleep(2000);
        driver.findElement(By.id("email")).sendKeys("Prachi@123");
        driver.findElement(By.id("phone")).sendKeys("6147284760");
        driver.findElement(By.id("textarea")).sendKeys("Hello Good Morning");
        driver.findElement(By.id("female")).click();
        WebElement checkbox= driver.findElement(By.xpath("//input[@id='monday']"));
        checkbox.click();
        System.out.println("Monday:"+ checkbox.getAttribute("type"));                         //getAttribute
        driver.findElement(By.xpath("//input[@id='thursday']")).click();
        Select Countries =new Select(driver.findElement(By.id("country")));                //select the dropdowns
        Countries.selectByValue("australia");
        Select colors=new Select(driver.findElement(By.id("colors")));
        colors.selectByValue("green");
        Select list=new Select(driver.findElement(By.id("animals")));
        list.selectByValue("dog");
       WebElement file= driver.findElement(By.id("singleFileInput"));
       file.sendKeys("C:\\Users\\satya.bonthu\\Downloads\\JAN-PHN BILL.pdf");
       driver.findElement(By.linkText("Home")).click();





    }
}
