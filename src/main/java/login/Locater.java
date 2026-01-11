package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locater {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com");
        driver.manage().window().maximize();

        driver.findElement(By.id("email")).sendKeys("rupakshinde1998@gmail.com");
        Thread.sleep(1000);
        driver.findElement(By.name("pass")).sendKeys("Facebook@2025#");
        Thread.sleep(1000);
        driver.findElement(By.linkText("Forgotten password?")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("identify_email")).sendKeys("abc@gmail.com");
        driver.navigate().back();

        Thread.sleep(3000);

        driver.findElement(By.partialLinkText("Forgotten")).click();
        driver.navigate().back();
        Thread.sleep(3000);

        driver.findElement(By.className("_8esh")).click();
        driver.navigate().forward();
        Thread.sleep(3000);
        driver.close();
    }
}
