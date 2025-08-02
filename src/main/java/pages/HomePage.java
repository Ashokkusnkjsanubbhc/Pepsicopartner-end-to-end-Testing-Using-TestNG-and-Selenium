package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private static WebDriver driver;
    private WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private By searchIcon = By.xpath("//*[@id=\"main\"]/header/div[2]/nav[2]/div/div[2]/div[3]/ul/li[2]/div/div[1]/div/div/div/div/form/div/input"); // Click to open search bar
    private By searchInput = By.cssSelector("#main > header > div.js-header-menu.navbar-fixed-top > nav.navigation.navigation--middle.js-navigation--middle > div > div.desktop__nav.hidden-xs.hidden-sm > div.nav__right.col-sm-9.col-xs-6.hidden-xs.hidden-sm.col-md-9.col-lg-10 > ul > li:nth-child(2) > div > div.nav__left.no-space.col-sm-5.col-md-5.col-lg-7 > div > div > div > div > form > div > input");
    private By suggestionList = By.cssSelector("#ui-id-28 > a > div.ac-prod-data");

    public void openSearch() {
        WebElement icon = wait.until(ExpectedConditions.elementToBeClickable(searchIcon));
        icon.click();
    }

    public boolean isSearchInputVisible() {
        openSearch(); // make sure it's opened
        return wait.until(ExpectedConditions.visibilityOfElementLocated(getSearchInput())).isDisplayed();
    }

    public void enterSearchText(String text) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(getSearchInput()));
        input.clear();
        input.sendKeys(text);
    }

    public boolean isSuggestionDisplayed() {
        List<WebElement> suggestions = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(suggestionList));
        return !suggestions.isEmpty();
    }

    public void clickFirstSuggestion() {
        List<WebElement> suggestions = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(suggestionList));
        if (!suggestions.isEmpty()) {
            suggestions.get(0).click();
        }
    }

    public void clearSearchInput() {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(getSearchInput()));
        input.clear();
    }
    
 // HomePage.java

    private static By becomeCustomerBtn = By.xpath("//*[@id='main']/header/div[2]/nav[2]/div/div[2]/div[3]/ul/li[2]/div/div[2]/div[2]/div/a");

    public static boolean isBecomeCustomerClickable() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(becomeCustomerBtn));
        return element.isDisplayed();
    }
 // HomePage.java

    private static By pepsiLogo = By.xpath("//*[@id=\"main\"]/header/div[2]/nav[2]/div/div[2]/div[2]/div/div/div[1]/div/a/img");
    private static By loginRegisterLink = By.xpath("//*[@id=\"loginDown\"]");

    public static boolean isPepsiLogoClickable() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(pepsiLogo));
        return logo.isDisplayed();
    }

    public static boolean isLoginRegisterClickable() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement login = wait.until(ExpectedConditions.elementToBeClickable(loginRegisterLink));
        return login.isDisplayed();
    }
    public void openContactUsDirectly() {
        try {
            String url = "https://www.pepsicopartners.com/pepsico/en/USD/contact";
            driver.navigate().to(url);
            System.out.println("Navigated to Contact Us page: " + url);
        } catch (Exception e) {
            System.out.println("Failed to open Contact Us page: " + e.getMessage());
        }
    }

	public By getSearchInput() {
		return searchInput;
	}

	public void setSearchInput(By searchInput) {
		this.searchInput = searchInput;
	}

	
   
}