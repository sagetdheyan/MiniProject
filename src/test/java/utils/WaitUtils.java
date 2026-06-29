package utils;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseTest;

public class WaitUtils {

    // Explicit Wait
    public static void waitForElement(WebElement element) {
        WebDriverWait wait = new WebDriverWait(BaseTest.driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Wait for Page Load
    public static void waitForPageLoad() {
        JavascriptExecutor js = (JavascriptExecutor) BaseTest.driver;
        while (!js.executeScript("return document.readyState").toString().equals("complete")) {
        }
    }

    // Slow Execution for Visibility
    public static void slowExecution() {
        Actions action = new Actions(BaseTest.driver);
        action.pause(Duration.ofSeconds(2)).perform();
    }
}