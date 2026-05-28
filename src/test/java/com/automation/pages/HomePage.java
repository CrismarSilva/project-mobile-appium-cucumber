package com.automation.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    // Localizador de un elemento clave que confirme que estás en la Home (ej. un botón de Login inicial)
    private final By homeWelcomeElement = By.xpath(
            "//android.widget.TextView[@resource-id=\"com.automation.medikapp:id/tv_title\"]"
    );

    // Método que devuelve true si el elemento de la Home está cargado y visible
    public boolean isHomeAppDisplayed() {
        try {
            return isEnabled(homeWelcomeElement);
        } catch (Exception e) {
            return false;
        }
    }
}
