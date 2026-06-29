package tests;
import java.time.Duration;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import base.BaseTest;
import listeners.TestListener;
import pages.OrangeHRMPage;
import utils.ExcelUtils;
import utils.HandlingCaptcha;
import utils.ScreenshotUtils;
import utils.WaitUtils;

public class NavigationTest extends BaseTest {

    @Test
    public void navigationCommandsTest() {

        try {

            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
            // Open Bing
            driver.get("https://www.bing.com");
            TestListener.test.info("Opened Bing Website");
            WaitUtils.waitForPageLoad();
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver,"1_BingHomePage");
            OrangeHRMPage page = new OrangeHRMPage(driver);

            // Search Orange HRM
            page.searchOrangeHRM();
            TestListener.test.info("Searched Orange HRM Demo");
            wait.until(ExpectedConditions.titleContains("Orange"));
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver,"2_SearchResults");

            // Back Navigation
            driver.navigate().back();
            TestListener.test.info("Performed Back Navigation");
            WaitUtils.waitForPageLoad();
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver, "3_BackNavigation");

            // Refresh
            driver.navigate().refresh();
            TestListener.test.info("Page Refreshed");
            WaitUtils.waitForPageLoad();
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver, "4_RefreshPage");

            // Forward
            driver.navigate().forward();
            TestListener.test.info("Performed Forward Navigation");
            wait.until(ExpectedConditions.titleContains("Orange"));
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver, "5_ForwardNavigation");

            // Parent Window
            String parentWindow = driver.getWindowHandle();

            // New Tab
            driver.switchTo().newWindow(WindowType.TAB);

            // Open OrangeHRM
            driver.get("https://www.orangehrm.com/");
            TestListener.test.info("Opened OrangeHRM Website");
            WaitUtils.waitForPageLoad();
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver, "6_OrangeHRMHome");

            // New Page Object
            page = new OrangeHRMPage(driver);

            // Cookie
            page.clickCookie();

            // Contact Sales
            page.clickContactSales();
            TestListener.test.info("Opened Contact Sales Page");
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver, "7_ContactSalesPage");

            // Fill Form
            page.fillForm(
                    ExcelUtils.getData(1, 0),
                    ExcelUtils.getData(1, 1),
                    ExcelUtils.getData(1, 2),
                    ExcelUtils.getData(1, 3),
                    ExcelUtils.getData(1, 4),
                    ExcelUtils.getData(1, 5),
                    ExcelUtils.getData(1, 6)

            );

            TestListener.test.info("Form Filled Successfully");
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver, "8_FormFilled");

            // CAPTCHA
            String xpath = "//*[@id='Nocaptcha-Form_getForm_Captcha']/div/div/iframe";
            boolean solved = HandlingCaptcha.performCaptcha(driver, xpath, 2, 60);
            if (!solved) {
                throw new RuntimeException("Captcha Not Solved");
            }

            TestListener.test.info("CAPTCHA Solved");
            ScreenshotUtils.captureScreenshot(driver, "9_CaptchaSolved");

            // Submit
            page.submitForm();
            TestListener.test.info("Form Submitted");
            WaitUtils.slowExecution();
            ScreenshotUtils.captureScreenshot(driver, "10_FormSubmitted");

            // Close Current Tab
            driver.close();

            // Switch Back
            driver.switchTo().window(parentWindow);
            ScreenshotUtils.captureScreenshot(driver, "11_PreviousTab");
            TestListener.test.info("Returned To Previous Tab");
            System.out.println("Returned to previous tab");
        }

        catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}