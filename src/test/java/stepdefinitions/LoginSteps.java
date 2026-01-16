package stepdefinitions;

import com.pages.LoginPage;
import com.qa.driverfactory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.extern.slf4j.Slf4j;
import org.junit.Assert;


@Slf4j
public class LoginSteps {
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    private String pageTitle;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        DriverFactory.getDriver().get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        Assert.assertTrue(loginPage.isPasswordLinkAvailable());
    }

    @When("user gets the title of the page")
    public void user_gets_the_title_of_the_page() {
        pageTitle = loginPage.getPageTitle();
        System.out.println("Page Title is :" + pageTitle);
    }

    @Then("page title should be {string}")
    public void page_title_should_be(String expectedPageTitle) {
        Assert.assertEquals("Page title is not as expected : " + pageTitle, pageTitle, expectedPageTitle);
    }

    @Then("forgot your password link should be displayed")
    public void forgot_your_password_link_should_be_displayed() {
        Assert.assertTrue(loginPage.isPasswordLinkAvailable());
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {
       loginPage.enterUsername(username);
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("user clicks on Login button")
    public void user_clicks_on_login_button() {
       loginPage.clickLogin();
    }

    @Then("user gets the title of the home page")
    public void user_gets_the_title_of_the_home_page() {
        pageTitle = loginPage.getPageTitle();
        System.out.println("Page Title is :" + pageTitle);
    }
}
