import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Alerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://qavbox.github.io/demo/alerts/");
        WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        //SimpleAlert-->Ok Button

        WebElement simpleAlert  = driver.findElement(By.xpath("//*[@id=\"regform\"]/div/input[1]"));
        simpleAlert.click();
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();
        Thread.sleep(2000);

        //DelayAlert-->Delay Alert

        WebElement delayAlert  = driver.findElement(By.xpath("//*[@id=\"delayalert\"]"));
        delayAlert.click();
        wait.until(dr -> dr.switchTo().alert());

        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().accept();

        // Prompt Alert--> Pass a prompt
        WebElement promptAlert = driver.findElement(By.xpath("//*[@id=\"prompt\"]"));
        promptAlert.click();
        System.out.println((driver.switchTo().alert().getText()));
        driver.switchTo().alert().sendKeys("Hello");
        driver.switchTo().alert().accept();

        //Confirm Alert -->Accept Or Dismiss

        WebElement ConfirmAlert = driver.findElement(By.xpath("//*[@id=\"confirm\"]"));
        ConfirmAlert.click();
        System.out.println(driver.switchTo().alert().getText());
        driver.switchTo().alert().dismiss();


    }
}
