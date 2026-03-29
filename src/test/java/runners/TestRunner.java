package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features ="C:\\Users\\RAVI\\eclipse-workspace\\Automation-Exercise-Cucumber-BDD\\src\\test\\resources\\features",
		glue = {"StepDefinitions" , "hooks"},
		plugin = {"pretty", "html:target/cucumberreport.html"},
		monochrome = true
		)

public class TestRunner extends AbstractTestNGCucumberTests{

}
