package com.automation.steps;

import io.cucumber.java.en.Then;
import com.automation.pages.HomePage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomeSteps {

    // 1. Instanciamos la clase Page correspondiente
    HomePage homePage = new HomePage();

    // 2. Mapeamos la frase exacta del archivo .feature
    @Then("the user can see Home App succesfully")
    public void userCanSeeHomeAppSuccessfully() {
        // 3. Ejecutamos la aserción técnica
        assertTrue(
                homePage.isHomeAppDisplayed(),
                "Error: La aplicación Home no se visualizó correctamente en la pantalla."
        );
    }
}
