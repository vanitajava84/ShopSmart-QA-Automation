
package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ExtentReportManager;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;

    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeMethod
    public void setUp(Method method) {

        extent = ExtentReportManager.getInstance();
        test = extent.createTest(method.getName());

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--disable-features=PasswordManagerOnboarding");
        options.addArguments("--incognito");

        java.util.Map<String, Object> prefs = new java.util.HashMap<>();

        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (test != null) {
            if (result.getStatus() == ITestResult.SUCCESS) {
                test.pass("Test passed successfully");
            } else if (result.getStatus() == ITestResult.FAILURE) {
                test.fail(result.getThrowable());
            } else if (result.getStatus() == ITestResult.SKIP) {
                test.skip("Test was skipped");
            }
        }

        if (driver != null) {
            driver.quit();
        }

        if (extent != null) {
            extent.flush();
        }
    }
}
