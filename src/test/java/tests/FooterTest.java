package tests;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.By;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.FooterPage;

public class FooterTest extends BaseTest {

    @Test
    public void testFooterLinksPresenceAndClick() {
        FooterPage footer = new FooterPage(driver);

        testLink(footer, footer.qaLink, "Q&A");
        testLink(footer, footer.contactUsLink, "Contact Us");
        testLink(footer, footer.usingTheSiteLink, "Using the Site");
        testLink(footer, footer.accessibilityLink, "Accessibility");
        testLink(footer, footer.termsOfServiceLink, "Terms of Service");
        testLink(footer, footer.privacyPolicyLink, "Privacy Policy");
        testLink(footer, footer.siteMapLink, "Site Map");
        testLink(footer, footer.aboutUsLink, "About Us");
    }

    private void testLink(FooterPage footer, By qaLink, String linkName) {
        try {
            footer.checkAndClickFooterLink(qaLink, linkName);
            System.out.println(":white_check_mark: PASS: " + linkName + " link is clickable and navigates correctly.");
        } catch (Exception e) {
            System.out.println(":x: FAIL: " + linkName + " link not found or not clickable.");
            System.out.println("Error: " + e.getMessage());
        } finally {
            driver.navigate().back(); // return to previous page regardless
        }
    }
}