package listeners;
import com.aventstack.extentreports.*;
import org.testng.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import utils.ExtentManager;
import utils.ScreenshotUtil;

public class TestListener implements ITestListener {
    private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        test.set(extent.createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        WebDriver driver = getDriver(result);
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName() + "_PASS");
        test.get().pass("✅ Test Passed").addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = getDriver(result);
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName() + "_FAIL");
        test.get().fail(result.getThrowable()).addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        WebDriver driver = getDriver(result);
        String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getMethod().getMethodName() + "_SKIPPED");
        test.get().skip(result.getThrowable()).addScreenCaptureFromPath(screenshotPath);
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }

    private WebDriver getDriver(ITestResult result) {
        Object currentClass = result.getInstance();
        try {
            return (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver").get(currentClass);
        } catch (Exception e) {
            throw new WebDriverException("Could not fetch WebDriver from test class", e);
        }
    }
}
