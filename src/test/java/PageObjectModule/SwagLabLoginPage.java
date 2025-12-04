package PageObjectModule;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SwagLabLoginPage
{
   @FindBy(xpath = "//input[@id='user-name']")
   private WebElement userName ;

   @FindBy(xpath ="//input[@id='password']" )
   private WebElement password;

   @FindBy (xpath = "//input[@id='login-button']")
   private WebElement login;

   public SwagLabLoginPage(WebDriver driver)
   {
       PageFactory.initElements( driver ,this);
   }


   public void setUserName(String standard_user)
   {
     userName.sendKeys(standard_user);
   }
   public void setPassword(String secret_sauce)
   {
       password.sendKeys(secret_sauce);
   }
   public void setLogin()
   {
       login.sendKeys();
   }
}
