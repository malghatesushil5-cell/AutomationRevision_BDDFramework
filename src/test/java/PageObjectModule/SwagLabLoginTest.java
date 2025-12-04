package PageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class SwagLabLoginTest
{
   public static void main(String []arg)
   {
       WebDriver driver = new ChromeDriver();
       driver.get("https://www.saucedemo.com/");
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

       SwagLabLoginPage login = new SwagLabLoginPage(driver);
       login.setUserName("standard_user");
       login.setPassword("secret_sauce");
       login.setLogin();

       SwagLabHomePage getLogo = new SwagLabHomePage(driver);
       String actLogo = getLogo.setLogoText();
       String expLogo ="Swag Labs";
       if(actLogo.equalsIgnoreCase(expLogo))
       {
           System.out.println("TC Pass");

       }
       else
       {
           System.out.println("TC Fail");
       }
       driver.close();
   }


}
