package com.project.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {
    private WebDriver driver;

    @FindBy(id = "name")
    private WebElement nameField;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "saveButton")
    private WebElement saveButton;

    @FindBy(className = "success-message")
    private WebElement successMessage;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToProfile() {
        driver.get("/profile");
    }

    public void updateName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void updateEmail(String email) {
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void clickSave() {
        saveButton.click();
    }

    public void verifySuccessMessage() {
        assert successMessage.isDisplayed();
    }

    public void verifyProfileUpdated() {
        // Verification logic
    }
}
