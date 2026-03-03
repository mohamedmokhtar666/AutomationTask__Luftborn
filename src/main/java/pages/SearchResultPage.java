package pages;

import actions.UIActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchResultPage {

    private final WebDriver driver;
    UIActions uiActions;
    private final By resultsLocator = By.cssSelector("#srp-river-results");
    private final By resultItemsLocator = By.cssSelector("#srp-river-results li.s-card");


    public SearchResultPage(WebDriver driverInstance)
    {
        driver= driverInstance;
        uiActions = new UIActions(driver);
    }

    public void waitForSearchResults(){
        uiActions.waitForElement(resultsLocator, "visibility");
    }

    public int getSearchResult(){
        List<WebElement> searchResults= uiActions.getElementsForSpecificLocator(resultItemsLocator);
        return searchResults.size();
    }

    public void filterWithTransmission(String transmissionOption){
        By transmissionOptionLocator = By.xpath("//li[@name='Transmission']//input[@aria-label='" + transmissionOption + "']/..");
        uiActions.clickElement(transmissionOptionLocator, "clickable");
    }

    public void validateFilterAppears(String filterOption){
        By filterOptionLocator = By.xpath("//li[contains(@class,'srp-multi-aspect__item--applied')]//div[contains(text(),'"
                + filterOption + "')]");
        uiActions.waitForElement(filterOptionLocator, "visibility");
    }

    public int getFilteredItemsNumber(String filterOption){
        By filteredItemsNoLocator = By.xpath(
                "//span[text()='" + filterOption +"']/following::span[contains(@class,'x-refine__multi-select-histogram')][1]");
        String filteredItemsNo = uiActions.getElementText(filteredItemsNoLocator);
        return Integer.parseInt(filteredItemsNo.replaceAll("[^0-9]", ""));
    }

}
