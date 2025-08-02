package tests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.ContactUsPage;
import pages.HomePage;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ContactUsTest extends BaseTest {

    private ContactUsPage contactUs;

    @BeforeMethod
    public void openForm() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        homePage.openContactUsDirectly();
        Thread.sleep(1000);
        contactUs = new ContactUsPage(driver);
    }

    @Test(priority = 1)
    public void testFormSubmission() throws InterruptedException {
        contactUs.enterName("Ashok");
        Thread.sleep(1000);
        contactUs.enterAddress("123 Main St, Chennai");
        Thread.sleep(1000);
        contactUs.enterPhone("9876543210");
        Thread.sleep(1000);
        contactUs.enterEmail("ashok@example.com");
        Thread.sleep(1000);
        contactUs.enterComments("This is a test comment.");
        Thread.sleep(1000);
        contactUs.clickSubmit();
        Thread.sleep(1000);
        System.out.println("Form submitted successfully.");
    }
}