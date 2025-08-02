package tests;

import base.BaseTest;
import pages.HomePage;
import pages.MenuBarPage;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class PepsiCoPartnerFullFlowTest extends BaseTest {
	 private MenuBarPage menuBarPage;
    ExtentReports extent;
    ExtentTest test;
    private HomePage homePage;
    @BeforeTest
    public void setupExtent() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Project", "PepsiCoPartner Automation");
        extent.setSystemInfo("Tester", "Your Name");
    }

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
@Test(priority = 5)
    public void testBecomeCustomerButtonClickable() {
    	if(HomePage.isBecomeCustomerClickable()) {
    		System.out.println( "'Become a Customer' button is  clickable.");}
    	
        Assert.assertTrue(HomePage.isBecomeCustomerClickable(), "'Become a Customer' button is not clickable.");
    }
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
    @Test(priority = 6)
    public void testMenuItemsVisibilityAndClick() throws InterruptedException {
        for (By menu : menuBarPage.getAllMenus()) {
        	Thread.sleep(2000);
            Assert.assertTrue(menuBarPage.isMenuDisplayed(menu), "Menu not visible: " + menu);
            menuBarPage.clickMenu(menu);
            System.out.println("Clicked menu: " + menuBarPage.getMenuText(menu));
        }
    }
}