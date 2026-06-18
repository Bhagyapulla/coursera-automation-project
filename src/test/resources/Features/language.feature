Feature: Extract Language Learning Details
 
  As a user of Coursera
  I want to parse and display available language options
  So that I can identify the learning paths and difficulty levels offered
 
  Background:
    Given user launches the browser for language and levels
     And user navigates to the courseEra application to extract the available languages and levels
@languageTest
  Scenario: Extract all languages and levels from Coursera
    When user navigates to Language Learning section
    Then user prints all languages available
    And user prints all difficulty levels available
    And language extraction test should pass successfully