Feature: ParaBank User Authentication
    As a registered User
    I want to log into the ParaBank Application
    So that I can access the Payment Validation Enginer services
@Login
Scenario Outline: Successful login with valid credentials
    Given the user navigates to the ParaBank login page
    When the user enters "<username>" and password "<password>"
    And click on login buttone
    Then the user should be redirected to the "Accounts Overview" page
    And the welcome message should display "Welcome"

    Examples:
        |username     | password    | 
        # | shruti    | parabank26  | 
        # | shruti_1    | parabank26  | 