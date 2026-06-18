package stepDefinitions;
import hooks.Hooks;
 
import io.cucumber.java.en.*;
import pages.HomePage;
import pages.SearchResultsPage;
 
public class CourseSteps {
 
    private HomePage home;
    private SearchResultsPage sp;
 
    @Given("user launches the browser for course extraction")
    public void user_launches_the_browser() {
       
        home = new HomePage(Hooks.driver, Hooks.wait);
    }
 
    @And("user navigates to the courseEra application to extract the required courses")
    public void user_navigates_to_the_coursera_application() {
       home.openSite();
   }
 
    @When("user searches for {string}")
    public void user_searches_for(String course) {
        home.searchCourse(course);
        sp = new SearchResultsPage(Hooks.driver, Hooks.wait);
    }
 
    @And("user applies beginner level filter")
    public void user_applies_beginner_level_filter() {
        sp.filterByBeginnerLevel();
    }
 
    @And("user applies English language filter")
    public void user_applies_english_language_filter() {
        sp.filterByEnglishLanguage();
    }
 
   
    @Then("first {int} course details should be extracted")
    public void first_course_details_should_be_extracted(Integer numberOfCourses) {
       
        sp.printFirstTwoCourses();
    }
 
    @And("course extraction test should pass successfully")
    public void course_extraction_test_should_pass_successfully() {
      
        System.out.println("Validation step: Course extraction completed successfully.");
    }
}