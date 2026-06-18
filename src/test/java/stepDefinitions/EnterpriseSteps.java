package stepDefinitions;
import hooks.Hooks;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import base.BaseTest;
import utils.ScreenshotUtil;

import pages.EnterprisePage;
import pages.HomePage;
import utils.ScreenshotUtil;
import utils.WaitUtils;
import java.util.Set;

public class EnterpriseSteps {

	private EnterprisePage ep;
	private HomePage home;

	@Given("user launches the browser for form validation")
	public void launch_site() {
		home = new HomePage(Hooks.driver, Hooks.wait);
		home.openSite();
	}

	@And("user navigates to the courseEra application to validate the email in the form")
	public void user_navigates_to_the_coursera_application() {
		home.openSite();
	}

	@When("user navigates to For Enterprise and opens Campus")
	public void open_enterprise() {
		
		ep = new EnterprisePage(Hooks.driver, Hooks.wait);
		ep.openEnterpriseAndCampus();

		String mainWindow = Hooks.driver.getWindowHandle();
		Set<String> allWindows = Hooks.driver.getWindowHandles();

		for (String window : allWindows) {
			if (!window.equals(mainWindow)) {
				Hooks.driver.switchTo().window(window);
				System.out.println("Switched focus cleanly to the new form tab layout.");
			}
		}
	}

	@And("user fills the form with details {string}, {string}, {string}, {string}")
	public void fill_form(String firstName, String lastName, String email, String company) {
		WebElement firstNameField = Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("FirstName")));

		firstNameField.sendKeys(firstName);
		Hooks.driver.findElement(By.id("LastName")).sendKeys(lastName);
		Hooks.driver.findElement(By.id("Email")).sendKeys(email);
		Hooks.driver.findElement(By.id("Company")).sendKeys(company);

		WebElement submitBtn = Hooks.driver.findElement(By.cssSelector("button[type='submit']"));
		try {
			WaitUtils.waitForClickable(Hooks.wait, submitBtn).click();
		} catch (Exception e) {
			((JavascriptExecutor) Hooks.driver).executeScript("arguments[0].click();", submitBtn);
		}
	}

	@Then("email validation error should be captured")
	public void capture_error() {
		WebElement errorElement = null;

		try {
			errorElement = Hooks.wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.className("mktoErrorMsg")));
		} catch (TimeoutException e) {
			System.out.println(" Marketo error layout container missing, using broad fallback path...");
			errorElement = Hooks.wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//div[contains(@id,'error') or @role='alert']")));
		}

		String error = errorElement.getText();
		System.out.println(" Error Message Captured: " + error);


		
		try {
		    
		    byte[] screenshotData = ScreenshotUtil.getScreenshot(Hooks.driver);

		    if (screenshotData != null) {
		        System.out.println("Screenshot captured successfully as a byte array layout.");
		        
		        
		        if (Hooks.scenario != null) {
		            Hooks.scenario.attach(screenshotData, "image/png", "Invalid Email Validation Error");
		            String path = ScreenshotUtil.captureScreenshot(Hooks.driver, "Invalid_Email_Error");
		        } else {
		            System.out.println("Could not attach screenshot: Hooks.scenario is null.");
		        }
		    } else {
		        System.out.println("Screenshot capture returned null.");
		    }
		} catch (Exception e) {
		    System.out.println("Screenshot skip logged: " + e.getMessage());
		}

		Assert.assertTrue(error.trim().length() > 0, "Validation error message text was empty!");
	}

	@And("form validation test should pass successfully")
	public void verify_test_status() {
		System.out.println("Form validation test executed and completed successfully.");
	}
}