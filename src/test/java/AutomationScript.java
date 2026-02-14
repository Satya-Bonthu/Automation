import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;


    public class AutomationScript {
        WebDriver driver;

        @BeforeTest
            public void LaunchBrowser(){
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://qavbox.github.io/demo/signup/");

    }
        @Test
        public void fillForm() throws InterruptedException {

            // 1. Enter Full Name

            driver.findElement(By.id("username")).sendKeys("John Doe");


            // 2. Enter Email

            driver.findElement(By.id("email")).sendKeys("john.doe@example.com");


            // 3. Enter Telephone

            driver.findElement(By.id("tel")).sendKeys("9234567890");


            // 4. Upload profile file

            WebElement upload = driver.findElement(By.name("datafile"));
            upload.sendKeys("C:\\Users\\satya.bonthu\\Downloads\\JAN-PHN BILL.pdf");


            // 5. Select Gender from dropdown

            Select gender = new Select(driver.findElement(By.name("sgender")));

            gender.selectByVisibleText("Male");


            // 6. Select Years of Experience

            WebElement experience = driver.findElement(By.xpath("//label[contains(text(),'Years of Experience')]/following::input[@value='three']"));
            experience.click();


            // 7. Select some Skills (checkbox)

            driver.findElement(By.xpath("//input[@value='automationtesting']")).click();
            driver.findElement(By.xpath("//input[@value='testng']")).click();


            // 8. Select Automation Tools


            Select tools = new Select(driver.findElement(By.id("tools")));
            tools.selectByVisibleText("Selenium");
            tools.selectByVisibleText("Jenkins");


            // 9. Submit

            driver.findElement(By.xpath("//input[@type='submit']")).click();


        }


        @AfterTest     // Close

        public void Close()  {

            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
            wait.until(ExpectedConditions.alertIsPresent());
            String alertText= driver.switchTo().alert().getText();
            System.out.println("\n" + alertText);
            driver.switchTo().alert().accept();

            Assert.assertTrue(alertText.contains("Registration Done!"),"Registration Unsuccessfull");

            driver.quit();

//            Actions action = new Actions(driver);
//            action.moveToElement(element).perform();
//            JavascriptExecutor js=(JavascriptExecutor) driver;
//            js.executeScript(("window.scrollBy(0,500)"));


    }
}


