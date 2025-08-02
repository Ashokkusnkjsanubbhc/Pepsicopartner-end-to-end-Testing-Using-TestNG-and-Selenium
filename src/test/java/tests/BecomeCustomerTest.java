package tests;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import pages.BecomeCustomerPage;
import base.BaseTest;
import java.time.Duration;
import java.util.ArrayList;

public class BecomeCustomerTest {

    WebDriver driver;
    WebDriverWait wait;
    BecomeCustomerPage customerPage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0)); // Disable implicit wait
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        customerPage = new BecomeCustomerPage(driver);
    }

    @BeforeMethod
    public void goToForm() {
        driver.get("https://www.pepsicopartners.com/pepsico/en/USD/partner/leadgeneration");
        customerPage.waitForFormToLoad();
    }

    @Test(priority = 1)
    public void testEmptyZip() {
        fillForm("No", "Zip", "Zip Inc", "Nashville", "TN", "", "zipless@nowhere.com", "1234567890", "Retail", "USA");
        customerPage.clickSubmit();
        assert customerPage.hasValidationErrors();
    }

    // ====================== :wrench: Utility Method ======================
    private void fillForm(String firstName, String lastName, String bizName, String city, String state,
                          String zip, String email, String phone, String bizType, String country) {
        if (!bizType.isEmpty()) customerPage.selectBusinessType(bizType);
        customerPage.enterContactName(firstName + " " + lastName);
        customerPage.enterBusinessName(bizName);
        customerPage.enterBusinessAddress("123 Street");
        customerPage.enterCity(city);
        customerPage.enterState(state);
        customerPage.enterZip(zip);
        customerPage.enterCountry(country);
        customerPage.enterPhone(phone);
        customerPage.enterEmail(email);
    }
    public void returnToForm() {
        try {
            Thread.sleep(1000); // Let the redirect start
            driver.navigate().to("https://www.pepsicopartners.com/pepsico/en/USD/register");
            new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfElementLocated(By.id("businessType")));
            System.out.println("[INFO] Returned to registration form.");
        } catch (Exception e) {
            System.out.println("[ERROR] Failed to return to form: " + e.getMessage());
        }
    }
    public void submitInNewTab() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.open();");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        
        // Switch to new tab
        driver.switchTo().window(tabs.get(1));
        driver.get("https://www.pepsicopartners.com/pepsico/en/USD/register");
       // fillAndSubmitForm(...); // your existing method
        
        // Close the new tab and switch back
        driver.close();
        driver.switchTo().window(tabs.get(0));
        driver.navigate().refresh(); // optional
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) driver.quit();
    }
    @AfterMethod
    public void delayBetweenTests() throws InterruptedException {
        Thread.sleep(500); // Half-second pause between tests
    }
}