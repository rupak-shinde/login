package login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirefoxFacebook {
    static void main()
    {
        WebDriver driver= new FirefoxDriver();
        driver.get("https://www.facebook.com");


        driver.close();
    }
}
