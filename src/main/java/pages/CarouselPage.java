package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;

/**
 * Page Object Model for the Carousel section.
 * Manages carousel interactions such as navigation, visibility checks,
 * auto-rotation validation, and content retrieval.
 */
public class CarouselPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public CarouselPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --------------------------- Locators ---------------------------

    private By carouselItems = By.cssSelector(".owl-item");                      // All carousel items
    private By activeItem = By.cssSelector(".owl-item.active");                 // Currently visible carousel item
    private By nextButton = By.cssSelector(".owl-next");                        // Next slide button
    private By prevButton = By.cssSelector(".owl-prev");                        // Previous slide button
    private By image = By.cssSelector(".js-responsive-image");                  // Slide image
    private By title = By.cssSelector(".carousel-banner-title");                // Slide title
    private By description = By.cssSelector(".carousel-banner-desc");           // Slide description
    private By readMoreLink = By.cssSelector(".carousel-banner-link");          // Read more CTA link

    // --------------------------- Methods ---------------------------

    /**
     * Returns the number of carousel items.
     */
    public int getCarouselItemCount() {
        return driver.findElements(carouselItems).size();
    }

    /**
     * Gets the title text of the currently active carousel item.
     */
    public String getActiveTitleText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeItem))
                   .findElement(title).getText().trim();
    }

    /**
     * Checks if the slide image is visible.
     */
    public boolean isImageVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(image)).isDisplayed();
    }

    /**
     * Checks if the slide title is visible.
     */
    public boolean isTitleVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).isDisplayed();
    }

    /**
     * Checks if the slide description is visible.
     */
    public boolean isDescriptionVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(description)).isDisplayed();
    }

    /**
     * Clicks the "Next" button to go to the next carousel slide.
     */
    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    /**
     * Clicks the "Previous" button to go to the previous carousel slide.
     */
    public void clickPrev() {
        wait.until(ExpectedConditions.elementToBeClickable(prevButton)).click();
    }

    /**
     * Waits until the carousel slide changes (based on title comparison).
     * @param previousTitle The title of the previous slide.
     */
    public void waitForSlideChange(String previousTitle) {
        wait.until(driver -> !getActiveTitleText().equals(previousTitle));
    }

    /**
     * Validates if the carousel is auto-rotating by waiting and checking for title change.
     * @param waitSec Number of seconds to wait between rotations.
     */
    public boolean isAutoRotating(int waitSec) throws InterruptedException {
        String first = getActiveTitleText();
        Thread.sleep(waitSec * 1000);
        return !first.equals(getActiveTitleText());
    }

    /**
     * Validates if the "Read More" link in the active slide is functional (visible and has valid href).
     */
    public boolean isReadMoreLinkWorking() {
        WebElement active = wait.until(ExpectedConditions.visibilityOfElementLocated(activeItem));
        try {
            WebElement link = active.findElement(readMoreLink);
            String href = link.getAttribute("href");
            return link.isDisplayed() && href != null && href.startsWith("http");
        } catch (NoSuchElementException e) {
            System.out.println("❌ Read More link not found in active slide.");
            return false;
        }
    }
}
