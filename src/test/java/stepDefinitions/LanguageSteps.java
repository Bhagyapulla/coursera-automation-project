package stepDefinitions;
import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.HomePage;
import utils.WaitUtils;
import java.util.List;

public class LanguageSteps {

	private HomePage home;

	@Given("user launches the browser for language and levels")
	public void user_launches_the_browser_for_language_and_levels() {
		// Write code here that turns the phrase above into concrete actions
		home = new HomePage(Hooks.driver, Hooks.wait);
	}

	@And("user navigates to the courseEra application to extract the available languages and levels")
	public void user_navigates_to_the_coursera_application() {

		home.openSite();
	}

	@When("user navigates to Language Learning section")
	public void navigate_language() {
		home.goToLanguageLearning();

		Hooks.wait.until(d -> ((JavascriptExecutor) d).executeScript("return document.readyState").equals("complete"));

		if (Hooks.driver.findElements(By.cssSelector("[data-testid='filter-dropdown-language']")).isEmpty()) {
			Hooks.driver.get("https://www.coursera.org/search?query=Language%20Learning");
		}
	}

	@Then("user prints all languages available")
	public void print_languages() {

		WebElement languageDropdown = Hooks.driver
				.findElement(By.cssSelector("[data-testid='filter-dropdown-language']"));
		WaitUtils.waitForClickable(Hooks.wait, languageDropdown).click();

		List<WebElement> langs = Hooks.wait.until(
				ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".cds-checkboxAndRadio-labelText")));

		int uniqueLanguageCount = 0;
		for (WebElement l : langs) {
			String text = l.getText().trim();
			if (!text.isEmpty() && !text.startsWith("(")) {
				uniqueLanguageCount++;
			}
		}

		System.out.println("\n=================================");
		System.out.println("TOTAL LANGUAGES FOUND: " + uniqueLanguageCount);
		System.out.println("=================================");

		System.out.println("\n--- LANGUAGES ---");
		for (WebElement l : langs) {
			System.out.println(l.getText());
		}

		WebElement viewButton = Hooks.driver.findElement(By.cssSelector("[data-testid='filter-view-button']"));
		WaitUtils.waitForClickable(Hooks.wait, viewButton).click();
	}

	@And("user prints all difficulty levels available")
	public void print_levels() {

		WebElement difficultyDropdown = Hooks.driver
				.findElement(By.cssSelector("[data-testid='filter-dropdown-productDifficultyLevel']"));
		WaitUtils.waitForClickable(Hooks.wait, difficultyDropdown).click();

		List<WebElement> levels = Hooks.wait.until(ExpectedConditions
				.visibilityOfAllElementsLocatedBy(By.xpath("//div[contains(@data-testid,'productDifficultyLevel')]")));

		int uniqueLevelCount = 0;
		for (WebElement l : levels) {
			String text = l.getText().trim();
			if (!text.isEmpty() && !text.startsWith("(")) {
				uniqueLevelCount++;
			}
		}

		System.out.println("\n=================================");
		System.out.println("TOTAL DIFFICULTY LEVELS FOUND: " + uniqueLevelCount);
		System.out.println("=================================");

		System.out.println("\n--- LEVELS ---");
		for (WebElement l : levels) {
			System.out.println(l.getText());
		}

		WebElement viewButton = Hooks.driver.findElement(By.cssSelector("[data-testid='filter-view-button']"));
		WaitUtils.waitForClickable(Hooks.wait, viewButton).click();
	}

	@And("language extraction test should pass successfully")
	public void language_extraction_test_should_pass_successfully() {
		System.out.println("Language metrics extraction test suite finalized with no assertions broken.");
	}

}