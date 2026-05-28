package com.automation.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.automation.pages.SymptomCheckerPage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SymptomCheckerSteps {

    SymptomCheckerPage symptomPage = new SymptomCheckerPage();

    @And("the user press Symptom checker Options")
    public void userPressSymptomCheckerOptions() {
        symptomPage.pressSymptomCheckerButton();
    }

    @And("the user press Start symptom check button")
    public void userPressStartCheckButton() {
        symptomPage.pressStartSymptomCheckButton();
    }

    @And("the user accepts terms and conditions")
    public void userAcceptsTermsAndConditions() {
        symptomPage.acceptTermsAndConditions();
    }

    @When("the user types {string} in symptoms chat")
    public void userTypesSymptomInChat(String symptom) {
        symptomPage.typeSymptom(symptom);
    }

    @Then("the user can see the message {string} in autocomplete")
    public void userCanSeeMessageInAutocomplete(String expectedMessage) {
        assertTrue(
                symptomPage.isAutocompleteOptionVisible(expectedMessage),
                "El mensaje de autocompletado '" + expectedMessage + "' no apareció o no es visible."
        );
    }
}

