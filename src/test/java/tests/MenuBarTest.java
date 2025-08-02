package tests;
import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.MenuBarPage;
import base.BaseTest;
public class MenuBarTest extends BaseTest {
    private MenuBarPage menuBarPage;

    @BeforeClass
    public void setUpMenuBar() {
        menuBarPage = new MenuBarPage(driver);
    }

    @Test(priority = 1)
    public void testMenuItemsVisibilityAndClick() throws InterruptedException {
        for (By menu : menuBarPage.getAllMenus()) {
        	Thread.sleep(2000);
            Assert.assertTrue(menuBarPage.isMenuDisplayed(menu), "Menu not visible: " + menu);
            menuBarPage.clickMenu(menu);
            System.out.println("Clicked menu: " + menuBarPage.getMenuText(menu));
        }
    }
}