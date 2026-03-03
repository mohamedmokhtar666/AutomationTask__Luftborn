package actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;


public class BrowserActions {

   WebDriver driver;

    //private WebElement element;
   private final By logoLocator= By.id("gh-logo");

    public WebDriver getDriver() {
        return driver;
    }

    public WebDriver driverInit(String browser, boolean headless)
   {

       switch(browser)
       {
            case "chrome":
                if(headless)
                    driver = new ChromeDriver((ChromeOptions) runHeadless(browser));
                else
                    driver = new ChromeDriver();
            break;
               
           case "firefox":
               if(headless)
                   driver = new FirefoxDriver((FirefoxOptions) runHeadless(browser));
               else
                   driver = new FirefoxDriver();
	       break;

           default:
               throw new RuntimeException("invalid browser name");
       }
       return driver;


}

   public void maximizeWindow()
   {
       driver.manage().window().maximize();
   }

   public void navigateToURL(String URL, WebDriver driverInstance)
   {
       UIActions action= new UIActions(driverInstance);
       boolean result= false;
       int i=0;
       do
       {
           driverInstance.get(URL); //navigate
            result= action.waitForElement(logoLocator,"presence");
           i++;

       }while(!result && i<3);

   }

   public void quitBrowser(WebDriver driver1)
   {
       driver1.quit();
   }

    /**
     * This function is used to run headless
     * @return
     */
    private Object runHeadless(String browser)
    {
        switch(browser)
        {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--headless");
                return chromeOptions;

            case "firefox":
                FirefoxOptions firefoxOptions= new FirefoxOptions();
                firefoxOptions.addArguments("--headless");
                return firefoxOptions;

            default:
                throw new RuntimeException("invalid browser options");

        }

    }
}
