package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage extends BasePage {

    private final By welcomeMessage = By.xpath(
            "//android.widget.TextView[contains(@resource-id, 'com.automation.medikapp:id/tv_welcome')]"
    );
    private final By buttonLaunchDictionary = By.xpath(
            "//android.widget.Button[contains(@resource-id, 'com.automation.medikapp:id/btn_launch_dictionary')]"
    );
    public boolean areMainElementsDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));
            wait.until(ExpectedConditions.visibilityOfElementLocated(buttonLaunchDictionary));
            return isEnabled(buttonLaunchDictionary);
        } catch (Exception e) {
            System.out.println("ERROR: No se encontró el botón principal del Diccionario en el Dashboard.");
            return false;
        }
    }
    public boolean isUserProfileDisplayed(String username) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));
            wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMessage));
            String actualText = driver.findElement(welcomeMessage).getText();
            return actualText.toLowerCase().contains(username.toLowerCase());
        } catch (Exception e) {
            System.out.println("ERROR: El mensaje de bienvenida no apareció en el tiempo esperado.");
            return false;
        }
    }
}
