package runners;

import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterSuite;
import reporting.CucumberReporting;
import io.cucumber.testng.AbstractTestNGCucumberTests;


@CucumberOptions(features = "src/test/resources/features", glue = {"stepsDefinitions", "hooks"}, plugin = {"pretty","json:target/cucumber.json", "html:target/cucumber-html-report"}, monochrome = true)
public class TestRunner extends AbstractTestNGCucumberTests
{
    @AfterSuite
    public void reporting()
    {
        CucumberReporting.generateReport();
    }

}