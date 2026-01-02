package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features= "src\\test\\resource\\Features\\Profile.feature",			//Feature file location
		glue= "com.stepDefinition",											// Step definitions package
		
		//Run only scenarios with this tag
//		tags= "@removeGiftCard or @searchQuery or @askYourQue or @askYourQueInvalid",
		tags= "@invalidEGiftCard",
		plugin= {
				"pretty",
				"html: target/CucumberReport/CucumberTestNG6.html",				// HTML report
				"json: target/CucumberJsonTestNG6.json",						// JSON report
				"junit: target/CucumberJunitTestNG6.xml",						// JUnit XML report
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:" 		// Extent report
				}
		)

public class TestRunnerTestNG extends AbstractTestNGCucumberTests{

}
