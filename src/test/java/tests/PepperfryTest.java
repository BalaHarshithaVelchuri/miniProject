package tests;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SetteesAndBenchesPage;

public class PepperfryTest extends BaseTest {

    @Test(priority=1)
    public void productListAutomation() {
    	//launchBrowser("chrome");
        HomePage home = new HomePage(driver, wait);     
        home.validateTitle();
        home.navigateToSetteesAndBenches();   
        SetteesAndBenchesPage page = new SetteesAndBenchesPage(driver, wait);
        page.displayCounts();
        page.applyMetalBenchFilter();
        page.displayFilteredResults();
        closeBrowser();
    }
}