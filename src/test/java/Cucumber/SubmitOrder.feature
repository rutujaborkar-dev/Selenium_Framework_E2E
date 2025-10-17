@tag
  Feature: Purchase the order from Ecommarce Website

  Background:
    Given I landed on Ecommarce website

  @Regression
  Scenario Outline: Positive Test of submitting the order
      Given Logged in with Username <name> and Password <password>
      When I add the <productname> to the cart
      And checkout <productname> and submit the order
      Then "THANKYOU FOR THE ORDER." message is displayed on confirmation page


    Examples:
      | name              | password      | productname |
      | tapen@gmail.com   | Tapen@123     | ZARA COAT 3 |