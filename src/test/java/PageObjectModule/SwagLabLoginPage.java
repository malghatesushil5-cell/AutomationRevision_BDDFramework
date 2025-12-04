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


   public void setUserName(String un)
   {
     userName.sendKeys(un);
   }
   public void setPassword(String psw)
   {
       password.sendKeys(psw);
   }
   public void setLogin()
   {
       login.click();
   }
}
