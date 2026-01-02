package com.runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//Parallel Cucumber runner using TestNG.
@CucumberOptions(
		features= "src\\test\\resource\\Features\\Profile.feature",			//Feature file location
		glue= "com.stepDefinition"
)


public class TestRunnerParallel extends AbstractTestNGCucumberTests{
	@Override
	@DataProvider(parallel= true)		//allows concurrent runs.
	public Object[][] scenarios() {
		return super.scenarios();
	}
}