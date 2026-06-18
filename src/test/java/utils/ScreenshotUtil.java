package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

   
    private static final String path =
    		 System.getProperty("user.dir") + "/Screenshots/screenshot.png";

  
    public static String captureScreenshot(WebDriver driver, String name) {

        try {
            
            new File(path).mkdirs();

            String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

          
            String filePath = path + name.replaceAll("[^a-zA-Z0-9]", "_") + "_" + time + ".png";

         
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);


            Files.copy(src.toPath(), new File(filePath).toPath());

            return filePath;

        } catch (Exception e) {
            return null;
        }
    }
    public static byte[] getScreenshot(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}