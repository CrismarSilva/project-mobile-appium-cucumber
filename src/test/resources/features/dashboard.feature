Feature: Dashboard Navigation

  Scenario: Validate main elements and user data on Dashboard after successful login
    Given the user goes to Home App
    And the user navigates to Login screen
    When the user enters username "admin@medik.com"
    And the user enters password "12345"
    And the user presses the Login button
    Then the user should see the Dashboard screen with welcome message "Welcome"
    And the user profile data should display the username "admin"
    And the main navigation elements of the dashboard should be visible
