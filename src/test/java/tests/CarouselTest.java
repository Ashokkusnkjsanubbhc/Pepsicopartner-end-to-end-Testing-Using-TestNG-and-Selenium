package tests;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CarouselPage;

public class CarouselTest extends BaseTest {
    private CarouselPage carouselPage;

    @BeforeMethod
    public void initCarouselPage() {
        driver.get("https://www.pepsicopartners.com/");
        carouselPage = new CarouselPage(driver);
    }

    @Test
    public void test02_nextButtonNavigatesToNextSlide() {
        String oldTitle = carouselPage.getActiveTitleText();
        carouselPage.clickNext();
        carouselPage.waitForSlideChange(oldTitle);
        String newTitle = carouselPage.getActiveTitleText();
        if (!newTitle.equals(oldTitle)) {
            System.out.println(":white_check_mark: test02 Passed: Next slide is different from previous");
        } else {
            System.out.println(":x: test02 Failed: Slide did not change after clicking next");
        }
        Assert.assertNotEquals(newTitle, oldTitle);
    }

  

    @Test
    public void test05_readMoreLinkVisibleAndValid() {
        boolean valid = carouselPage.isReadMoreLinkWorking();
        System.out.println(valid ? ":white_check_mark: test05 Passed: Read more link is visible and working" : ":x: test05 Failed: Read more link is not valid or missing");
        Assert.assertTrue(valid);
    }

   
    @Test
    public void test07_multipleNextClicksCycleThroughSlides() {
        String initial = carouselPage.getActiveTitleText();
        carouselPage.clickNext();
        carouselPage.waitForSlideChange(initial);
        carouselPage.clickNext();
        String title = carouselPage.getActiveTitleText();
        System.out.println(!title.equals(initial) ? ":white_check_mark: test07 Passed: Slides changed after multiple next clicks" : ":x: test07 Failed: Slides did not change");
        Assert.assertNotEquals(title, initial);
    }

   
    @Test
    public void test09_readMoreLinkContainsURL() {
        boolean valid = carouselPage.isReadMoreLinkWorking();
        System.out.println(valid ? ":white_check_mark: test09 Passed: Read more link has valid URL" : ":x: test09 Failed: Invalid or missing URL in read more link");
        Assert.assertTrue(valid);
    }

    @Test
    public void test10_carouselNextButtonIsClickable() {
        try {
            carouselPage.clickNext();
            System.out.println(":white_check_mark: test10 Passed: Next button clicked successfully");
            Assert.assertTrue(true);
        } catch (Exception e) {
            System.out.println(":x: test10 Failed: Exception while clicking next button: " + e.getMessage());
            Assert.fail("Failed to click next button");
        }
    }
}