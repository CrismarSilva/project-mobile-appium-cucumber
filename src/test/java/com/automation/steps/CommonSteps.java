package com.automation.steps;

import com.automation.pages.LoginPage;
import com.automation.pages.SymptomCheckerPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CommonSteps {

    private final SymptomCheckerPage symptomCheckerPage = new SymptomCheckerPage();
    private final LoginPage loginPage = new LoginPage();

    @Given("the user goes to Home App")
    public void  userGoesToApp(){
        // TODO
    }

    @Then("the user can see Home App successfully")
    public void  userCanSeeTheApp(){
        // TODO
    }

    }


    //@Given("the user goes to Home App")
    //public void userGoesApp() {
        // TODO
    //}



