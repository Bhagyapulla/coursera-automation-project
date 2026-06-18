package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;
import utils.WaitUtils;

public class SearchResultsPage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	// Locators
	@FindBy(xpath = "//button[contains(.,'Level')]")
	private WebElement levelDropdown;

	@FindBy(xpath = "//span[text()='Beginner']")
	private WebElement beginnerOption;

	@FindBy(xpath = "//button[contains(.,'Language')]")
	private WebElement langDropdown;

	@FindBy(xpath = "//span[text()='English']")
	private WebElement englishOption;

	@FindBy(css = "[data-testid='filter-view-button']")
	private List<WebElement> viewButtons;

	// Constructor
	public SearchResultsPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(driver, this);
	}

	// Actions
	public void filterByBeginnerLevel() {
		WaitUtils.waitForClickable(wait, levelDropdown).click();
		WaitUtils.waitForClickable(wait, beginnerOption).click();
		if (!viewButtons.isEmpty()) {
			WaitUtils.waitForClickable(wait, viewButtons.get(0)).click();
		}
		waitForPageStability();
	}

	public void filterByEnglishLanguage() {
		WaitUtils.waitForClickable(wait, langDropdown).click();
		WaitUtils.waitForClickable(wait, englishOption).click();
		if (!viewButtons.isEmpty()) {
			WaitUtils.waitForClickable(wait, viewButtons.get(0)).click();
		}
		waitForPageStability();
	}

	public void printFirstTwoCourses() {
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//h3")));

		List<WebElement> courseCards = driver.findElements(By.xpath(
				"//div[@class='cds-ProductCard-gridCard' or contains(@class, 'product-card') or contains(@class, 'search-card')]"));

		if (courseCards.isEmpty()) {
			courseCards = driver.findElements(By.xpath("//div[descendant::h3]"));
		}

		int itemsToProcess = Math.min(2, courseCards.size());
		if (itemsToProcess == 0) {
			System.out.println("No course items found on the page.");
			return;
		}

		System.out.println("\n================ EXTRACTED DETAILS ================");
		for (int i = 0; i < itemsToProcess; i++) {
			try {
				WebElement card = courseCards.get(i);

				String title = card.findElement(By.xpath(".//h3")).getText();
				String rating = extractRating(card);
				String duration = extractDuration(card);

				System.out.println("Course " + (i + 1) + ": " + title);
				System.out.println("   Rating: " + rating);
				System.out.println("   Duration: " + duration);
				System.out.println("-------------------------------------------------");


			} catch (StaleElementReferenceException e) {
				courseCards = driver.findElements(By.xpath(
						"//div[@class='cds-ProductCard-gridCard' or contains(@class, 'product-card') or contains(@class, 'search-card')]"));
				if (courseCards.isEmpty()) {
					courseCards = driver.findElements(By.xpath("//div[descendant::h3]"));
				}
				i--; 
			}
		}
		System.out.println("==================================================\n");
	}
	private String extractRating(WebElement card) {
	try {
//			WebElement ratingElem = card.findElement(By.xpath(
//					".//span[contains(@class,'ratings-text') or contains(text(), '★') or contains(@class, 'css-11ifskb') or contains(@class, 'cds-rating')]"));
		WebElement ratingElem=card.findElement(By.id("cds-react-aria7636689025-:rgr:"));
			String textValue = ratingElem.getText().trim();
			if (textValue.isEmpty() || textValue.length() < 2) {
				String attrLabel = ratingElem.getAttribute("aria-label");
				if (attrLabel != null && !attrLabel.isEmpty())
					textValue = attrLabel;
			}
			return !textValue.isEmpty() ? textValue : "Rating not found";
		} catch (NoSuchElementException e) {
			String rawText = card.getText();
			if (rawText.contains("cds-react-aria7636689025-:rgr:")) {
				int index = rawText.indexOf("cds-react-aria7636689025-:rgr:");
				return rawText.substring(index, Math.min(index + 12, rawText.length())).split("·")[0].replace("\n", " ")
						.trim();
			}
			for (String line : rawText.split("\n")) {
				if (line.trim().matches("^[0-5]\\.[0-9]$") || line.contains("4.") || line.contains("5.")) {
					return " " + line.trim();
				}
			}
			return "Rating not found";
		}
	}

	private String extractDuration(WebElement card) {
		try {
			WebElement metaRow = card.findElement(By.xpath(
					".//div[contains(@class, 'metadata') or contains(@class, 'ProductCard-body') or contains(., '·')]"));
			String metaText = metaRow.getText();
			if (metaText.contains("·")) {
				for (String segment : metaText.split("·")) {
					String lower = segment.toLowerCase();
					if (lower.contains("week") || lower.contains("month") || lower.contains("hour")
							|| lower.contains("day")) {
						return segment.trim();
					}
				}
			}
		} catch (NoSuchElementException e) {
			for (String line : card.getText().split("\n")) {
				String lower = line.toLowerCase();
				if (lower.contains("week") || lower.contains("month") || lower.contains("hour")
						|| lower.contains("day")) {
					String duration = line.trim();
					return duration.contains("·") ? duration.split("·")[duration.split("·").length - 1].trim()
							: duration;
				}
			}
		}
		return "Duration not found";
	}

	private void waitForPageStability() {
		wait.until(
				driver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
	}
}