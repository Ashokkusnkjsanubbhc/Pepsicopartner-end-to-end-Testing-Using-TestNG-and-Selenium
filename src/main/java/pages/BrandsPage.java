package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

/**
 * Page Object Model class for the Brands Page.
 * Handles banner validation, CTA interaction, sub-brand behavior, image loading, and layout structure.
 */
public class BrandsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public BrandsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // --------------------------- Locators ---------------------------

    // Banner
    private By bannerTitle = By.xpath("//h1[contains(@class, 'page-heading') and contains(text(), 'STARBUCKS')]");
    private By bannerImage = By.xpath("//div[contains(@class, 'banner')]//img[contains(@src, 'Starbucks-Banner-image')]");

    // Breadcrumbs
    private By breadcrumbs = By.xpath("//div[contains(@class,'breadcrumb')]//a");

    // Call-To-Actions
    private By partnerCTA = By.xpath("//a[contains(text(),'PARTNER WITH PEPSICO TODAY')]");
    private By viewAllProductsCTA = By.cssSelector("a.viewAllLinkBtn");

    // Sub-brand sections
    private By subBrandTiles = By.xpath("(//div[@class='brand-product-item']//a)[1]");
    private By subBrandTileCount = By.xpath("//div[@class='brand-product-item']");

    // Tips & Trends section
    private By tipsSection = By.xpath("//div[contains(@class,'tips-trends')]");
    private By tipsLearnMoreCTA = By.xpath("//div[contains(@class,'tips-trends')]//a[contains(text(),'Learn More')]");

    // Global navigation bar
    private By globalNavBar = By.xpath("//nav[@aria-label='User menu' and contains(@class, 'navigation--middle')]");

    // Brand introduction section
    private By brandIntro = By.cssSelector("div.content div.paradiv p.header");

    // Image checker
    private By allImages = By.xpath("//img");

    // CTA buttons and links
    private By ctas = By.xpath("//a[contains(@class,'cta')] | //button");

    // Footer
    private By footer = By.xpath("//footer");

    // --------------------------- Methods ---------------------------

    /**
     * Checks if the brand banner is visible on the page.
     */
    public boolean isBannerVisible() {
        try {
            WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(bannerTitle));
            return title.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Returns the number of breadcrumb links present on the page.
     */
    public int getBreadcrumbCount() {
        return driver.findElements(breadcrumbs).size();
    }

    /**
     * Clicks the "Partner with PepsiCo Today" CTA using JavaScript click.
     */
    public void clickPartnerCta() {
        WebElement cta = wait.until(ExpectedConditions.elementToBeClickable(partnerCTA));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cta);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cta);
    }

    /**
     * Scrolls to and clicks the "View All Products" button.
     */
    public void clickViewAllProducts() {
        WebElement viewAll = driver.findElement(viewAllProductsCTA);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", viewAll);
        wait.until(ExpectedConditions.elementToBeClickable(viewAll));
        viewAll.click();
    }

    /**
     * Returns the count of sub-brand clickable tiles.
     */
    public int getSubBrandCount() {
        return driver.findElements(subBrandTiles).size();
    }

    /**
     * Returns the count of sub-brand tile containers.
     */
    public int getSubBrandTileCount() {
        return driver.findElements(subBrandTileCount).size();
    }

    /**
     * Clicks a sub-brand tile by its index in the list.
     */
    public void clickSubBrandByIndex(int index) {
        List<WebElement> subBrands = driver.findElements(subBrandTiles);
        if (subBrands.size() > index) {
            subBrands.get(index).click();
        }
    }

    /**
     * Checks whether the "Tips & Trends" section is present.
     */
    public boolean isTipsSectionVisible() {
        return driver.findElements(tipsSection).size() > 0;
    }

    /**
     * Clicks the "Learn More" CTA inside the Tips section.
     */
    public void clickTipsLearnMore() {
        driver.findElement(tipsLearnMoreCTA).click();
    }

    /**
     * Checks if the global navigation bar is displayed.
     */
    public boolean isGlobalNavBarVisible() {
        try {
            WebElement nav = wait.until(ExpectedConditions.visibilityOfElementLocated(globalNavBar));
            return nav.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Verifies whether the brand introduction paragraph is visible.
     */
    public boolean isBrandIntroVisible() {
        return driver.findElements(brandIntro).size() > 0;
    }

    /**
     * Validates if all images on the page are fully loaded (complete and have width).
     */
    public boolean allImagesLoaded() {
        List<WebElement> images = driver.findElements(allImages);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        for (WebElement img : images) {
            boolean loaded = (Boolean) js.executeScript(
                    "return arguments[0].complete && arguments[0].naturalWidth > 0", img);
            if (!loaded) return false;
        }
        return true;
    }

    /**
     * Returns the count of all CTA buttons and links on the page.
     */
    public int getCtaCount() {
        return driver.findElements(ctas).size();
    }

    /**
     * Checks whether the page footer is visible.
     */
    public boolean isFooterVisible() {
        return driver.findElements(footer).size() > 0;
    }
}
