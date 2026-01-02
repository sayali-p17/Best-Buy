package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


//tell JUnit to execute Cucumber tests.
@RunWith(Cucumber.class)

@CucumberOptions(
				//feature file location
				features = "src\\test\\resource\\Features\\Profile.feature",
				
				// Step definitions package
				glue= "com.stepDefinition",
				
				// Run only scenarios with this tag
				tags= "@removeGiftCard or @searchQuery or @askYourQue or @askYourQueInvalid",
//				tags= "@invalidEGiftCard",
				
				plugin= {
						"pretty",
						"html: target/CucumberReport/CucumberJunit6.html",		// HTML report	
						"json: target/CucumberJsonJunit6.json",					// JSON report
						"junit: target/CucumberJunitJunit6.xml",				// JUnit XML report
						"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" 		// Extent report
						}
)
public class TestRunnerJunit {

}
