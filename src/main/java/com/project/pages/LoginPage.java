package com.project.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;

    @FindBy(id = "username")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;

    @FindBy(id = "loginButton")
    private WebElement loginButton;

    @FindBy(className = "error-message")
    private WebElement errorMessage;

    @FindBy(className = "welcome-message")
    private WebElement welcomeMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void navigateToLoginPage() {
        driver.get("https://example.com/login");
    }

    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void verifyDashboardPage() {
        String currentUrl = driver.getCurrentUrl();
        assert currentUrl.contains("/dashboard");
    }

    public void verifyWelcomeMessage() {
        assert welcomeMessage.isDisplayed();
    }

    public void verifyErrorMessage(String expectedMessage) {
        String actualMessage = errorMessage.getText();
        assert actualMessage.equals(expectedMessage);
    }

    public void verifyLoginPageDisplayed() {
        String currentUrl = driver.getCurrentUrl();
        assert currentUrl.contains("/login");
    }
}
