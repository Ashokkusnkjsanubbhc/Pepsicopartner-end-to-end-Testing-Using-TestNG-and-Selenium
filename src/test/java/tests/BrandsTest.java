package tests;
import base.BaseTest;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.time.Duration;
 import org.openqa.selenium.support.ui.ExpectedConditions;
 import org.openqa.selenium.support.ui.WebDriverWait;
 import org.testng.Assert;
 import org.testng.annotations.BeforeClass;
 import org.testng.annotations.Test;
 import pages.BrandsPage;
 
public class BrandsTest extends BaseTest {
 
   private BrandsPage brandsPage;
 
   @BeforeClass
   public void initBrandsPage() {
       driver.get("https://www.pepsicopartners.com/pepsico/en/USD/PEPSICO-BRANDS/STARBUCKS%C2%AE/c/brand_starbucks");
       brandsPage = new BrandsPage(driver);
   }
 
   @Test
   public void testBannerVisible() {
	   
       Assert.assertTrue(brandsPage.isBannerVisible(), "Starbucks banner or title is not visible");
   }
 
  @Test
 public void testViewAllProductsCTA() {
     brandsPage.clickViewAllProducts();
     Assert.assertTrue(driver.getCurrentUrl().contains("showProductListing=true"), "View All Products did not redirect correctly");
     driver.navigate().back();
 }
 
 
 @Test
 public void testClickFirstSubBrand() {
     String expectedSubBrandUrlPart = "FRAPPUCCINO";
 
     driver.get("https://www.pepsicopartners.com/pepsico/en/USD/PEPSICO-BRANDS/STARBUCKS%C2%AE/c/brand_starbucks?source=brand_pepsicobrands&root=beverages&selectedBrand=brand_starbucks");
 
     brandsPage.clickSubBrandByIndex(0); // click first sub-brand
 
     new WebDriverWait(driver, Duration.ofSeconds(10))
         .until(ExpectedConditions.urlContains(expectedSubBrandUrlPart));
 
     String currentUrl = driver.getCurrentUrl();
     Assert.assertTrue(currentUrl.contains(expectedSubBrandUrlPart), "Did not navigate to correct sub-brand page");
 
     driver.navigate().back();
 }

  @Test
  public void testLearnMoreCTAInTips() {
      brandsPage.clickTipsLearnMore();
      Assert.assertFalse(driver.getCurrentUrl().contains("brand_starbucks"), "Learn More did not redirect");
      driver.navigate().back();
  }
 
 
   @Test
   public void testAllImagesLoaded() {
       Assert.assertTrue(brandsPage.allImagesLoaded(), "Some images failed to load");
   }
 
   @Test
   public void testHoverCTAsPresence() {
       Assert.assertTrue(brandsPage.getCtaCount() > 0, "No CTA links or buttons found");
       String title = driver.getTitle().toLowerCase();
    Assert.assertFalse(title.contains("not found") || title.contains("404"), "Page shows 404 error");

   }
 
   @Test
   public void testFooterLinksPresent() {
       Assert.assertTrue(brandsPage.isFooterVisible(), "Footer links not present");
   }
 }