package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

public class EnterprisePage {

	private final WebDriver driver;
	private final WebDriverWait wait;

	@FindBy(xpath = "//*[text()='For Enterprise']")
	private WebElement forEnterpriseLink;

	@FindBy(xpath = "//*[text()='For Campus']")
	private WebElement forCampusLink;

	public EnterprisePage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		// Initializes PageFactory WebElements
		PageFactory.initElements(driver, this);
	}

	public void openEnterpriseAndCampus() {

		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");

		WaitUtils.waitForClickable(wait, forEnterpriseLink);

		((JavascriptExecutor) driver).executeScript("arguments[0].click();", forEnterpriseLink);

		WaitUtils.waitForClickable(wait, forCampusLink).click();
	}
}