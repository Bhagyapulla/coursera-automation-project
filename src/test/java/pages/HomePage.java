package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.WaitUtils;

public class HomePage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	@FindBy(name = "query")
	private WebElement searchBox;

	@FindBy(xpath = "//button[@data-testid='megamenu-explore-button']")
	private WebElement exploreButton;

	@FindBy(linkText = "Language Learning")
	private WebElement languageLearningLink;

	
	public HomePage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		// Initializes PageFactory WebElements
		PageFactory.initElements(driver, this);
	}

	public void openSite() {
		driver.get(ConfigReader.getProperty("url"));
	}

	public void searchCourse(String course) {

		WebElement search = WaitUtils.waitForVisible(wait, searchBox);
		search.clear();
		search.sendKeys(course);
		search.sendKeys(Keys.ENTER);
	}

	public void goToLanguageLearning() {

		WaitUtils.waitForClickable(wait, exploreButton).click();

		WaitUtils.waitForVisible(wait, languageLearningLink);

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", languageLearningLink);

		try {
			WaitUtils.waitForClickable(wait, languageLearningLink).click();
		} catch (ElementClickInterceptedException e) {

			((JavascriptExecutor) driver).executeScript("arguments[0].click();", languageLearningLink);
		}
	}
}