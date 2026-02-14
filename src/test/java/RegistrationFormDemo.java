//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class RegistrationFormDemo {
//
//    public static void main(String[] args) throws InterruptedException {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//
//        // Open Demo Application
//        driver.get("https://demoqa.com/automation-practice-form");
//
//        // First Name
//        driver.findElement(By.xpath("//input[@id='firstName']"))
//                .sendKeys("Satya");
//
//        // Last Name
//        driver.findElement(By.xpath("//input[@id='lastName']"))
//                .sendKeys("Bonthu");
//
//        // Email
//        driver.findElement(By.xpath("//input[@id='userEmail']"))
//                .sendKeys("satya@test.com");
//
//        // Gender (Male)
//        driver.findElement(By.xpath("//label[text()='Male']")).click();
//
//        // Mobile Number
//        driver.findElement(By.xpath("//input[@id='userNumber']"))
//                .sendKeys("9876543210");
//
//        // Date of Birth Click
//        driver.findElement(By.xpath("//input[@id='dateOfBirthInput']"))
//                .click();
//        Thread.sleep(2000);
//
//        // Select Year
//        driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"))
//                .sendKeys("1998");
//
//        // Select Month
//        driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"))
//                .sendKeys("May");
//
//        // Select Date
//        driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day--015')]"))
//                .click();
//
//        // Subjects
//        driver.findElement(By.xpath("//input[@id='subjectsInput']"))
//                .sendKeys("Maths");
//
//        // Hobbies
//        driver.findElement(By.xpath("//label[text()='Sports']"))
//                .click();
//
//        // Address
//        driver.findElement(By.xpath("//textarea[@id='currentAddress']"))
//                .sendKeys("Hyderabad, India");
//
//        // Submit Button
//        driver.findElement(By.xpath("//button[@id='submit']"))
//                .click();
//
//        Thread.sleep(3000);
//        driver.quit();
//    }
//}
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegistrationFormDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open Demo Application
        driver.get("https://demoqa.com/automation-practice-form");

        // First Name
        driver.findElement(By.xpath("//input[@id='firstName']"))
                .sendKeys("Satya");

        // Last Name
        driver.findElement(By.xpath("//input[@id='lastName']"))
                .sendKeys("Bonthu");

        // Email
        driver.findElement(By.xpath("//input[@id='userEmail']"))
                .sendKeys("satya@test.com");

        // Gender (Male)
        driver.findElement(By.className("custom-control-label")).click();

        // Mobile Number
        driver.findElement(By.xpath("//input[@id='userNumber']"))
                .sendKeys("9876543210");

        // Date of Birth Click
        driver.findElement(By.xpath("//input[@id='dateOfBirthInput']"))
                .click();
        Thread.sleep(2000);

        // Select Year
        driver.findElement(By.xpath("//select[@class='react-datepicker__year-select']"))
                .sendKeys("1998");

        // Select Month
        driver.findElement(By.xpath("//select[@class='react-datepicker__month-select']"))
                .sendKeys("May");

        // Select Date
        driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day--015')]"))
                .click();

        // Subjects
        driver.findElement(By.xpath("//input[@id='subjectsInput']"))
                .sendKeys("Maths");

        // Hobbies
        driver.findElement(By.xpath("//label[text()='Sports']"))
                .click();

        // Address
        driver.findElement(By.xpath("//textarea[@id='currentAddress']"))
                .sendKeys("Hyderabad, India");

        // Submit Button
        driver.findElement(By.xpath("//button[@id='submit']"))
                .click();

        Thread.sleep(3000);
        driver.quit();
    }
}


