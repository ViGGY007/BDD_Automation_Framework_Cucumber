package stepDefinitions;

import utils.ConfigReader;
import utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("▶ Starting scenario: " + scenario.getName());
        DriverManager.initDriver(ConfigReader.get("browser"));
    }

    @After
    public void tearDown(Scenario scenario) {
        // Screenshot on failure — attaches directly to Cucumber/Extent report
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure Screenshot");
            System.out.println("✗ Scenario FAILED: " + scenario.getName());
        } else {
            System.out.println("✓ Scenario PASSED: " + scenario.getName());
        }
        DriverManager.quitDriver();
    }
}
