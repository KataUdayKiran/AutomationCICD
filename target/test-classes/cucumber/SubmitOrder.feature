#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.

@Regression
Feature: Purchase the order from Ecommerce website
  I want to use this template for my feature file
  
  Background:
   Given I Landed on Ecommerce Page

  @tag2
  Scenario Outline: Positive Test of submitting the order
    Given Login with username <name> and password <password>
    When I add product <productName> to cart 
    And Checkout product <productName> and submit order
    Then "THANKYOU FOR THE ORDER." message is displayed on Confirmation page

    Examples:
      | name              | password   | productName |
      | uk12345@gmail.com | Hello@630  | ZARA COAT 3 |