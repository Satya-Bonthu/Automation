import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.IExpectedExceptionsHolder;

import java.time.Duration;

public class Facebook {

    public static void main(String[] args) {
        WebDriver driver= new ChromeDriver();

        driver.get("https://www.facebook.com/r.php?entry_point=login");
        driver.manage().window().maximize();
        driver.findElement(By.name("firstname")).sendKeys("Pawan");
        driver.findElement(By.name("lastname")).sendKeys("Kalyan");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Select day= new Select(driver.findElement(By.id("day")));           //select day dropdown using select method
        day.selectByVisibleText("7");

//        driver.findElement(By.id("month")).click();
//        driver.findElement(By.xpath("//*[@id=\"month\"]/option[@value = '3']")).click();          //select month using click method only
        Select month= new Select(driver.findElement(By.id("month")));
        month.selectByValue("3");

        Select year= new Select(driver.findElement(By.id("year")));
        year.selectByValue("2005");

         driver.findElement(By.xpath("//input[@value='-1']")).click();

         wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("preferred_pronoun")));

        Select pronoun= new Select(driver.findElement(By.id("preferred_pronoun")));           //select day dropdown using select method
        pronoun.selectByValue("1");

        driver.findElement(By.name("reg_email__")).sendKeys("9989787676");
        driver.findElement(By.id("password_step_input")).sendKeys("Gjdgsugs@123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();









    }
}
