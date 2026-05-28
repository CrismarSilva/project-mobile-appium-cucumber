package com.automation.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import com.automation.pages.DictionaryMedicalPage;
import com.automation.pages.LoginPage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DictionaryMedicalSteps {


    DictionaryMedicalPage dictionaryMedicalPage = new DictionaryMedicalPage();
    LoginPage loginPage = new LoginPage();

    @When("the user presses the Medical Dictionary button")
    public void userPressesDictionaryButton() {
        dictionaryMedicalPage.pressDictionaryButton();
    }

    @Then("the user should see the complete list of medical terms")
    public void userSeesCompleteList() {
        assertTrue(
                dictionaryMedicalPage.isCompleteListVisible(),
                "La lista completa de términos médicos no se cargó correctamente."
        );
    }

    @And("the user searches for the term {string}")
    public void userSearchesForTerm(String term) {
        dictionaryMedicalPage.typeSearchTerm(term);
    }

    @Then("the expected term should appear in the search results")
    public void expectedTermAppearsInResults() {
        assertTrue(
                dictionaryMedicalPage.areSearchResultsVisible(),
                "Los resultados de la búsqueda no aparecieron en la pantalla."
        );
    }
}
