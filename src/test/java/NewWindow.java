import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class NewWindow {
    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://vinothqaacademy.com/multiple-windows/");
//        driver.manage().window().maximize();
//        String Super= driver.getWindowHandle();
//        System.out.println("Parent address:"+Super);
//        driver.findElement(By.name("145newbrowsertab234")).click();
//        Set<String>window=driver.getWindowHandles();
//        for (String sub:window){
//            if(!sub.equals(Super)){
//                driver.switchTo().window(sub);
//                driver.findElement(By.id("nameInput")).sendKeys("Satya");
//                Thread.sleep(5000);
//                driver.close();
//            }
//
//        }
//
//        driver.switchTo().window(Super);
//        driver.findElement(By.name("newbrowserwindow123")).click();


        WebDriver driver=new ChromeDriver();
        driver.get("https://vinothqaacademy.com/multiple-windows/");
        driver.manage().window().maximize();
        String Parent= driver.getWindowHandle();
        System.out.println("Parent:"+Parent);
        driver.findElement(By.name("145newbrowsertab234")).click();
        Set<String>w=driver.getWindowHandles();
        for (String Child:w){
            if(!Child.equals(Parent));
            driver.switchTo().window(Child);
            System.out.println("Child:"+Child);
            driver.findElement(By.xpath("//*[@id=\"nameInput\"]")).sendKeys("Satyaaa");
            Thread.sleep(2000);




        }

    }
}