#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.

@tag
Feature: Error validation
  I want to use this template for my feature file

   

  @ErrorValidation
  Scenario Outline: Positive Test of submitting the order
    Given I Landed on Ecommerce Page
    When Login with username <name> and password <password>   
    Then "Incorrect email or password." message is displayed

    Examples:
      | name              | password   | 
      | uk12345@gmail.com | Hell@630  | 