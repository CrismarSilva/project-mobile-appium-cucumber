package com.automation.pages;

import org.openqa.selenium.By;

public class DictionaryMedicalPage extends BasePage {



    private final By buttonLaunchDictionary = By.xpath(
            "//android.widget.Button[contains(@resource-id, 'btn_launch_dictionary')]"
    );


    private final By listMedicalTerms = By.xpath(
            "//androidx.recyclerview.widget.RecyclerView[contains(@resource-id, 'rv_terms')]"
    );


    private final By inputSearchTerm = By.xpath(
            "//android.widget.EditText[contains(@resource-id, 'et_search_term')]"
    );


    private final By searchResultsContainer = By.xpath(
            "//androidx.recyclerview.widget.RecyclerView[contains(@resource-id, 'rv_terms')]//android.widget.LinearLayout"
    );



    public void pressDictionaryButton() {
        click(buttonLaunchDictionary);
    }


    public void typeSearchTerm(String term) {
        type(inputSearchTerm, term);
    }


    public boolean isCompleteListVisible() {
        return isEnabled(listMedicalTerms);
    }


    public boolean areSearchResultsVisible() {
        return isEnabled(searchResultsContainer);
    }
}

