package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features="./src/test/resources/Feature/Login.feature",
		glue= {"stepD"},
		dryRun=true,
		monochrome=true,
		tags="@smokeor or @regression or @Functional",
		plugin= {"pretty","html:target/cucumber/reports-html",
				"json:target/cucumber/reports.json"}
		
		
		)
public class Ruunerclass extends AbstractTestNGCucumberTests {

}
