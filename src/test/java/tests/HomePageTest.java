package tests;
import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class HomePageTest {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.pepsicopartners.com/pepsico/en/USD/");
        homePage = new HomePage(driver);
    }

    @Test(priority = 1)
    public void testSearchBarVisibility() {
        Assert.assertTrue(homePage.isSearchInputVisible(), "Search input is not visible.");
    }

    @Test(priority = 2)
    public void testValidSearchSuggestions() throws InterruptedException {
        homePage.enterSearchText("Pepsi");
        Thread.sleep(2000);
        Assert.assertTrue(homePage.isSuggestionDisplayed(), "Suggestions not shown for 'Pepsi'.");
    }


 


   @Test (priority =3)
    public void testHomePageLoad() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        String readyState = js.executeScript("return document.readyState").toString();
        Assert.assertEquals(readyState, "complete", "Homepage did not load completely.");
    }
    @Test(priority = 4)
    public void testURLVerification() {
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(currentURL.contains("pepsicopartners.com"), "Incorrect URL loaded.");
    }
 // HomePageTest.java

    @Test(priority = 5)
    public void testBecomeCustomerButtonClickable() {
    	if(HomePage.isBecomeCustomerClickable()) {
    		System.out.println( "'Become a Customer' button is  clickable.");}
    	
        Assert.assertTrue(HomePage.isBecomeCustomerClickable(), "'Become a Customer' button is not clickable.");
    }
 // HomePageTest.java

    @Test(priority = 4)
    public void testPepsiLogoClickable() {
        if (homePage.isPepsiLogoClickable()) {
            System.out.println(":white_check_mark: PepsiCo logo is clickable.");
        } else {
            System.out.println(":x: PepsiCo logo is NOT clickable.");
        }
        Assert.assertTrue(homePage.isPepsiLogoClickable(), "PepsiCo logo is not clickable.");
    }

    @Test(priority = 5)
    public void testLoginRegisterClickable() {
        if (homePage.isLoginRegisterClickable()) {
            System.out.println(":white_check_mark: Login/Register link is clickable.");
        } else {
            System.out.println(":x: Login/Register link is NOT clickable.");
        }
        Assert.assertTrue(homePage.isLoginRegisterClickable(), "Login/Register link is not clickable.");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}