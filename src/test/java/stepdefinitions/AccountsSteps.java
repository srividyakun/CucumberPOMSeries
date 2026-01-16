package stepdefinitions;

import com.pages.AccountPage;
import com.pages.LoginPage;
import com.qa.driverfactory.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Map;

public class AccountsSteps {
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
    AccountPage accountPage;

    @Given("user has already logged in to application")
    public void user_has_already_logged_in_to_application(DataTable dataTable) {
        List<Map<String, String>> credList = dataTable.asMaps();
        String userName = credList.get(0).get("username");
        String password = credList.get(0).get("password");
        DriverFactory.getDriver().get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        System.out.println("Launched URL : https://naveenautomationlabs.com/opencart/index.php?route=account/login");
        accountPage = loginPage.doLogin(userName, password);
    }

    @Given("user is on Accounts page")
    public void user_is_on_accounts_page() {
        accountPage.getAccountsPageTitle();

    }

    @Then("user gets accounts section")
    public void user_gets_accounts_section(DataTable dataTable) {
        List<String> expectedAccountSectionList = dataTable.asList();
        System.out.println("The expected List is : " + expectedAccountSectionList);
        List<String> ActualSectionList = accountPage.getAccountsSectionAsList();
        Assert.assertEquals("List has different strings", expectedAccountSectionList, ActualSectionList);
    }

    @Then("accounts section count should be {int}")
    public void accounts_section_count_should_be(Integer int1) {
        accountPage.listofItemsInAccountSection();
    }

}
