@tag
Feature: Error Validation

  @ErrorValidation
  Scenario Outline: Title of your scenario outline
    Given I landed on Ecommarce website
    When Logged in with Username <name> and Password <password>
    Then "Incorrect email or password." message is displayed


    Examples:
      | name              | password      |
      | tapen@gmail.com   | Tapen@incorrect details   |