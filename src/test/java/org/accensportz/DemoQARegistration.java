package org.accensportz;//import java.time.Duration;
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.*;
//
//public class DemoQARegistration {
//
//    public static void main(String[] args) {
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//        // Navigate to website
//        driver.get("https://demoqa.com/automation-practice-form");
//
//        // First Name
//        driver.findElement(By.id("firstName")).sendKeys("Satya");
//
//        // Last Name
//        driver.findElement(By.id("lastName")).sendKeys("Bonthu");
//
//        // Email
//        driver.findElement(By.id("userEmail")).sendKeys("satya@test.com");
//
//        // Gender
//        driver.findElement(By.xpath("//label[text()='Male']")).click();
//
//        // Mobile Number
//        driver.findElement(By.id("userNumber")).sendKeys("9876543210");
//
//        // Date of Birth
//        driver.findElement(By.id("dateOfBirthInput")).click();
//        driver.findElement(By.xpath("//div[contains(@class,'react-datepicker__day--015')]")).click();
//
//        // Subjects
//        driver.findElement(By.id("subjectsInput")).sendKeys("Maths");
//        driver.findElement(By.id("subjectsInput")).sendKeys(Keys.ENTER);
//
//        // Hobbies checkbox
//        driver.findElement(By.xpath("//label[text()='Sports']")).click();
//
//        // Upload Photo
//        driver.findElement(By.id("uploadPicture"))
//                .sendKeys("C:\\Users\\Public\\Pictures\\Sample Pictures\\Desert.jpg");
//
//        // Address
//        driver.findElement(By.id("currentAddress"))
//                .sendKeys("Hyderabad, India");
//
//        // State
//        driver.findElement(By.id("state")).click();
//        driver.findElement(By.xpath("//div[text()='NCR']")).click();
//
//        // City
//        driver.findElement(By.id("city")).click();
//        driver.findElement(By.xpath("//div[text()='Delhi']")).click();
//
//        // Submit
//        WebElement submitBtn = driver.findElement(By.id("submit"));
//        ((JavascriptExecutor)driver)
//                .executeScript("arguments[0].click();", submitBtn);
//
//        // Validation
//        String successText =
//                driver.findElement(By.id("example-modal-sizes-title-lg")).getText();
//
//        if(successText.contains("Thanks for submitting")) {
//            System.out.println("✅ Form submitted successfully");
//        } else {
//            System.out.println("❌ Submission failed");
//        }
//
//        driver.quit();
//    }
//}

//import java.io.File;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import org.testng.annotations.Test;

import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoQARegistration {

    WebDriver driver = null;
    WebDriverWait wait = null;
    @Test
    public void f() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/webelements/form");
    }

    @Test
    public void testRegistrationForm() {
        WebElement firstName = driver.findElement(By.id("firstname"));
        firstName.sendKeys("John");

        WebElement lastName = driver.findElement(By.id("mat-input-1"));
        lastName.sendKeys("Doe");

        WebElement date = driver.findElement(By.id("Date"));
        date.sendKeys("2/11/24");

        WebElement phone = driver.findElement(By.id("phonenumber"));
        phone.sendKeys("1234567890");

        WebElement email = driver.findElement(By.id("mat-input-4"));
        email.sendKeys("john.doe@example.com");

        WebElement maleRadioButton = driver.findElement(By.id("mat-radio-2"));
        WebElement femaleRadioButton = driver.findElement(By.id("mat-radio-3"));

        maleRadioButton.click();

        WebElement ageDropdown = driver.findElement(By.id("mat-select-0"));
        ageDropdown.click();

        WebElement ageOption = driver.findElement(By.id("one"));
        ageOption.click();

        WebElement heightSlider = driver.findElement(By.xpath("//input[@type='range']"));
        Actions actions = new Actions(driver);
        actions.clickAndHold(heightSlider).moveByOffset(25, 6).release().perform();

        WebElement sportsDropdown = driver.findElement(By.id("multisport"));
        sportsDropdown.click();

        WebElement sportsOption = driver.findElement(By.id("mat-option-4"));
        sportsOption.click();

        WebElement outsideElement = driver.findElement(By.className("cdk-overlay-container"));
        outsideElement.click();

        WebElement uploadField = driver.findElement(By.className("fileupload"));
        File fileToUpload = new File("C:\\Users\\satya.bonthu\\Downloads\\JAN-PHN BILL.pdf");
        uploadField.sendKeys(fileToUpload.getAbsolutePath());

        WebElement address = driver.findElement(By.id("mat-input-5"));
        address.sendKeys("123 Street, City, Country");

        WebElement zipcode = driver.findElement(By.id("mat-input-6"));
        zipcode.sendKeys("123456");

        WebElement termsCheckbox = driver.findElement(By.id("//input[@type='checkbox']"));
        termsCheckbox.click();

        WebElement submitButton = driver.findElement(By.name("submitbutton"));
        submitButton.click();

        WebElement successMessage = driver.findElement(By.id("popup"));
        Assert.assertTrue(successMessage.isDisplayed(), "Registration successful message is not displayed");

    }

}
