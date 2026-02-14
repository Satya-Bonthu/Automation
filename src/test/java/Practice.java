import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class Practice {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://vinothqaacademy.com/multiple-windows/");
        driver.manage().window().maximize();
        String Parent= driver.getWindowHandle();
        System.out.println(Parent);
        driver.findElement(By.name("newbrowserwindow123")).click();
        Set<String>allWindows= driver.getWindowHandles();
        for (String win:allWindows){
            if (!win.equals(Parent)){
                driver.switchTo().window(win);
                System.out.println(win);
                driver.manage().window().maximize();
                driver.findElement(By.id("nameInput")).sendKeys("Pikachu");
                Thread.sleep(5000);
                driver.close();

            }

        }
        driver.switchTo().window(Parent);
        driver.findElement(By.name("123newmessagewindow321")).click();
        Set<String>allWindow=driver.getWindowHandles();
        for (String win1:allWindow){
            if (!win1.equals(Parent)){
                driver.switchTo().window(win1);
                System.out.println(win1); driver.manage().window().maximize();
                String title= driver.getTitle();

            }
        }
driver.quit();
        
    }
}
