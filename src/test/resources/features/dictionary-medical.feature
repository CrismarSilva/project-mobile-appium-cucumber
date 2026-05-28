Feature: Medical Dictionary Consultation

  Scenario: User consults the medical dictionary and searches for a specific term

    Given the user goes to Home App
    And the user navigates to Login screen
    When the user enters username "admin@medik.com"
    And the user enters password "12345"
    And the user presses the Login button


    And the user presses the Medical Dictionary button
    Then the user should see the complete list of medical terms


    When the user searches for the term "Bronchitis"
    Then the expected term should appear in the search results
