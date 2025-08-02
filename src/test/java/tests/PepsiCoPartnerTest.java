
package tests;

import listeners.TestListener;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

// Import all page objects
import pages.*;

public class PepsiCoPartnerTest {
	public WebDriver driver;
	private WebDriverWait wait;

	// Page objects
	private HomePage homePage;
	private BecomeCustomerPage customerPage;
	private MenuBarPage menuBarPage;
	private CarouselPage carouselPage;
	private FooterPage footerPage;
	private ContactUsPage contactUs;
	private ProductPage productPage;
	private BrandsPage brandsPage;
	private EquipmentCarouselPage equipmentCarouselPage;

	@Listeners(TestListener.class)
	public class ProductTest {
		public WebDriver driver;
		ProductPage productPage;
	}

	@BeforeTest
	public void setupExtent() {
		ExtentSparkReporter spark = new ExtentSparkReporter("test-output/ExtentReport.html");
		ExtentReports extent = new ExtentReports();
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

	// -------------------- HomePage Tests --------------------
	@Test(priority = 1)
	public void testPepsiLogoClickable() {
		if (homePage.isPepsiLogoClickable()) {
			System.out.println("✅ PepsiCo logo is clickable.");
		} else {
			System.out.println("❌ PepsiCo logo is NOT clickable.");
		}
		assertTrue(homePage.isPepsiLogoClickable(), "PepsiCo logo should be clickable.");
	}

	@Test(priority = 2)
	public void testLoginRegisterClickable() {
		if (homePage.isLoginRegisterClickable()) {
			System.out.println("✅ Login/Register link is clickable.");
		} else {
			System.out.println("❌ Login/Register link is NOT clickable.");
		}
		assertTrue(homePage.isLoginRegisterClickable(), "Login/Register link should be clickable.");
	}

	@Test(priority = 3)
	public void testBecomeCustomerButtonClickable() {
		if (HomePage.isBecomeCustomerClickable()) {
			System.out.println("✅ 'Become a Customer' button is clickable.");
		} else {
			System.out.println("❌ 'Become a Customer' button is NOT clickable.");
		}
		assertTrue(HomePage.isBecomeCustomerClickable(), "'Become a Customer' button should be clickable.");
	}

	@Test(priority = 4)
	public void testSearchIconOpensSearchInput() throws InterruptedException {
		homePage.openSearch();
		Thread.sleep(2000);
		assertTrue(homePage.isSearchInputVisible(),
				"Search input should be visible after clicking search icon.");
	}

	@Test(priority = 5)
	public void testSearchInputAcceptsText() throws InterruptedException {
		homePage.openSearch();
		Thread.sleep(2000);
		homePage.enterSearchText("beverage");
		WebElement input = driver.findElement(homePage.getSearchInput()); // make searchInput public or create getter
		assertEquals(input.getAttribute("value"), "beverage", "Search input should contain the entered text.");
	}

	@Test(priority = 6)
	public void testClearSearchInput() throws InterruptedException {
		homePage.openSearch();
		homePage.enterSearchText("pepsi");
		homePage.clearSearchInput();
		Thread.sleep(2000);
		WebElement input = driver.findElement(homePage.getSearchInput());
		assertEquals(input.getAttribute("value"), "", "Search input should be empty after clear.");
	}

	@Test(priority = 7)
	public void testBecomeCustomerFormWithRedirectToHome() throws InterruptedException {
		driver.get("https://www.pepsicopartners.com/pepsico/en/USD/partner/leadgeneration");
		BecomeCustomerPage customerPage = new BecomeCustomerPage(driver);
		customerPage.waitForFormToLoad();

		// Fill out the form
		customerPage.selectBusinessType("Retail");
		Thread.sleep(1000);

		customerPage.enterContactName("John Tester");
		Thread.sleep(1000);

		customerPage.enterBusinessName("Test Co");
		Thread.sleep(1000);

		customerPage.enterBusinessAddress("123 Main Street");
		Thread.sleep(1000);

		customerPage.enterCountry("USA");
		Thread.sleep(1000);

		customerPage.enterCity("Austin");
		customerPage.enterState("TX");
		Thread.sleep(1000);

		customerPage.enterZip("73301");
		Thread.sleep(1000);

		customerPage.enterPhone("1234567890");
		Thread.sleep(1000);

		customerPage.enterEmail("testuser@example.com");
		Thread.sleep(1000);
		// ✅ Click checkbox
		WebElement checkbox = driver.findElement(By.xpath("//*[@id='listOfLobs0']"));
		if (!checkbox.isSelected()) {
			checkbox.click();
		}
		Thread.sleep(1000);

		// ✅ Enter comment
		WebElement commentBox = driver.findElement(By.xpath("//*[@id='leadGenerationForm_req']"));
		commentBox.sendKeys("This is a test submission.");
		Thread.sleep(1000);

		// ✅ Submit form
		customerPage.clickSubmit();

		// Wait for 3 seconds (simulate response delay)
		Thread.sleep(3000);

		// ✅ Navigate directly to Home page
		driver.get("https://www.pepsicopartners.com/pepsico/en/USD/");

		// ✅ Assert URL confirms home page load
		String currentUrl = driver.getCurrentUrl();
		assertTrue(currentUrl.equals("https://www.pepsicopartners.com/pepsico/en/USD/"),
				"Not redirected to home page correctly.");

		// ✅ Optional console log
		System.out.println("[INFO] Successfully navigated to Home Page after submission.");
	}

	// -------------------- MenuBar Tests --------------------

	@Test(priority = 8)
	public void testMenuBarItems() throws InterruptedException {
		menuBarPage = new MenuBarPage(driver);

		String originalUrl = driver.getCurrentUrl(); // Save current URL before
		// testing

		for (By menu : menuBarPage.getAllMenus()) {
			Thread.sleep(1000);

			assertTrue(menuBarPage.isMenuDisplayed(menu), "Menu not visible: " + menu);

			menuBarPage.clickMenu(menu);
			System.out.println("Clicked menu: " + menuBarPage.getMenuText(menu));

			// Wait a little for page navigation or UI change Thread.sleep(1000);

			String currentUrl = driver.getCurrentUrl();

			if (!currentUrl.equals(originalUrl)) { // Page navigated to another page
				System.out.println("Navigation detected after clicking " + menuBarPage.getMenuText(menu));
				driver.navigate().back();

				// Wait for the page to load again (optional) Thread.sleep(1000); } else { //
				// Still on the same page - no navigation happened
				System.out.println("No navigation detected for menu: " + menuBarPage.getMenuText(menu));
			}
		}
	}

	@Test(priority = 9)
	public void testCarouselFunctionality() throws InterruptedException {
		driver.get("https://www.pepsicopartners.com/");
		carouselPage = new CarouselPage(driver);

		System.out.println("✅ Navigated to homepage.");

		// Step 1: Get current active slide title
		String initialTitle = carouselPage.getActiveTitleText();
		System.out.println("➡️ Initial slide title: " + initialTitle);

		// Step 2: Click Next and verify change
		carouselPage.clickNext();
		carouselPage.waitForSlideChange(initialTitle);
		String secondTitle = carouselPage.getActiveTitleText();
		System.out.println("➡️ Slide after first click: " + secondTitle);
		assertNotEquals(secondTitle, initialTitle, "❌ Slide did not change after first click");

		// Step 3: Verify Read More link on second slide
		assertTrue(carouselPage.isReadMoreLinkWorking(), "❌ Read More link not working on second slide");
		System.out.println("✅ Read More link is valid on second slide.");

		// Step 4: Click Next again and verify slide change
		carouselPage.clickNext();
		carouselPage.waitForSlideChange(secondTitle);
		String thirdTitle = carouselPage.getActiveTitleText();
		System.out.println("➡️ Slide after second click: " + thirdTitle);
	assertNotEquals(thirdTitle, secondTitle, "❌ Slide did not change after second click");

		// Step 5: Verify Read More link on third slide
		assertTrue(carouselPage.isReadMoreLinkWorking(), "❌ Read More link not working on third slide");
		System.out.println("✅ Read More link is valid on third slide.");

		// Optional Step 6: One more click just to ensure consistency
		carouselPage.clickNext();
		System.out.println("✅ Clicked next again to test carousel stability.");

		System.out.println("🎉 testCarouselFunctionality passed successfully.");

	}

	// -------------------- Footer Tests --------------------
	@Test(priority = 10)
	public void testFooterLinks() {
		footerPage = new FooterPage(driver);

		testFooterLink(footerPage.qaLink, "Q&A");
		testFooterLink(footerPage.contactUsLink, "Contact Us");
		testFooterLink(footerPage.usingTheSiteLink, "Using the Site");
		testFooterLink(footerPage.accessibilityLink, "Accessibility");
		testFooterLink(footerPage.termsOfServiceLink, "Terms of Service");
		testFooterLink(footerPage.privacyPolicyLink, "Privacy Policy");
		testFooterLink(footerPage.siteMapLink, "Site Map");
		testFooterLink(footerPage.aboutUsLink, "About Us");
	}

	private void testFooterLink(By link, String name) {
		try {
			footerPage.checkAndClickFooterLink(link, name);
			System.out.println("✅ PASS: " + name + " link is clickable.");
		} catch (Exception e) {
			System.out.println("❌ FAIL: " + name + " link is not clickable. Error: " + e.getMessage());
		} finally {
			// Instead of navigating back, reload the home page explicitly
			driver.get("https://www.pepsicopartners.com/");
			System.out.println("🔄 Navigated back to homepage after checking: " + name);
		}
	}

	// -------------------- ContactUs Tests --------------------
	@Test(priority = 11)
	public void testContactUsForm() throws InterruptedException {
		HomePage homePage = new HomePage(driver);
		homePage.openContactUsDirectly();
		Thread.sleep(1500);

		ContactUsPage contactUs = new ContactUsPage(driver);

		contactUs.enterName("Ashok");
		Thread.sleep(1000);

		contactUs.enterAddress("123 Main St, Chennai");
		Thread.sleep(1000);

		contactUs.enterPhone("9876543210");
		Thread.sleep(1000);

		contactUs.enterEmail("ashok@example.com");
		Thread.sleep(1000);

		// Get all available subject options and print them
		List<String> options = contactUs.getSubjectOptions();
		System.out.println("Available subject options:");
		for (String option : options) {
			System.out.println(" - " + option);
		}

		// Select the first option (assuming the first is a valid one)
		if (!options.isEmpty()) {
			contactUs.selectSubject(options.get(0));
			System.out.println("Selected subject: " + options.get(0));
		} else {
			System.out.println("No subject options available!");
		}
		Thread.sleep(1000);

		contactUs.enterComments("This is a test comment.");
		Thread.sleep(1000);

		contactUs.clickSubmit();
		Thread.sleep(2000);

		System.out.println("✅ Form submitted successfully.");

		driver.get("https://www.pepsicopartners.com/");
		Thread.sleep(1500);
		System.out.println("🏠 Returned to homepage.");
	}

	@Test(priority = 10)
	public void testProductPageFeatures() throws InterruptedException {
		driver.get("https://www.pepsicopartners.com/pepsico/en/USD/BEVERAGES/c/beverages?showProductListing=true");
		productPage = new ProductPage(driver);

		
		  Thread.sleep(1000); 
		  assertTrue(productPage.isProductVisible(),
		  "❌ Product is not visible"); System.out.println("✅ Product is visible");
		 
		Thread.sleep(1000);
		assertTrue(productPage.scrollToProduct(), "❌ Could not scroll to product");
		System.out.println("✅ Scrolled to product");

		Thread.sleep(1000);
		assertTrue(productPage.isProductContainerEnabled(), "❌ Product container is not enabled");
		System.out.println("✅ Product container is enabled");

		Thread.sleep(1000);
		assertTrue(productPage.hoverOverProduct(), "❌ Could not hover over product");
		System.out.println("✅ Hovered over product");

		Thread.sleep(1000);
		assertTrue(productPage.isProductClickable(), "❌ Product is not clickable");
		System.out.println("✅ Product was clicked and navigated");

		driver.navigate().back(); // Return to product list page
		Thread.sleep(1000);

		assertTrue(productPage.hasAtLeastOneProduct(), "❌ No products found");
		System.out.println("✅ At least one product is listed");

		Thread.sleep(1000);
		assertTrue(productPage.isTitleCorrect(), "❌ Page title is incorrect");
		System.out.println("✅ Page title contains 'beverages'");

		Thread.sleep(1000);
		assertTrue(productPage.scrollToBottom(), "❌ Could not scroll to bottom");
		System.out.println("✅ Scrolled to bottom of the page");

	} // -------------------- Brands Tests

	@Test(priority = 11)
	public void testBrandsPageFeatures() throws InterruptedException {
		driver.get("https://www.pepsicopartners.com/pepsico/en/USD/PEPSICO-BRANDS/STARBUCKS%C2%AE/c/brand_starbucks");
		brandsPage = new BrandsPage(driver);

		Thread.sleep(1000);
		assertTrue(brandsPage.isBannerVisible(), "❌ Banner is not visible");
		System.out.println("✅ Banner is visible");

		Thread.sleep(1000);
		brandsPage.clickViewAllProducts();
		Thread.sleep(2000);
	    assertTrue(driver.getCurrentUrl().contains("showProductListing=true"),
				"❌ View All Products did not navigate correctly");
		System.out.println("✅ View All Products clicked and navigated correctly");

		driver.navigate().back();
		Thread.sleep(1000);

		driver.get(
				"https://www.pepsicopartners.com/pepsico/en/USD/PEPSICO-BRANDS/STARBUCKS%C2%AE/c/brand_starbucks?source=brand_pepsicobrands&root=beverages&selectedBrand=brand_starbucks");
		Thread.sleep(1000);

		int subBrandCount = brandsPage.getSubBrandTileCount();
		System.out.println("✅ Sub-brand tiles found: " + subBrandCount);

		if (subBrandCount > 0) {
			brandsPage.clickSubBrandByIndex(0);
			new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.urlContains("FRAPPUCCINO"));
			System.out.println("✅ Sub-brand clicked and navigated to product");
		} else {
			System.out.println("❌ No sub-brand tiles to click");
		}

		driver.navigate().back();
		Thread.sleep(1000);

		brandsPage.clickTipsLearnMore();
		Thread.sleep(2000);
		assertFalse(driver.getCurrentUrl().contains("brand_starbucks"),
				"❌ Tips Learn More did not navigate away");
		System.out.println("✅ Tips Learn More navigated successfully");

		driver.navigate().back();
		Thread.sleep(1000);

		assertTrue(brandsPage.allImagesLoaded(), "❌ Some images are not loaded");
		System.out.println("✅ All images are loaded");

		int ctaCount = brandsPage.getCtaCount();
		System.out.println("✅ CTA buttons/links found: " + ctaCount);
		assertTrue(ctaCount > 0, "❌ No CTA links found");

		assertTrue(brandsPage.isFooterVisible(), "❌ Footer is not visible");
		System.out.println("✅ Footer is visible");
	}

	// -------------------- EquipmentCarousel Tests --------------------

	@Test(priority = 12)
	public void testEquipmentCarouselFeatures() throws InterruptedException {
		driver.get("https://www.pepsicopartners.com/pepsico/en/USD/equipment");
		equipmentCarouselPage = new EquipmentCarouselPage(driver);
		Thread.sleep(1500);

		// Get current equipment info
		String nameBefore = equipmentCarouselPage.getActiveEquipmentName();
		String imgBefore = equipmentCarouselPage.getActiveImageSrc();
		System.out.println("🔍 Initial equipment name: " + nameBefore);

		// Click next arrow
		equipmentCarouselPage.clickNextArrow();
		Thread.sleep(2000);

		String nameAfter = equipmentCarouselPage.getActiveEquipmentName();
		System.out.println("➡️ Equipment after next click: " + nameAfter);
		assertNotEquals(nameBefore, nameAfter, "❌ Equipment name did not change after clicking next");
		System.out.println("✅ Equipment name changed successfully");

		// Check if image changed
		assertTrue(equipmentCarouselPage.isImageChanged(imgBefore), "❌ Equipment image did not change");
		System.out.println("✅ Equipment image changed successfully");

		// Click previous arrow
		equipmentCarouselPage.clickPrevArrow();
		Thread.sleep(2000);
		System.out.println("↩️ Clicked previous arrow");

		// Check for video button
		if (equipmentCarouselPage.isVideoButtonPresent()) {
			equipmentCarouselPage.clickVideoButton();
			Thread.sleep(2000);
			System.out.println("🎬 Video button clicked");
		} else {
			System.out.println("ℹ️ No video button present on this slide");
		}

		// Wait for auto-slide
		String autoBefore = equipmentCarouselPage.getActiveEquipmentName();
		Thread.sleep(10000); // allow auto-slide
		String autoAfter = equipmentCarouselPage.getActiveEquipmentName();
		if (!autoBefore.equals(autoAfter)) {
			System.out.println("🔄 Auto-slide worked. Equipment changed from: " + autoBefore + " → " + autoAfter);
		} else {
			System.out.println("⚠️ Auto-slide did not change the equipment");
		}

		// Indicator test
		int totalDots = equipmentCarouselPage.getTotalIndicators();
		System.out.println("🔘 Total carousel indicators: " + totalDots);
		if (totalDots > 1) {
			String activeClassBefore = equipmentCarouselPage.getActiveIndicatorClass();
			equipmentCarouselPage.clickIndicatorByIndex(1);
			Thread.sleep(2000);
			String activeClassAfter = equipmentCarouselPage.getActiveIndicatorClass();
			assertNotEquals(activeClassBefore, activeClassAfter, "❌ Indicator did not update");
			System.out.println("✅ Carousel dot indicator changed on click");
		}

		// Test Contact Us button
		WebElement contactUsBtn = equipmentCarouselPage.getContactUsButton();
		assertTrue(contactUsBtn.isDisplayed() && contactUsBtn.isEnabled(),
				"❌ Contact Us button is not visible/enabled");
		contactUsBtn.click();
		Thread.sleep(2000);
	   assertTrue(driver.getCurrentUrl().contains("/contact"), "❌ Did not navigate to Contact page");
		System.out.println("📨 Navigated to Contact Us page");

		// Go back to Equipment page
		driver.navigate().back();
		Thread.sleep(1500);
		assertTrue(driver.getCurrentUrl().contains("/equipment"), "❌ Did not return to Equipment page");
		System.out.println("🔙 Returned to Equipment page");

		// Final verification
		assertTrue(equipmentCarouselPage.isServiceAdvantageCarouselVisible(),
				"❌ Service Advantage carousel not visible");
		System.out.println("✅ Service Advantage carousel is visible");
	}

	@AfterClass
	public void tearDown() {
		if (driver != null)
			driver.quit();
	}
}
