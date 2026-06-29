package utils;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingCaptcha {

    public static boolean performCaptcha(
            WebDriver driver,
            String xpath,
            int maxAttempts,
            int timeout) {

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
            // Locate Frame
            WebElement captchaFrame = driver.findElement(By.xpath(xpath));
            // Switch To Frame
            driver.switchTo().frame(captchaFrame);
            // Checkbox
            WebElement captchaCheckbox = driver.findElement(By.id("recaptcha-anchor"));
            captchaCheckbox.click();
            boolean solved = false;
            for (int i = 1; i <= maxAttempts; i++) {
                try {
                    System.out.println("Solve CAPTCHA manually");
                    wait.until(ExpectedConditions.attributeToBe(captchaCheckbox, "aria-checked", "true"));
                    System.out.println("CAPTCHA Solved");
                    solved = true;
                    break;
                } catch (Exception e) {
                    System.out.println("Retry CAPTCHA");
                }
            }
            driver.switchTo().defaultContent();
            return solved;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}