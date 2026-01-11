package login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeFacebook {
    static void main()
    {
        WebDriver driver= new EdgeDriver();
        driver.get("https://www.facebook.com");


        driver.close();
    }
}
