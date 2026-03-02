package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features  = "src/test/resources/features",     // where feature files are
        glue      = "stepDefinitions",          // where step definitions are
        tags      = "@smoke",            // run these tags; change to @smoke for quick run
        plugin    = {
                "pretty",                                   // readable console output
                "html:target/cucumber-reports/report.html", // built-in HTML report
                "json:target/cucumber-reports/report.json"  // JSON for CI/CD integration
        },
        monochrome = true                               // cleaner console output
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // Extending AbstractTestNGCucumberTests wires Cucumber into TestNG engine
}
