package com.automation.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By inputEmailLogin = By.xpath(
            "//android.widget.EditText[contains(@resource-id, 'et_email')]"
    );

    private final By inputPasswordLogin = By.xpath(
            "//android.widget.EditText[contains(@resource-id, 'et_password')]"
    );

    private final By buttonSingInLogin = By.xpath(
            "//android.widget.Button[contains(@resource-id, 'btn_login')]"
    );

    private By welcomeVisible(String text) {
        return By.xpath("//android.widget.TextView[contains(@resource-id, 'tv_welcome')]");
    }

    private By invalidCredentials(String text) {
        return By.xpath("//android.widget.TextView[contains(@resource-id, 'tv_error')]");
    }

    public void pressSignInButton() {
        click(buttonSingInLogin);
    }

    public void typeEmail(String email) {
        type(inputEmailLogin, email);
    }

    public void typePassword(String password) {
        type(inputPasswordLogin, password);
    }


    public boolean isWelcomeVisible(String expectedText) {
        return isEnabled(welcomeVisible(expectedText));
    }


    public boolean isInvalidCredentials(String expectedText) {
        return isEnabled(invalidCredentials(expectedText));
    }
}
