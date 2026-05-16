Feature: Login functionality testing

  Background:
    Given user launches browser
    And user navigates to login page

  @ValidLogin
  Scenario Outline: Successful login with valid credentials

    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks login button

    Then user should navigate to secure area
    And success message should display

    Examples:
      | username | password             |
      | tomsmith | SuperSecretPassword! |


  @InvalidLogin
  Scenario Outline: Invalid login with wrong credentials

    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks login button

    Then error message "Your username is invalid!" should display

    Examples:
      | username  | password      |
      | wronguser | wrongpassword |


  @EmptyFields
  Scenario: Empty username and password

    When user clicks login button

    Then error message "Your username is invalid!" should display