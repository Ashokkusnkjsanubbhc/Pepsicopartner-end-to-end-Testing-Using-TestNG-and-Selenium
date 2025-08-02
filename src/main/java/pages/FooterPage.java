package pages;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object Model for the Footer section.
 * Provides methods to scroll to footer and interact with footer links safely,
 * including handling new tabs/windows opened on link clicks.
 */
public class FooterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public FooterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // =================== Footer Link Locators ===================
    public By qaLink = By.xpath("//*[@id='main']//footer//ul/li[1]/a");
    public By contactUsLink = By.xpath("//*[@id='main']//footer//ul/li[2]/a");
    public By usingTheSiteLink = By.xpath("//*[@id='main']//footer//ul/li[3]/a");
    public By accessibilityLink = By.xpath("//*[@id='main']//footer//ul/li[4]/a");
    public By termsOfServiceLink = By.xpath("//*[@id='main']//footer//ul/li[5]/a");
    public By privacyPolicyLink = By.xpath("//*[@id='main']//footer//ul/li[6]/a");
    public By siteMapLink = By.xpath("//*[@id='main']//footer//ul/li[7]/a");
    public By aboutUsLink = By.xpath("//*[@id='main']//footer//ul/li[8]/a");

    // =================== Private Helper Methods ===================

    /**
     * Scrolls the viewport to the bottom of the page to make the footer visible.
     */
    private void scrollToFooter() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // =================== Public Methods ===================

    /**
     * Checks if the footer link specified by the locator is displayed,
     * clicks it if present, and handles any new tab opened by closing it and switching back.
     *
     * @param locator Locator for the footer link element.
     * @param linkName Friendly name of the link used for logging.
     */
    public void checkAndClickFooterLink(By locator, String linkName) {
        try {
            scrollToFooter();

            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

            if (element.isDisplayed()) {
                System.out.println(linkName + " is present.");

                // Get current window handle before clicking
                String originalWindow = driver.getWindowHandle();

                element.click();
                System.out.println("Clicked on " + linkName + " successfully.");

                // Wait for any new window/tab to open (max 5 seconds)
                wait.until(driver -> driver.getWindowHandles().size() > 1 || driver.getWindowHandle().equals(originalWindow));

                Set<String> allWindows = driver.getWindowHandles();

                if (allWindows.size() > 1) {
                    // Close the newly opened tab/window and switch back
                    for (String window : allWindows) {
                        if (!window.equals(originalWindow)) {
                            driver.switchTo().window(window);
                            driver.close();
                            System.out.println("Closed new tab: " + window);
                        }
                    }
                    driver.switchTo().window(originalWindow);
                    System.out.println("Switched back to original window.");
                }

            } else {
                System.out.println(linkName + " is NOT visible.");
            }
        } catch (TimeoutException toe) {
            System.out.println("Timed out waiting for " + linkName + ": " + toe.getMessage());
        } catch (NoSuchElementException nsee) {
            System.out.println("Could not find " + linkName + ": " + nsee.getMessage());
        } catch (Exception e) {
            System.out.println("Failed to find/click " + linkName + ": " + e.getMessage());
        }
    }
}
