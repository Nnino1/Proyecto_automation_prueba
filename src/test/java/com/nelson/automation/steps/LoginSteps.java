package com.nelson.automation.steps;

import com.nelson.automation.tasks.LoginActions;
import io.cucumber.java.en.*;
import net.serenitybdd.annotations.Steps;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    @Steps
    LoginActions login;

    @Given("que estoy en la página de login")
    public void openLoginPage() {
        login.openLoginPage();
    }

    @When("ingreso el usuario {string}")
    public void enterUsername(String username) {
        login.enterUsername(username);
    }

    @When("ingreso la contraseña {string}")
    public void enterPassword(String password) {
        login.enterPassword(password);
    }

    @When("hago clic en login")
    public void clickLogin() {
        login.clickLogin();
    }

    @Then("veo un mensaje de éxito")
    public void successMessage() {
        assertTrue(login.getMessage().contains("You logged into a secure area"));
    }

    @Then("veo un mensaje de error")
    public void errorMessage() {
        assertTrue(login.getMessage().toLowerCase().contains("invalid"));
    }
}