import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegistrationForm {

    WebDriver driver = null;
    WebDriverWait wait = null;
    @Test
    public void f() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/webelements/form");
    }

    @Test
    public void testRegistrationForm() throws InterruptedException {

//        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofMinutes(100));
//        WebElement firstName = driver.findElement(By.id("firstname"));
//        firstName.sendKeys("John");
//
//        WebElement lastName = driver.findElement(By.id("mat-input-1"));
//        lastName.sendKeys("Dob");
//
//        WebElement date = driver.findElement(By.id("Date"));
//        date.sendKeys("2/11/24");
//
//        WebElement phone = driver.findElement(By.id("phonenumber"));
//        phone.sendKeys("1234567890");
//
//        WebElement email = driver.findElement(By.id("mat-input-4"));
//        email.sendKeys("john.doe@example.com");
//
//        WebElement maleRadioButton = driver.findElement(By.id("mat-radio-2"));
//        WebElement femaleRadioButton = driver.findElement(By.id("mat-radio-3"));
//
//        maleRadioButton.click();
//
//        WebElement ageDropdown = driver.findElement(By.id("mat-select-0"));
//        ageDropdown.click();
//
//        WebElement ageOption = driver.findElement(By.id("one"));
//        ageOption.click();
//
//        WebElement heightSlider = driver.findElement(By.xpath("//input[@type='range']"));
//        Actions actions = new Actions(driver);
//        actions.clickAndHold(heightSlider).moveByOffset(25, 6).release().perform();
//
////        WebElement sportsDropdown = driver.findElement(By.id("multisport"));
////        sportsDropdown.click();
////
////        WebElement sportsOption = driver.findElement(By.xpath("//mat-option[@id='mat-option-5']"));
////        sportsOption.click();
//
//
////        WebElement outsideElement = driver.findElement(By.id("mat-select-value-3"));
////        outsideElement.click();
//
//        WebElement uploadField = driver.findElement(By.className("fileupload"));
//        File fileToUpload = new File("C:\\Users\\satya.bonthu\\Downloads\\JAN-PHN BILL.pdf");
//        uploadField.sendKeys(fileToUpload.getAbsolutePath());
//
//        WebElement address = driver.findElement(By.id("mat-input-5"));
//        address.sendKeys("123 Street, City, Country");
//
//        WebElement zipcode = driver.findElement(By.id("mat-input-6"));
//        zipcode.sendKeys("123456");
//
//        WebElement termsCheckbox = driver.findElement(By.cssSelector("label[for='mat-mdc-checkbox-1-input']"));
//        ((JavascriptExecutor)driver).executeScript("arguments[0].click();",termsCheckbox);
////        termsCheckbox.click();
//
////        WebElement submitButton = driver.findElement(By.xpath("//button[text()='SUBMIT']"));
////        submitButton.click();
//
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@value='SUBMIT']")));
//        System.out.println(driver.findElement(By.xpath("//button[@value='SUBMIT']")).isEnabled());
//       WebElement submitButton= driver.findElement(By.xpath("//button[@value='SUBMIT']"));
//       submitButton.click();
//
//
//        WebElement successMessage = driver.findElement(By.id("popup"));
//        Assert.assertTrue(successMessage.isDisplayed(), "Registration successful message is not displayed");
//
        driver.get("https://lkmdemoaut.accenture.com/AccenSportz/#/webelements/form");

        Assert.assertEquals(driver.getTitle(),"accenSportz");

        driver.findElement(By.id("firstname")).sendKeys("Divya");

        driver.findElement(By.id("mat-input-1")).sendKeys("G");

        driver.findElement(By.id("Date")).sendKeys("10-11-2002");

        driver.findElement(By.id("phonenumber")).sendKeys("7867876787");

        driver.findElement(By.id("mat-input-4")).sendKeys("something@gmail.com");

        driver.findElement(By.xpath("//*[@id=\"mat-radio-3\"]/div/label")).click();

        driver.findElement(By.xpath("/html/body/app-root/app-main/app-form/div/form/mat-form-field[6]/div[1]/div/div[2]/mat-select/div/div[2]")).click();

        driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/mat-option[2]/span")).click();

        driver.findElement(By.xpath("/html/body/app-root/app-main/app-form/div/form/mat-slider/input")).click();

        driver.findElement(By.xpath("//*[@id=\"multisport\"]/div/div[2]")).click();

        driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/mat-option[1]/span")).click();

        driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/mat-option[4]/span")).click();

        driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/mat-option[5]/span")).click();

        WebElement file= driver.findElement(By.xpath("/html/body/app-root/app-main/app-form/div/form/input"));

        Actions actions = new Actions(driver);

        actions.doubleClick(file).perform();

        file.sendKeys("C:\\Users\\satya.bonthu\\Downloads\\JAN-PHN BILL.pdf");

        driver.findElement(By.name("address")).sendKeys("Begue layout");

        driver.findElement(By.xpath("/html/body/app-root/app-main/app-form/div/form/mat-form-field[9]/div[1]/div/div[2]/input")).sendKeys("656765");

        driver.findElement(By.className("mdc-checkbox")).click();

        driver.findElement(By.name("submitbutton")).click();
        Thread.sleep(3000);

//        WebElement successMessage = driver.findElement(By.id("popup"));
//
//        Assert.assertTrue(successMessage.isDisplayed(), "Registration successful message is not displayed");

    }

}