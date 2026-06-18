package base;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import java.time.Duration;

public class BaseTest {

	public static WebDriver driver;
	public static WebDriverWait wait;
	public static JavascriptExecutor js;

	public void launchBrowser() {
		String browser = ConfigReader.getProperty("browser");

		if (browser == null) {
			throw new RuntimeException("Browser not specified in config.properties");
		}

		System.out.println("Launching browser: " + browser);

		switch (browser.toLowerCase()) {
		case "edge":
			driver = new EdgeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "chrome":
		default:
			driver = new ChromeDriver();
			break;
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// Initialize the central explicit wait instance
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		js = (JavascriptExecutor) driver;

		String url = ConfigReader.getProperty("url");
		System.out.println("Navigating to: " + url);
		driver.get(url);
	}

	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
			System.out.println("Browser closed successfully");
		}
	}
}