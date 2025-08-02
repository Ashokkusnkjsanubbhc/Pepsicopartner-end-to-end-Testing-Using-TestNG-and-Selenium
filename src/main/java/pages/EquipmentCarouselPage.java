package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

/**
 * Page Object Model for the Equipment Carousel page.
 * Provides methods to interact with carousel items, navigation arrows,
 * CTA buttons, video buttons, indicators, footer sections, and contact button.
 */
public class EquipmentCarouselPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public EquipmentCarouselPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // =================== Locators ===================

    private By carouselContainer = By.xpath("//div[contains(@class,'carousel__component--carousel')]");

    private By nextArrow = By.xpath("//div[contains(@class,'owl-next')]");
    private By prevArrow = By.xpath("//div[contains(@class,'owl-prev')]");

    private By equipmentName = By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//div[contains(@class,'carousel-banner-title')]");
    private By equipmentDescription = By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//div[contains(@class,'carousel-banner-desc')]");
    private By equipmentImage = By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//img[contains(@class,'js-responsive-image')]");
    private By equipmentCTA = By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//a[contains(@class,'carousel-banner-link')]");
    private By videoButton = By.xpath("//div[contains(@class,'owl-item') and contains(@class,'active')]//a[contains(@class,'carousel-banner-play')]");

    private By indicators = By.xpath("//div[contains(@class,'owl-dots')]//button");
    private By activeIndicator = By.xpath("//div[contains(@class,'owl-dots')]//button[contains(@class,'active')]");

    private By contactUsButton = By.cssSelector(".js-redirect-equipment-contact");

    // Footer related locators
    private By footerContainer = By.tagName("footer");

    private By serviceAdvantageSection = By.xpath("//h2[normalize-space()='Service Advantage']/ancestor::div[contains(@class,'row')]");
    private By fountainSection = By.xpath("//h2[normalize-space()='Fountain']/ancestor::div[contains(@class,'row')]");
    private By coolersCarousel = By.xpath("//h2[normalize-space()='Coolers']/ancestor::div[contains(@class,'row')]");
    private By vendorsCarousel = By.xpath("//h2[normalize-space()='Vendors']/ancestor::div[contains(@class,'row')]");
    private By urnsCarousel = By.xpath("//h2[normalize-space()='Urns']/ancestor::div[contains(@class,'row')]");
    private By quikPickCarousel = By.xpath("//h2[contains(normalize-space(),'Quik Pick')]/ancestor::div[contains(@class,'row')]");

    private String[] footerLabels = {
            "FAQs", "CONTACT US", "USING THIS SITE", "ACCESSIBILITY",
            "TERMS OF SERVICE", "PRIVACY POLICY", "SITE MAP", "ABOUT US"
    };

    // =================== Carousel Methods ===================

    /** Checks if the carousel container is visible. */
    public boolean isCarouselVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(carouselContainer)).isDisplayed();
    }

    /** Checks if both navigation arrows (next and previous) are visible. */
    public boolean isNavigationArrowsVisible() {
        return driver.findElement(nextArrow).isDisplayed() && driver.findElement(prevArrow).isDisplayed();
    }

    /** Gets the name/title of the currently active equipment slide. */
    public String getActiveEquipmentName() {
        return driver.findElement(equipmentName).getText();
    }

    /** Gets the description text of the currently active equipment slide. */
    public String getActiveEquipmentDescription() {
        return driver.findElement(equipmentDescription).getText();
    }

    /** Gets the source URL of the currently active equipment image. */
    public String getActiveImageSrc() {
        return driver.findElement(equipmentImage).getAttribute("src");
    }

    /** Clicks the Next arrow button on the carousel. */
    public void clickNextArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(nextArrow)).click();
    }

    /** Clicks the Previous arrow button on the carousel. */
    public void clickPrevArrow() {
        wait.until(ExpectedConditions.elementToBeClickable(prevArrow)).click();
    }

    /** Clicks the Call-To-Action (CTA) button on the active equipment slide. */
    public void clickEquipmentCTA() {
        wait.until(ExpectedConditions.elementToBeClickable(equipmentCTA)).click();
    }

    /** Checks if the equipment image src attribute has changed from the old value. */
    public boolean isImageChanged(String oldSrc) {
        wait.until(ExpectedConditions.not(ExpectedConditions.attributeToBe(equipmentImage, "src", oldSrc)));
        return !getActiveImageSrc().equals(oldSrc);
    }

    /** Checks if the current browser URL has changed from the old URL. */
    public boolean isCurrentUrlChanged(String oldUrl) {
        return !driver.getCurrentUrl().equals(oldUrl);
    }

    /** Checks if the CTA button is visible and enabled for interaction. */
    public boolean isCTABtnVisibleAndClickable() {
        WebElement cta = wait.until(ExpectedConditions.visibilityOfElementLocated(equipmentCTA));
        return cta.isDisplayed() && cta.isEnabled();
    }

    /** Checks if the video play button is present in the active slide. */
    public boolean isVideoButtonPresent() {
        return !driver.findElements(videoButton).isEmpty();
    }

    /** Clicks the video play button if present. */
    public void clickVideoButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(videoButton));
        btn.click();
    }

    /** Returns the total number of indicator dots on the carousel. */
    public int getTotalIndicators() {
        return driver.findElements(indicators).size();
    }

    /** Returns the currently active indicator WebElement. */
    public WebElement getActiveIndicator() {
        return driver.findElement(activeIndicator);
    }

    /** Clicks on an indicator dot by its index (zero-based). */
    public void clickIndicatorByIndex(int index) {
        List<WebElement> dots = driver.findElements(indicators);
        if (index >= 0 && index < dots.size()) {
            wait.until(ExpectedConditions.elementToBeClickable(dots.get(index))).click();
        }
    }

    /** Gets the CSS class attribute of the active indicator dot. */
    public String getActiveIndicatorClass() {
        return getActiveIndicator().getAttribute("class");
    }

    /** Returns the active slide's CTA button as a clickable WebElement. */
    public WebElement getActiveSlideCTAButton() {
        By ctaSelector = By.cssSelector(".owl-item.active a.carousel-banner-link");
        return new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.elementToBeClickable(ctaSelector));
    }

    // =================== Contact Button Methods ===================

    /** Returns the Contact Us button WebElement on the equipment page. */
    public WebElement getContactUsButton() {
        return wait.until(ExpectedConditions.elementToBeClickable(contactUsButton));
    }

    /** Checks if the Contact Us button is visible. */
    public boolean isContactUsButtonVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(contactUsButton)).isDisplayed();
    }

    /** Checks if the Contact Us button is clickable (enabled). */
    public boolean isContactUsButtonClickable() {
        return wait.until(ExpectedConditions.elementToBeClickable(contactUsButton)).isEnabled();
    }

    // =================== Footer Methods ===================

    /** Returns the footer container WebElement. */
    public WebElement getFooterContainer() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(footerContainer));
    }

    /** Checks if the footer is visible by scrolling down and verifying its presence. */
    public boolean isFooterVisible() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        return getFooterContainer().isDisplayed();
    }

    /** Checks if a specific footer label text is present in the footer. */
    public boolean isFooterLabelPresent(String label) {
        return getFooterContainer().getText().toUpperCase().contains(label.toUpperCase());
    }

    /** Returns the expected footer labels as a String array. */
    public String[] getExpectedFooterLabels() {
        return footerLabels;
    }

    // =================== Specific Carousel Sections Visibility ===================

    /** Checks if the Service Advantage carousel section is visible. */
    public boolean isServiceAdvantageCarouselVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(serviceAdvantageSection)).isDisplayed();
    }

    /** Checks if the Fountain carousel section is visible. */
    public boolean isFountainCarouselVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(fountainSection)).isDisplayed();
    }

    /** Checks if the Coolers carousel section is visible. */
    public boolean isCoolersCarouselVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(coolersCarousel)).isDisplayed();
    }

    /** Checks if the Vendors carousel section is visible. */
    public boolean isVendorsCarouselVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vendorsCarousel)).isDisplayed();
    }

    /** Checks if the Urns carousel section is visible. */
    public boolean isUrnsCarouselVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(urnsCarousel)).isDisplayed();
    }

    /** Checks if the Quik Pick carousel section is visible. */
    public boolean isQuikPickCarouselVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(quikPickCarousel)).isDisplayed();
    }
}
