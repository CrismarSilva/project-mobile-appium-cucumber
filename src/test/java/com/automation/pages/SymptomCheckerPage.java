package com.automation.pages;

import org.openqa.selenium.By;

public class SymptomCheckerPage extends BasePage {

    private final By symptomCheckerButton = By.xpath(
            "//android.widget.Button[@resource-id=\"com.automation.medikapp:id/btn_launch_mediktor_symptom_checker\"]"
    );

    private final By startSymptomCheckButton = By.xpath(
            "//android.widget.Button[contains(@resource-id, 'btn_start_checker')]"
    );



    private final By privacyCheckBox = By.xpath(
            "//android.widget.CheckBox[@resource-id=\"com.automation.medikapp:id/cb_privacy\"]"
    );

    private final By termsCheckBox = By.xpath(
            "//android.widget.CheckBox[@resource-id=\"com.automation.medikapp:id/cb_terms\"]"
    );

    private final By continueButton = By.xpath(
            "//android.widget.Button[@resource-id=\"com.automation.medikapp:id/btn_continue\"]"
    );

    private final By chatInput = By.xpath(
            "//android.widget.EditText[contains(@resource-id, 'input') or contains(@resource-id, 'chat') or contains(@resource-id, 'text')]"
    );

    private By autocompleteOption(String text) {
        return By.xpath("//android.widget.Button[@content-desc='" +text+"']"); };



    public void pressSymptomCheckerButton() {
        click(symptomCheckerButton);
    }

    public void pressStartSymptomCheckButton() {
        click(startSymptomCheckButton);
    }


    public void acceptTermsAndConditions() {
        click(privacyCheckBox);
        click(termsCheckBox);
        click(continueButton);
    }

    public void typeSymptom(String symptom) {
        click(chatInput);
        type(chatInput, symptom);
    }

    public boolean isAutocompleteOptionVisible(String expectedText ) {
        return isEnabled(autocompleteOption(expectedText));
    }

}
