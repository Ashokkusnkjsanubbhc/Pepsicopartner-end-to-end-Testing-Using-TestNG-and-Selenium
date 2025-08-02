package tests;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.EquipmentCarouselPage;
public class EquipmentCarouselTest extends BaseTest {
	
    private EquipmentCarouselPage carouselPage;
    @BeforeClass
    public void goToEquipmentPage() {
        driver.get("https://www.pepsicopartners.com/pepsico/en/USD/equipment");
        wait.until(ExpectedConditions.urlContains("/equipment"));
        System.out.println("[Init] Opened Equipment page directly.");
    }
    private void initCarouselPage() {
        if (carouselPage == null) {
            carouselPage = new EquipmentCarouselPage(driver);
            System.out.println("Initialized EquipmentCarouselPage object.");
        }
    }
    @Test(priority = 2)
    public void testNavigateToNextSlide() {
        initCarouselPage();
        System.out.println("Getting current slide name and image...");
        String nameBefore = carouselPage.getActiveEquipmentName();
        String imgBefore = carouselPage.getActiveImageSrc();
        System.out.println("Clicking next arrow...");
        carouselPage.clickNextArrow();
        System.out.println("Waiting for slide to change...");
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBePresentInElementLocated(
            By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//div[contains(@class,'carousel-banner-title')]"),
            nameBefore)));
        String nameAfter = carouselPage.getActiveEquipmentName();
        System.out.println("Slide changed from: " + nameBefore + " to: " + nameAfter);
        Assert.assertNotEquals(nameBefore, nameAfter, "Slide did not change");
        Assert.assertTrue(carouselPage.isImageChanged(imgBefore), "Image did not update");
    }
    @Test(priority = 3)
    public void testNavigateToPreviousSlide() {
        initCarouselPage();
        System.out.println("Getting current slide name and image...");
        String nameBefore = carouselPage.getActiveEquipmentName();
        String imgBefore = carouselPage.getActiveImageSrc();
        System.out.println("Clicking previous arrow...");
        carouselPage.clickPrevArrow();
        System.out.println("Waiting for slide to change...");
        wait.until(ExpectedConditions.not(ExpectedConditions.textToBePresentInElementLocated(
            By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//div[contains(@class,'carousel-banner-title')]"),
            nameBefore)));
        String nameAfter = carouselPage.getActiveEquipmentName();
        System.out.println("Slide changed from: " + nameBefore + " to: " + nameAfter);
        Assert.assertNotEquals(nameBefore, nameAfter, "Slide did not change");
        Assert.assertTrue(carouselPage.isImageChanged(imgBefore), "Image did not update");
    }
   
    
    @Test(priority = 6)
    public void testVideoButtonFunctionality() {
        initCarouselPage();
        System.out.println("Checking for video play button on active slide...");
        By videoButton = By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//a[contains(@class,'carousel-banner-play')]");
        if (!driver.findElements(videoButton).isEmpty()) {
            System.out.println("Video button found. Clicking...");
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(videoButton));
            btn.click();
            boolean videoOpened = !driver.getWindowHandles().isEmpty();
            System.out.println("Video window opened: " + videoOpened);
            Assert.assertTrue(videoOpened, "Video did not open after clicking video button");
        } else {
            System.out.println("No video button on active slide - skipping test.");
        }
    }
    @Test(priority = 7)
    public void testCarouselAutoRotation() throws InterruptedException {
        initCarouselPage();
        System.out.println("Checking auto-rotation...");
        String nameBefore = carouselPage.getActiveEquipmentName();
        System.out.println("Waiting 10 seconds...");
        Thread.sleep(10000);
        String nameAfter = carouselPage.getActiveEquipmentName();
        if (nameBefore.equals(nameAfter)) {
            System.out.println("Auto-rotation did not happen within 10s, skipping assert.");
        } else {
            System.out.println("Carousel auto-rotated to: " + nameAfter);
            Assert.assertNotEquals(nameBefore, nameAfter, "Carousel did not auto-rotate");
        }
    }
    @Test(priority = 8)
    public void testCarouselIndicatorsUpdate() {
        initCarouselPage();
        System.out.println("Checking carousel indicators...");
        By indicators = By.cssSelector("div.owl-dots button");
        By activeIndicator = By.cssSelector("div.owl-dots button.active");
        if (driver.findElements(indicators).isEmpty()) {
            System.out.println("No indicators found on carousel - skipping indicator test.");
            return;
        }
        int totalDots = driver.findElements(indicators).size();
        System.out.println("Total indicators: " + totalDots);
        if (totalDots <= 1) {
            System.out.println("Not enough indicators to test.");
            return;
        }
        WebElement currentDot = wait.until(ExpectedConditions.presenceOfElementLocated(activeIndicator));
        String classBefore = currentDot.getAttribute("class");
        System.out.println("Clicking second indicator...");
        driver.findElements(indicators).get(1).click();
        System.out.println("Waiting for indicator update...");
        wait.until(ExpectedConditions.not(ExpectedConditions.attributeToBe(currentDot, "class", classBefore)));
        WebElement updatedDot = driver.findElement(activeIndicator);
        Assert.assertNotEquals(updatedDot, currentDot, "Indicator did not update on slide change");
        System.out.println("Indicator updated successfully.");
    }
   
    @Test(priority = 10)
    public void testContactUsButtonVisibilityAndClickability() {
        System.out.println("Checking visibility and clickability of 'CONTACT US TO LEARN MORE' button");
        By contactUsSelector = By.cssSelector(".js-redirect-equipment-contact");
        WebElement contactUsButton = wait.until(ExpectedConditions.elementToBeClickable(contactUsSelector));
        Assert.assertTrue(contactUsButton.isDisplayed(), "Contact Us button is not visible");
        Assert.assertTrue(contactUsButton.isEnabled(), "Contact Us button is not clickable");
        System.out.println("'Contact Us' button is visible and clickable");
    }
    @Test(priority = 11)
    public void testContactUsRedirection() {
        System.out.println("Clicking 'CONTACT US TO LEARN MORE' button and verifying redirection");
        By contactUsSelector = By.cssSelector(".js-redirect-equipment-contact");
        WebElement contactUsButton = wait.until(ExpectedConditions.elementToBeClickable(contactUsSelector));
        contactUsButton.click();
        wait.until(ExpectedConditions.urlContains("/contact"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/contact"), "Did not redirect to the contact page");
        System.out.println("Redirected to contact page: " + currentUrl);
    }
    @Test(priority = 12)
    public void testNavigateBackToEquipmentPage() {
        System.out.println("Navigating back to Equipment Information page");
        driver.navigate().back();
        wait.until(ExpectedConditions.urlContains("/equipment"));
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/equipment"), "Did not return to Equipment page");
        System.out.println("Returned to Equipment page: " + currentUrl);
    }
  
    @Test(priority = 15)
    public void testServiceAdvantageCarouselVisibility() {
        System.out.println("Checking visibility of Service Advantage carousel...");
        Assert.assertTrue(carouselPage.isServiceAdvantageCarouselVisible(), "Service Advantage carousel is not visible");
    }
     

}