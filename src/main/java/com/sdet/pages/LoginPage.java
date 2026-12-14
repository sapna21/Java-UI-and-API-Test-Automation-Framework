package com.sdet.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
public class LoginPage extends BasePage{
	

    // Locators
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By flashMessage = By.id("flash");
    private By logoutButton = By.cssSelector(
    	    "a[href='/logout']"
    	);


    // Constructor(call parent class constructor)
    public LoginPage(WebDriver driver) {
     super(driver);
    }

    // Login actions
    @Step("Enter username")
    public void enterUsername(String username) {
    	enterText(usernameField, username);
    }

    @Step("Enter password")
    public void enterPassword(
            @io.qameta.allure.Param(
                name = "password",
                mode = Parameter.Mode.MASKED
            ) String password) {

        enterText(passwordField, password);
    }

    @Step("Click login button")
    public void clickLogin() {
       click(loginButton);
    }
   // @Step("Perform login with credentials")
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
   
    // Logout action
    @Step("Click logout button")
    public void clickLogout() {
        click(logoutButton);
    }

 // Validation methods
    @Step("Get login flash message")
    public String getFlashMessage() {
        return getText(flashMessage);
    }

    @Step("Verify login page is displayed")
    public boolean isLoginPageDisplayed() {
        return wait.until(
            org.openqa.selenium.support.ui.ExpectedConditions
                .urlContains("/login")
        );
    }
}
