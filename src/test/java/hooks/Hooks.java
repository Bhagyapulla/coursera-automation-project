package hooks;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ScreenshotUtil;
import java.time.Duration;

public class Hooks extends BaseTest {
 
    
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Scenario scenario; 

    @Before
    public void setUp(Scenario currentScenario) {
        
        launchBrowser();      
        driver = BaseTest.driver; 
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));      
        scenario = currentScenario; 
    }
 
    @After
    public void tearDown(Scenario currentScenario) {

        if (currentScenario.isFailed()) {

           
            String path = ScreenshotUtil.captureScreenshot(driver, currentScenario.getName());

           
            byte[] screenshot = ScreenshotUtil.getScreenshot(driver);

            if (screenshot != null) {
                currentScenario.attach(
                    screenshot,
                    "image/png",
                    currentScenario.getName()
                );
            }

            System.out.println("Screenshot stored at: " + path);
        }

        closeBrowser();
    }
}