package com.project.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {
    private WebDriver driver;

    @FindBy(id = "dashboardTitle")
    private WebElement dashboardTitle;

    @FindBy(id = "logoutButton")
    private WebElement logoutButton;

    @FindBy(className = "user-menu")
    private WebElement userMenu;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void verifyDashboardDisplayed() {
        assert dashboardTitle.isDisplayed();
        assert dashboardTitle.getText().equals("Dashboard");
    }

    public void clickLogout() {
        logoutButton.click();
    }

    public void openUserMenu() {
        userMenu.click();
    }
}
