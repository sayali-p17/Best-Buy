package com.setup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import com.parameters.PropertyReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseSteps {
	//WebDriver instance
	public static WebDriver driver;
		
	public static EdgeOptions eoptions;
	public static ChromeOptions coptions;
	
	
	//Returns a WebDriver instance based on the specified browser name.
	public static WebDriver getDriver(String browser) {
        if (browser == null) {
            throw new IllegalArgumentException("Browser name cannot be null");
        }
        switch (browser.toLowerCase()) {
            case "edge":
                return edgedriver();
            case "chrome":
                return chromedriver();
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }
	
	
	//Initializes and returns an Edge WebDriver instance with custom options.
	public static WebDriver edgedriver() {
		
		//Setup Edge driver using WebDriverManager
        WebDriverManager.edgedriver().setup();
        eoptions = new EdgeOptions();
        
        //edge browser arguments
        eoptions.addArguments("--start-maximized");
        eoptions.addArguments("--inprivate");
        eoptions.addArguments("--disable-notifications");
        eoptions.addArguments("--disable-popup-blocking");
        eoptions.addArguments("--deny-permission-prompts");
        driver = new EdgeDriver(eoptions);

        // Navigate to application URL from properties file
        String url = PropertyReader.getData("app.url");
        driver.get(url);
        return driver;
    }

	//Initializes and returns a Chrome WebDriver instance with custom options.
    public static WebDriver chromedriver() {
    	
    	// Setup Chrome driver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        coptions = new ChromeOptions();
        
        //Chrome browser arguments
        coptions.addArguments("--start-maximized");
        coptions.addArguments("--incognito");
        coptions.addArguments("--disable-notifications");
        coptions.addArguments("--disable-popup-blocking");
        coptions.addArguments("--deny-permission-prompts");
        driver = new ChromeDriver(coptions);

        // Navigate to application URL from properties file
        String url = PropertyReader.getData("app.url");
        driver.get(url);
        return driver;
    }

    //Closes the browser and quits the WebDriver instance.
    public static void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
