package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

 
    // With these:
    private By firstProduct = By.cssSelector("div.product-item");
    private By allProducts = By.cssSelector("div.product-item");

    public boolean isProductClickable() {
        try {
            WebElement product = wait.until(ExpectedConditions.elementToBeClickable(firstProduct));
            product.click();
            return true;
        } catch (Exception e) {
            System.out.println("❌ Product is not clickable: " + e.getMessage());
            return false;
        }
    }


    public boolean scrollToProduct() {
        try {
            // Wait until at least one product item is present
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(allProducts, 0));

            // Get the first product and scroll to it
            WebElement first = driver.findElements(allProducts).get(0);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", first);
            return true;
        } catch (Exception e) {
            System.out.println("❌ Error in scrollToProduct: " + e.getMessage());
            return false;
        }
    }


    public boolean isProductContainerEnabled() {
        return driver.findElement(firstProduct).isEnabled();
    }

    public boolean hoverOverProduct() {
        WebElement product = driver.findElement(firstProduct);
        new Actions(driver).moveToElement(product).perform();
        return true;
    }

    public boolean hasAtLeastOneProduct() {
        List<WebElement> products = driver.findElements(allProducts);
        return products.size() > 0;
    }

    public boolean isTitleCorrect() {
        return driver.getTitle().toLowerCase().contains("beverages");
    }

    public boolean scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        return true;
    }
    public boolean isProductVisible() {
        try {
            List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.cssSelector("#main-content > div.mainContainer.container.plpPage > div.searchResultContainer > div.grid-results-container > div > div > div.product__listing.product__grid > div.row.margin-x-offset-5.productRow.js-result-container > div:nth-child(1) > div > a > img")
                )
            );
            boolean visible = !products.isEmpty() && products.get(0).isDisplayed();
            if (!visible) {
                System.out.println(" No visible products found or changed page layout.");
            }
            return visible;
        } catch (Exception e) {
            System.out.println(" Timeout waiting for products to appear: " + e.getMessage());
            return false;
        }
    }

}
