package login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Wait;

public interface ChromeFacebook
{
    static void main()
    {
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.facebook.com");


        driver.close();
    }


}
