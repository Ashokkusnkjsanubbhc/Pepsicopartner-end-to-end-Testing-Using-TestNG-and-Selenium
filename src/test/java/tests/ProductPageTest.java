package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import pages.ProductPage;

public class ProductPageTest extends BaseTest {
    private ProductPage productPage;
   
    @BeforeClass
    public void setUpProductPage() {
        driver.get("https://www.pepsicopartners.com/pepsico/en/USD/BEVERAGES/c/beverages?showProductListing=true");
        productPage = new ProductPage(driver);
    }
    @BeforeTest
    public void setupExtent() {
        ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Project", "PepsiCoPartner Automation");
        extent.setSystemInfo("Tester", "Ashok Kumar");
    }


    @Test(priority = 1)
    public void testProductIsVisible() {
        boolean result = productPage.isProductVisible();
        System.out.println("Test 1 - Product visibility: " + result);
        Assert.assertTrue(result, "Product not visible.");
    }

    @Test(priority = 15)
    public void testProductIsClickable() {
        boolean result = productPage.isProductClickable();
        System.out.println("Test 2 - Product clickable: " + result);
        Assert.assertTrue(result, "Product not clickable.");
    }

    @Test(priority = 3)
    public void testScrollToProduct() {
        boolean result = productPage.scrollToProduct();
        System.out.println("Test 3 - Scroll to product: " + result);
        Assert.assertTrue(result, "Cannot scroll to product.");
    }

    @Test(priority = 6)
    public void testContainerEnabled() {
        boolean result = productPage.isProductContainerEnabled();
        System.out.println("Test 6 - Container enabled: " + result);
        Assert.assertTrue(result, "Product container not enabled.");
    }

    @Test(priority = 7)
    public void testHoverOverProduct() {
        boolean result = productPage.hoverOverProduct();
        System.out.println("Test 7 - Hover effect works: " + result);
        Assert.assertTrue(result, "Hover over product failed.");
    }

    @Test(priority = 9)
    public void testPageTitleContainsBeverages() {
        boolean result = productPage.isTitleCorrect();
        System.out.println("Test 9 - Page title contains 'beverages': " + result);
        Assert.assertTrue(result, "Page title does not contain 'beverages'.");
    }

    @Test(priority = 10)
    public void testAtLeastOneProductDisplayed() {
        boolean result = productPage.hasAtLeastOneProduct();
        System.out.println("Test 10 - At least one product displayed: " + result);
        Assert.assertTrue(result, "No products displayed.");
    }

    @Test(priority = 12)
    public void testScrollToBottomWorks() {
        boolean result = productPage.scrollToBottom();
        System.out.println("Test 12 - Scroll to bottom works: " + result);
        Assert.assertTrue(result, "Scroll to bottom failed.");
    }
}