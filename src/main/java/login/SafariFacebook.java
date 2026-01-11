package login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

public class SafariFacebook {
    static void main()
    {
        WebDriver driver= new SafariDriver();
        driver.get("https://www.facebook.com");


        driver.close();
    }
}
