package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "classpath:Featurefiles",
		glue = {"stepDefinations","hooks"},
		tags = "@Smoke or @Sanity",
		plugin = {"html:target/cucumber.html",
				  "json:target/cucumber.json",
				  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
		
		)
public class TestRunner {

}
