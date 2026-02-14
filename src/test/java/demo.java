import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class demo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
        // Demo practice website
            driver.get("https://demoqa.com/automation-practice-form");

        // First Name (id locator)
        driver.findElement(By.id("firstName")).sendKeys("Satya");

        // Last Name (name locator)
        driver.findElement(By.id("lastName")).sendKeys("Bonthu");

        // Email (xpath locator)
        driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("satya@test.com");

        // Gender (xpath using text)
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100000));
        System.out.println( driver.findElement(By.xpath("//div[contains(text(),'Gender')]/following::input[1]")).isEnabled());
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Gender')]/following::input[1]")));

        driver.findElement(By.xpath("//div[contains(text(),'Gender')]/following::input[1]")).click();

        // Mobile Number (id locator)
        driver.findElement(By.id("userNumber")).sendKeys("9876543210");

        // Date of Birth (xpath)
        driver.findElement(By.id("dateOfBirthInput")).click();

        // Subjects (xpath)
        driver.findElement(By.id("subjectsInput")).sendKeys("Automation");

        // Hobbies checkbox (xpath)
        driver.findElement(By.xpath("//label[text()='Sports']")).click();

        // Address (id locator)
        driver.findElement(By.id("currentAddress")).sendKeys("Hyderabad");

        // Submit button (xpath)
        driver.findElement(By.xpath("//button[@id='submit']")).click();

        // Close browser
        driver.quit();
    }
}

