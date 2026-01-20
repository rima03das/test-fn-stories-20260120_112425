package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import com.project.pages.ProfilePage;

public class ProfileStep {
    private ProfilePage profilePage;

    @Given("I am logged in")
    public void iAmLoggedIn() {
        // Login logic
    }

    @And("I am on the profile page")
    public void iAmOnTheProfilePage() {
        profilePage.navigateToProfile();
    }

    @When("I update my name to {string}")
    public void iUpdateMyNameTo(String name) {
        profilePage.updateName(name);
    }

    @And("I update my email to {string}")
    public void iUpdateMyEmailTo(String email) {
        profilePage.updateEmail(email);
    }

    @And("I click save")
    public void iClickSave() {
        profilePage.clickSave();
    }

    @Then("I should see a success message")
    public void iShouldSeeASuccessMessage() {
        profilePage.verifySuccessMessage();
    }

    @And("my profile should be updated")
    public void myProfileShouldBeUpdated() {
        profilePage.verifyProfileUpdated();
    }
}
