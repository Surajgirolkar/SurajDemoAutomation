package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/FeatureFile",     // folder containing all feature files
    glue = {"stepDefination", "Utils"},              // packages with step definitions & hooks
    plugin = {
        "pretty",                                    // readable console output
        "html:target/cucumber-reports.html",         // HTML report
        "json:target/cucumber.json",                 // JSON report
        "junit:target/cucumber.xml"                  // JUnit XML report (useful for CI/CD)
    },
    monochrome = true,                               // clean console logs
    dryRun = false,                                  // set true to check mapping without executing
    tags = "@SmokeTest"                              // run only scenarios with @SmokeTest (optional)
)
public class RunnerClass {
}
