import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;

public class VinothDemoSite {

    public static void main(String[] args) throws InterruptedException {

//        System.setProperty("webdriver.chrome.driver", "/path/to/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://vinothqaacademy.com/demo-site-sit/");

        // 1. First Name
        driver.findElement(By.name("vfb-5")).sendKeys("John");

        // 2. Last Name
        driver.findElement(By.name("vfb-7")).sendKeys("Doe");

        // 3. Gender (Radio buttons)
        driver.findElement(By.name("vfb-31")).click();

        // 4. Course Interested (select multiple)
//    driver.findElement(By.id("vfb-20-2")).click();

//        WebElement course2 = driver.findElement(By.id("vfb-20-3"));
//
//
//        course2.click();
        // 5. Address
        driver.findElement(By.id("vfb-13-address")).sendKeys("123 Main St, Apt 4");

        // 6. City
        driver.findElement(By.id("vfb-13-address-2")).sendKeys("Chennai");

        // 7. State / Province
        driver.findElement(By.id("vfb-13-state")).sendKeys("Tamil Nadu");

        // 8. Postal / Zip Code
        driver.findElement(By.id("vfb-13-zip")).sendKeys("600001");

        // 9. Country selection
//        WebElement country = driver.findElement(By.xpath("country"));
//        Select selectCountry = new Select(country);
//        selectCountry.selectByVisibleText("India");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.xpath("//*[@id=\"item-vfb-13\"]/div/span[7]/span/span[1]/span")).click();
//        driver.findElement(By.xpath("//li[contains(@class,'select2-results__option select2-results__option--selectable select2-results__option--highlighted')]")).click();
//        driver.findElement(By.id("select2-vfb-13-country-result-dsas-India")).click();
        driver.findElement(By.xpath("//input[@aria-controls = 'select2-vfb-13-country-results']")).sendKeys("Afghanistan");
        System.out.println(driver.findElement(By.id("select2-vfb-13-country-result-wryj-Afghanistan")).isDisplayed());
        System.out.println(driver.findElement(By.id("select2-vfb-13-country-result-wryj-Afghanistan")).isEnabled());
        System.out.println(driver.findElement(By.id("select2-vfb-13-country-result-wryj-Afghanistan")).isSelected());

//        driver.findElement(By.id("select2-vfb-13-country-result-wryj-Afghanistan")).click();


        // 10. Email
        driver.findElement(By.name("email")).sendKeys("john.doe@example.com");

        // 11. Demo Date
        driver.findElement(By.name("demo_date")).sendKeys("07/25/2026");

        // 12. Convenient Time
        WebElement hour = driver.findElement(By.name("hour"));
        Select selectHour = new Select(hour);
        selectHour.selectByValue("10");  // e.g., 10

        WebElement minute = driver.findElement(By.name("minute"));
        Select selectMinute = new Select(minute);
        selectMinute.selectByValue("30"); // e.g., 30

        // 13. Mobile Number
        driver.findElement(By.name("mobile")).sendKeys("9876543210");

        // 14. Enter your query
        driver.findElement(By.name("query")).sendKeys("Please contact me for demo.");

        // OPTIONAL: Captcha – you usually cannot auto-fill real captcha
        driver.findElement(By.name("captcha")).sendKeys("33"); // Example placeholder 1

        // 15. Submit button
        driver.findElement(By.xpath("//button[@type='submit' or contains(text(),'Submit')]")).click();

        Thread.sleep(2000);

        driver.quit();
    }
}
