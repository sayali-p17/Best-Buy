package com.pages;

import java.awt.AWTException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class SearchQueryPage extends BasePage{
	
	//Locating elements
	@FindBy(how= How.XPATH, using= "(//a[@class='product-list-item-link'])[1]") WebElement card;
	
	@FindBy(how= How.XPATH, using= "(//button[@data-testid=\"brix-button\"])[2]") WebElement queAnsBtn;
	
	@FindBy(how= How.XPATH, using= "//a[@data-track=\"QnA: See all Q&A\"]") WebElement seeAll;
	
	@FindBy(how= How.XPATH, using= "//input[@placeholder=\"Search Questions & Answers\"]") WebElement searchInput;
	
	@FindBy(how= How.CSS, using= "button[data-filter='searchText'] .chicklet-text.m-50") WebElement getFilterText;
	
	
	//constructor
	public SearchQueryPage(WebDriver driver) {
		super(driver);
	}
	
	//Click on card and opens Product details Page
	public void clickOnCard() {
		jsExecute();
		waitUntilElementToBeClickable(card);
		card.click();
		waitUntilDocumentReady();
	}
	
	// Open Question & Answer section
	public void clickOnQueAnsBtn() {
		scrollByActions(0, 5000);
		waitUntilVisibilityOfElement(queAnsBtn);
		waitUntilElementToBeClickable(queAnsBtn);
		queAnsBtn.click();	
	}
	

	//Enter a query to be search and hit Enter through Robot
	public void searchData(String input) {
        waitUntilVisibilityOfElement(seeAll);
        waitUntilElementToBeClickable(seeAll);
        seeAll.click();
        
        searchInput.sendKeys(input);
        try {
            enterKey();
        } catch (RuntimeException e) {
            throw e;
        }
        
        scrollByActions(0, 190);
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt(); 
        }
    }
    

	// Read the applied filter text from the Q&A view
	public String getFilterMsg() {
    	waitUntilVisibilityOfElement(getFilterText);
    	return getFilterText.getText().trim();
    }

}
