package hooks;

import actions.BrowserActions;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;
import wrappers.PropertiesFileReader;


import java.io.File;

public class Hooks {

    public static WebDriver driver;
    BrowserActions browserActions = new BrowserActions();
    String browser = PropertiesFileReader.getValue("browser");

    @BeforeSuite
    public void cleanReportFolder() {
        File reportFolder = new File("target/cucumber-html-report");
        if(reportFolder.exists()) {
            deleteFolder(reportFolder);
        }
    }


    @Before
    public void setUp() {
        driver = browserActions.driverInit(browser, false);
        browserActions.maximizeWindow();
        System.out.println("Browser opened");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            browserActions.quitBrowser(driver);
            System.out.println("Browser closed");
        }
    }

    private void deleteFolder(File folder) {
        File[] files = folder.listFiles();
        if(files != null) {
            for(File f : files) {
                if(f.isDirectory()) deleteFolder(f);
                else f.delete();
            }
        }
        folder.delete();
    }
}