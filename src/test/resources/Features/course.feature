Feature: Identify Web Development Courses
 
As a user of Coursera
I want to search and filter web development courses
So that I can extract data for beginner-level English courses
 
Background:
    Given user launches the browser for course extraction
    And user navigates to the courseEra application to extract the required courses
    
@CourseTest
Scenario: Search and extract web development courses for beginners in English
 
    When user searches for "web development"
    And user applies beginner level filter
    And user applies English language filter
    Then first 2 course details should be extracted
    And course extraction test should pass successfully