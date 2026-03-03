package pages;

import actions.UIActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private final WebDriver driver;
    UIActions uiActions;
    private final By popupLocator = By.xpath("//button[text()='Confirm']");
    private final By searchBoxLocator = By.id("gh-ac");

    public HomePage(WebDriver driverInstance)
    {
        driver= driverInstance;
        uiActions = new UIActions(driver);
    }

    public void confirmCountyPopup(){
        uiActions.clickElement(popupLocator,"clickable");
    }

    public void searchForElement(String text){
        uiActions.searchWithText(searchBoxLocator,text);
    }
}
