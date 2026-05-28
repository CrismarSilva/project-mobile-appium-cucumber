package com.automation.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import com.automation.pages.DashboardPage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DashboardSteps {

    // Instancia de la clase Page respectiva para no mezclar lógica de automatización aquí
    DashboardPage dashboardPage = new DashboardPage();

    @And("the user profile data should display the username {string}")
    public void userProfileDisplaysUsername(String username) {
        assertTrue(
                dashboardPage.isUserProfileDisplayed(username),
                "El nombre de usuario '" + username + "' no se visualiza en los datos de perfil del Dashboard."
        );
    }

    @And("the main navigation elements of the dashboard should be visible")
    public void mainNavigationElementsAreVisible() {
        assertTrue(
                dashboardPage.areMainElementsDisplayed(),
                "Los elementos principales de navegación del Dashboard no se cargaron correctamente."
        );
    }
}

