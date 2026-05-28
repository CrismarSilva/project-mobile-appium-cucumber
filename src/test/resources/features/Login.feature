Feature: User Login

  Scenario: User logs in successfully with valid credentials
    Given the user goes to Home App
    And the user navigates to Login screen
    When the user enters username "admin@medik.com"
    And the user enters password "12345"
    And the user presses the Login button
    Then the user should see the Dashboard screen with welcome message "Welcome"

  Scenario: User fails to log in with invalid credentials
    Given the user goes to Home App
    And the user navigates to Login screen
    When the user enters username "wrong@medik.com"
    And the user enters password "incorrecta123"
    And the user presses the Login button
    Then the user should see an error message "Invalid credentials"



