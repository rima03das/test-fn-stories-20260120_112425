package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.WebDriver;
import com.project.pages.LoginPage;

public class LoginStep {
    private WebDriver driver;
    private LoginPage loginPage;

    public LoginStep() {
        this.loginPage = new LoginPage(driver);
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage.navigateToLoginPage();
    }

    @When("I enter valid username {string}")
    public void iEnterValidUsername(String username) {
        loginPage.enterUsername(username);
    }

    @And("I enter valid password {string}")
    public void iEnterValidPassword(String password) {
        loginPage.enterPassword(password);
    }

    @And("I click the login button")
    public void iClickTheLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("I should be redirected to the dashboard")
    public void iShouldBeRedirectedToTheDashboard() {
        loginPage.verifyDashboardPage();
    }

    @And("I should see a welcome message")
    public void iShouldSeeAWelcomeMessage() {
        loginPage.verifyWelcomeMessage();
    }

    @When("I enter invalid username {string}")
    public void iEnterInvalidUsername(String username) {
        loginPage.enterUsername(username);
    }

    @And("I enter invalid password {string}")
    public void iEnterInvalidPassword(String password) {
        loginPage.enterPassword(password);
    }

    @Then("I should see an error message {string}")
    public void iShouldSeeAnErrorMessage(String errorMessage) {
        loginPage.verifyErrorMessage(errorMessage);
    }

    @And("I should remain on the login page")
    public void iShouldRemainOnTheLoginPage() {
        loginPage.verifyLoginPageDisplayed();
    }
}
