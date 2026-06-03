package com.automation.steps;

import io.cucumber.java.en.Then;
import com.automation.pages.HomePage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomeSteps {

    HomePage homePage = new HomePage();


    @Then("the user can see Home App succesfully")
    public void userCanSeeHomeAppSuccessfully() {
        assertTrue(
                homePage.isHomeAppDisplayed(),
                "Error: La aplicación Home no se visualizó correctamente en la pantalla."
        );
    }
}
