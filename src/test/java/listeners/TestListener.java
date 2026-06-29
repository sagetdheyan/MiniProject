package listeners;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import base.BaseTest;
import utils.ExtentManager;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {
    // Extent Report Object
    ExtentReports extent = ExtentManager.getReport();
    // Test Object
    public static ExtentTest test;
    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
        test.info("Test Execution Started");
        System.out.println("Test Started");
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test Passed Successfully");
        System.out.println("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail(result.getThrowable());
        // Screenshot
        ScreenshotUtils.captureScreenshot(BaseTest.driver, result.getName());
        // Attach Screenshot
        try {
            test.addScreenCaptureFromPath("./Screenshots/" + result.getName() + ".png");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Test Failed");
    }

    @Override
    public void onFinish(
            ITestContext context) {
        // Generate Report
        extent.flush();
        System.out.println("Extent Report Generated");
    }
}
