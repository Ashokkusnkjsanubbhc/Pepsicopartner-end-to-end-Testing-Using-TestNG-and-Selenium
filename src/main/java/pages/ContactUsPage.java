package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Page Object Model for the "Contact Us" page.
 * Provides methods to interact with form fields, submit or cancel the form,
 * and retrieve or verify values and UI behaviors.
 */
public class ContactUsPage {

    private WebDriver driver;

    public ContactUsPage(WebDriver driver) {
        this.driver = driver;
    }

    // --------------------------- Locators ---------------------------

    private By nameInput = By.id("j_name");                         // Name field
    private By addressInput = By.id("j_address");                   // Address field
    private By phoneInput = By.id("j_telephone");                   // Phone number field
    private By emailInput = By.id("j_email");                       // Email field
    private By subjectDropdown = By.id("j_subject");                // Subject dropdown
    private By commentsInput = By.id("j_message");                  // Comments box

    private By submitBtn = By.xpath("//*[@id=\"submitForm\"]");     // Submit button
    private By cancelBtn = By.xpath("//*[@id=\"cancelSubmit\"]");   // Cancel button

    private By validationError = By.cssSelector(".field-validation-error"); // Form validation messages

    // --------------------------- Form Entry Methods ---------------------------

    /** Enters a name into the name input field. */
    public void enterName(String name) {
        driver.findElement(nameInput).sendKeys(name);
    }

    /** Enters an address into the address input field. */
    public void enterAddress(String address) {
        driver.findElement(addressInput).sendKeys(address);
    }

    /** Enters a phone number into the phone input field. */
    public void enterPhone(String phone) {
        driver.findElement(phoneInput).sendKeys(phone);
    }

    /** Enters an email into the email input field. */
    public void enterEmail(String email) {
        driver.findElement(emailInput).sendKeys(email);
    }

    /** Selects a subject option from the dropdown by visible text. */
    public void selectSubject(String subject) {
        Select dropdown = new Select(driver.findElement(subjectDropdown));
        dropdown.selectByVisibleText(subject);
    }

    /** Enters a comment into the comments text area. */
    public void enterComments(String comment) {
        driver.findElement(commentsInput).sendKeys(comment);
    }

    // --------------------------- Button Actions ---------------------------

    /** Clicks the Submit button. */
    public void clickSubmit() {
        driver.findElement(submitBtn).click();
    }

    /** Clicks the Cancel button. */
    public void clickCancel() {
        driver.findElement(cancelBtn).click();
    }

    // --------------------------- Form Field Getters ---------------------------

    /** Retrieves the value currently entered in the name field. */
    public String getNameValue() {
        return driver.findElement(nameInput).getAttribute("value");
    }

    /** Retrieves the value currently entered in the address field. */
    public String getAddressValue() {
        return driver.findElement(addressInput).getAttribute("value");
    }

    /** Retrieves the value currently entered in the phone field. */
    public String getPhoneValue() {
        return driver.findElement(phoneInput).getAttribute("value");
    }

    /** Retrieves the value currently entered in the email field. */
    public String getEmailValue() {
        return driver.findElement(emailInput).getAttribute("value");
    }

    /** Retrieves the selected subject from the dropdown. */
    public String getSelectedSubject() {
        Select dropdown = new Select(driver.findElement(subjectDropdown));
        return dropdown.getFirstSelectedOption().getText();
    }

    /** Returns a list of all options available in the subject dropdown. */
    public List<String> getSubjectOptions() {
        Select dropdown = new Select(driver.findElement(subjectDropdown));
        return dropdown.getOptions().stream().map(WebElement::getText).collect(Collectors.toList());
    }

    /** Retrieves the value currently entered in the comments field. */
    public String getCommentsValue() {
        return driver.findElement(commentsInput).getAttribute("value");
    }

    // --------------------------- Button Visibility & Validation ---------------------------

    /** Checks if the Submit button is visible. */
    public boolean isSubmitVisible() {
        return driver.findElement(submitBtn).isDisplayed();
    }

    /** Checks if the Submit button is enabled. */
    public boolean isSubmitEnabled() {
        return driver.findElement(submitBtn).isEnabled();
    }

    /** Checks if the Cancel button is visible. */
    public boolean isCancelVisible() {
        return driver.findElement(cancelBtn).isDisplayed();
    }

    /** Checks if any validation error messages are currently shown on the page. */
    public boolean isValidationErrorShown() {
        return !driver.findElements(validationError).isEmpty();
    }
}
