package com.automation.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final By homeWelcomeElement = By.xpath(
            "//android.widget.TextView[@resource-id=\"com.automation.medikapp:id/tv_title\"]");

    public boolean isHomeAppDisplayed() {
        try {
            return isEnabled(homeWelcomeElement);
        } catch (Exception e) {
            return false;
        }
    }
}
