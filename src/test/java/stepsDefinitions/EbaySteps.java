package stepsDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import actions.BrowserActions;
import pages.HomePage;
import pages.SearchResultPage;
import wrappers.PropertiesFileReader;
import hooks.Hooks;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class EbaySteps {

    BrowserActions browserActions = new BrowserActions();
    HomePage homePage;
    SearchResultPage searchResultPage;
    WebDriver driver = Hooks.driver;
    String url = PropertiesFileReader.getValue("url");

    @Given("Open eBay website")
    public void openWebsite() {
        browserActions.navigateToURL(url,driver);
        homePage = new HomePage(driver);
    }

    @When("Search for {string}")
    public void searchForMazdaMx(String text) {
        homePage.searchForElement(text);
        searchResultPage = new SearchResultPage(driver);
    }

    @Then("Validate the results obtained")
    public void validateTheResultsObtained() {
        searchResultPage.waitForSearchResults();
        int searchItemsResult = searchResultPage.getSearchResult();
        assertTrue(searchItemsResult > 0);
        System.out.println("searchItemsNo = "+searchItemsResult);
    }

    @When("filter using {string} Transmission")
    public void filterUsingTransmission(String filterOption) {
        searchResultPage.filterWithTransmission(filterOption);
    }

    @Then("Validate {string} filter applied")
    public void validateFilterApplied(String filterOption) {
        searchResultPage.validateFilterAppears(filterOption);
        int noOfFilteredItems = searchResultPage.getFilteredItemsNumber(filterOption);
        int searchItemsResult = searchResultPage.getSearchResult();
        assertEquals(noOfFilteredItems,searchItemsResult,"Filtered elements result is incorrect");
    }
}
