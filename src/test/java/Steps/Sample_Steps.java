package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Sample_Steps {

    @Given("user is on login page")
    public void user_is_on_login_page()
    {
System.out.println("login page");
    }

    @When("user enter  valid user name")
    public void user_enter_valid_user_name()
    {
System.out.println("user name");
    }

    @When("user enter  valid password")
    public void user_enter_valid_password()
    {
System.out.println("password");
    }

    @When("user click on login button")
    public void user_click_on_login_button()
    {
System.out.println("click login ");
    }

    @Then("home should be visible")
    public void home_should_be_visible()
    {
System.out.println("home visible");
    }
    @When("user enter  invalid user name")
    public void user_enter_invalid_user_name()
    {
        System.out.println("invalid name");
    }
    @When("user enter  invalid password")
    public void user_enter_invalid_password()
    {
        System.out.println("invalid passward");
    }
    @Then("home should not be visible")
    public void home_should_not_be_visible()
    {
       System.out.println("not show home page");
    }


}
