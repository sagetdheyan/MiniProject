package utils;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUtils {

    public static void captureScreenshot(
            WebDriver driver,
            String fileName) {

        try {
            // Create Screenshots Folder
            File folder = new File("./Screenshots");
            if (!folder.exists()) {
                folder.mkdir();
            }

            // Take Screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            File destination = new File("./Screenshots/" + fileName + ".png");
            FileHandler.copy(source, destination);
            System.out.println("Screenshot Saved Successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}