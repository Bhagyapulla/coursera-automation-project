Feature: Validate Enterprise Campus Form
 
As a user of Coursera
I want to test the form validation logic on the Campus page
So that I can ensure invalid data inputs trigger the correct errors
 
Background:
    Given user launches the browser for form validation
    And user navigates to the courseEra application to validate the email in the form
 
@EnterpriseTest
Scenario Outline: Validate error message for invalid email
 
    When user navigates to For Enterprise and opens Campus
    And user fills the form with details "<FirstName>", "<LastName>", "<Email>", "<Company>"
    Then email validation error should be captured
    And form validation test should pass successfully
 
    Examples:
      | FirstName | LastName | Email        | Company   |
      | Test      | User     | bhagyaemail  | cognizant |