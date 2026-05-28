package com.automation.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.automation.pages.LoginPage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @And("the user navigates to Login screen")
    public void userNavigatesToLogin() {

    }


    @When("the user enters username {string}")
    public void userEntersUserName(String email) {
        loginPage.typeEmail(email);
    }


    @And("the user enters password {string}")
    public void userEntersPassword(String password) {
        loginPage.typePassword(password);
    }

    @And("the user presses the Login button")
    public void userPressLoginBotton() {
        loginPage.pressSignInButton();
    }


    @Then("the user should see the Dashboard screen with welcome message {string}")
    public void userViewsWelcome(String expectedText) {
        assertTrue(
                loginPage.isWelcomeVisible(expectedText),
                "El mensaje de bienvenida no coincide o no es visible"
        );
    }


    @Then("the user should see an error message {string}")
    public void userViewsError(String expectedError) {
        assertTrue(
                loginPage.isInvalidCredentials(expectedError),
                "Invalid credencials. Please try again"
        );
    }
}
