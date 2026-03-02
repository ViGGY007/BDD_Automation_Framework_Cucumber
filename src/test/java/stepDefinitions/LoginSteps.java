package stepDefinitions;

import bdd.pages.InventoryPage;
import bdd.pages.LoginPage;
import utils.ConfigReader;
import io.cucumber.java.en.*;
import org.testng.Assert;
import utils.DriverManager;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(DriverManager.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage();

    @Given("the user is on the login page")
    public void theUserIsOnTheLoginPage() {
        loginPage.navigateTo(ConfigReader.get("base.url"));
    }

    @When("the user logs in with valid credentials")
    public void theUserLogsInWithValidCredentials() {
        loginPage.login(
                ConfigReader.get("valid.username"),
                ConfigReader.get("valid.password")
        );
    }

    @When("the user logs in with username {string} and password {string}")
    public void theUserLogsInWith(String username, String password) {
        loginPage.login(username, password);
    }

    @When("the user logs in with a locked account")
    public void theUserLogsInWithALockedAccount() {
        loginPage.login(
                ConfigReader.get("locked.username"),
                ConfigReader.get("valid.password")
        );
    }

    @Then("the user should be redirected to the products page")
    public void theUserShouldBeRedirectedToProductsPage() {
        Assert.assertTrue(inventoryPage.isLoaded(),
                "Expected to land on Products page but didn't");
    }

    @Then("an error message {string} should be displayed")
    public void anErrorMessageShouldBeDisplayed(String expectedError) {
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message not visible");
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError),
                "Expected error: " + expectedError + " | Got: " + loginPage.getErrorMessage());
    }
}