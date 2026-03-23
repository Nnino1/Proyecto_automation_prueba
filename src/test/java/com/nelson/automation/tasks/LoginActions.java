package com.nelson.automation.tasks;

import com.nelson.automation.pages.LoginPage;
import net.serenitybdd.core.steps.UIInteractionSteps;

public class LoginActions extends UIInteractionSteps {

    LoginPage loginPage;

    public void openLoginPage() {
        loginPage.openLoginPage();
    }

    public void enterUsername(String username) {
        loginPage.enterUsername(username);
    }

    public void enterPassword(String password) {
        loginPage.enterPassword(password);
    }

    public void clickLogin() {
        loginPage.clickLogin();
    }

    public String getMessage() {
        return loginPage.getMessage();
    }
}