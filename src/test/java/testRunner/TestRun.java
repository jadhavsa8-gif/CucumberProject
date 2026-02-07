package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
//import cucumber.api.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
		
		features= {".//Features/Login.feature",".//Features/RegesterAccount.feature",},   //exact feature file available path
		glue="stepDefinations",            // steps implementd
		dryRun=false,                       // it cross check that every feature file contain step defination or not
		monochrome =true,  // remove unnecessary character from console
		plugin = {  
			    "pretty",
			    "html:target/cucumber-report.html",
			    "json:target/cucumber.json"
			}  // pretty give output on console and "html:test-output" generate html report
		//tags= "@sanity"
		
		)
public class TestRun   
{
	

}
