package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BecomeCustomerPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public BecomeCustomerPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.js = (JavascriptExecutor) driver;
    }

    // Form locators
    private By businessType = By.id("businessType");
    private By contactName = By.id("leadGenerationForm_name");
    private By businessName = By.id("leadGenerationForm_businessName");
    private By businessAddress = By.id("leadGenerationForm_businessAdd");
    private By country = By.id("leadGenerationForm_country");
    private By city = By.id("leadGenerationForm_city");
    private By state = By.id("leadGenerationForm_state");
    private By zip = By.id("leadGenerationForm_zip");
    private By phone = By.id("leadGenerationForm_phone");
    private By email = By.id("leadGenerationForm_email");

    // ✅ Specific locators requested
    private By commentBox = By.xpath("//*[@id='leadGenerationForm_req']");
    private By pepsiCheckbox = By.xpath("//*[@id='listOfLobs0']");

    private By submitBtn = By.xpath("//button[@type='submit']");

    // ---------- Wait for form to load ----------
    public void waitForFormToLoad() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(businessType));
            System.out.println("[INFO] Form is ready.");
        } catch (Exception e) {
            System.out.println("[ERROR] Form did not load: " + e.getMessage());
        }
    }

    // ---------- Form interaction methods ----------
    public void selectBusinessType(String type) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(businessType));
        dropdown.click();
        dropdown.sendKeys(type);
    }

    public void enterContactName(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(contactName)).sendKeys(name);
    }

    public void enterBusinessName(String bName) {
        driver.findElement(businessName).sendKeys(bName);
    }

    public void enterBusinessAddress(String bAddress) {
        driver.findElement(businessAddress).sendKeys(bAddress);
    }

    public void enterCountry(String countryName) {
        driver.findElement(country).sendKeys(countryName);
    }

    public void enterCity(String cityName) {
        driver.findElement(city).sendKeys(cityName);
    }

    public void enterState(String stateName) {
        driver.findElement(state).sendKeys(stateName);
    }

    public void enterZip(String zipCode) {
        driver.findElement(zip).sendKeys(zipCode);
    }

    public void enterPhone(String phoneNum) {
        driver.findElement(phone).sendKeys(phoneNum);
    }

    public void enterEmail(String emailAddr) {
        driver.findElement(email).sendKeys(emailAddr);
    }

    // ✅ Enter comments in the text box (from xpath)
    public void enterComment(String text) {
        WebElement comment = wait.until(ExpectedConditions.elementToBeClickable(commentBox));
        scrollToElement(comment);
        comment.sendKeys(text);
    }

    // ✅ Select Pepsi checkbox (from xpath)
    public void selectPepsiBeverages() {
        WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(pepsiCheckbox));
        scrollToElement(checkbox);
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    // ---------- Submit Form ----------
    public void clickSubmit() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
            scrollToElement(btn);
            btn.click();
            System.out.println("[INFO] Submit clicked.");
        } catch (Exception e) {
            System.out.println("[ERROR] Could not click submit: " + e.getMessage());
        }
    }

    // ---------- Utilities ----------
    private void scrollToElement(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public boolean hasValidationErrors() {
        try {
            return driver.findElements(By.cssSelector(".error, .field-validation-error, .input-error")).size() > 0
                    || driver.findElements(By.xpath("//*[contains(text(),'required')]")).size() > 0;
        } catch (Exception e) {
            return true;
        }
    }
}
