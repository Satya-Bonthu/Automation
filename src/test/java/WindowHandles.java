import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.Set;


public class WindowHandles {

    public static void main(String[] args) throws Exception {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofMinutes(5));
        String parent = driver.getWindowHandle();
        System.out.println("Parent Window: " + parent);
        driver.manage().window().maximize();


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("newWindowBtn")));
        driver.findElement(By.id("name")).sendKeys("Jithendra");

        driver.findElement(By.id("newWindowBtn")).click();
        System.out.println("Parent window text: " + driver.getTitle());

        Set<String> windowHandlers = driver.getWindowHandles();
        for (String w : windowHandlers){
            System.out.println(w);
            if(!w.equals(parent)){
                driver.switchTo().window(w);
                driver.manage().window().maximize();
                System.out.println("Child Window Text: " + driver.getTitle());
                driver.findElement(By.id("firstName")).sendKeys("HEllo ");
                Thread.sleep(3000);
                driver.close();
            }
        }
        driver.switchTo().window(parent);
        driver.findElement(By.id("name")).clear();
        driver.findElement(By.id("name")).sendKeys("Satya Srilakshmi");

        //XPath Practice - H Y R Tutorials
        //Basic Controls - H Y R Tutorials
//        driver.findElement(By.xpath("//button[@id='newWindowsBtn']")).click();
//        Set <String> allWindows= driver.getWindowHandles();
//
//        for(String win : allWindows){
//            if(!win.equals(parent)){
//                driver.switchTo().window(win);
//                if (driver.getTitle().equals("XPath Practice - H Y R Tutorials")){
//                    driver.manage().window().maximize();
//                    driver.findElement(By.xpath("//div[@class= 'container']/child::input[1]")).sendKeys("Hello Iam Human");
//                    Thread.sleep(5000);
//                    driver.close();
//                }
//                else{
//                    driver.manage().window().maximize();
//                    driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("hiiiiiiii");
//                    Thread.sleep(5000);
//                    driver.close();
//                }
//            }
//        }
//        driver.switchTo().window(parent);
//        Thread.sleep(1000);
//        Assert.assertTrue(true, "success");
//        driver.quit();
    }

}
