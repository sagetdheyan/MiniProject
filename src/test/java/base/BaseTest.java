package base;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    public static WebDriver driver;
    @Parameters("browser")
    @BeforeClass
    public void setup(String browser) {

        // Chrome Browser
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }

        // Edge Browser
        else if (browser.equalsIgnoreCase("edge")) {
            // Edge Driver Path
            System.setProperty("webdriver.edge.driver", "C:\\Drivers\\msedgedriver.exe");
            driver = new EdgeDriver();
        }

        // Maximize Browser
        driver.manage().window().maximize();
        // Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}