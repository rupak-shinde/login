package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.sql.Driver;
import java.util.Scanner;

public class FbLoginUser {
    static void main() throws InterruptedException {
//        Scanner scanner =new Scanner(System.in);
//        System.out.println("Please Enter Usename or mobile number");
//        String un = scanner.next();
//        System.out.println("Please Enter password");
//        String pw = scanner.next();
//
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.facebook.com/");
//
//        driver.findElement(By.id("email")).sendKeys(un);
//        Thread.sleep(2000);
//        driver.findElement(By.name("pass")).sendKeys(pw);
//        Thread.sleep(2000);
//        driver.findElement(By.name("login")).click();
//        Thread.sleep(5000);
//        driver.close();

        WebDriver driver = new ChromeDriver();
        driver.get("https://fast.com/");

        driver.findElement(By.id("speed-value")).getText();
        Thread.sleep(10000);
        System.out.println(driver.findElement(By.id("speed-value")).getText());
        driver.close();
    }
}
