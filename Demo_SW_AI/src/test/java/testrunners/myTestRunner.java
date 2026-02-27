package testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/Features", glue = { "stepDefinitions", "hooks" }, plugin = { "pretty",
		"html:target/cucumber-report.html", "json:target/cucumber-report.json",

},

		monochrome = true)

public class myTestRunner extends AbstractTestNGCucumberTests {

}
