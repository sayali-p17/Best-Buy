package com.pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class AskYourQuePage extends BasePage{
	
	//Locators
	
	@FindBy(how= How.XPATH, using= "(//a[@class='product-list-item-link'])[1]") WebElement card;
	
	@FindBy(how= How.XPATH, using= "(//button[@data-testid=\"brix-button\"])[2]") WebElement queAnsBtn;
	
	@FindBy(how= How.XPATH, using= "//a[@data-track=\"QnA: Ask a Question\"]") WebElement askQueBtn;
	
	@FindBy(how= How.NAME, using= "usernickname") WebElement nickName;
	
	@FindBy(css = "#BVQAQuestionSubmittedFormTitleID")WebElement thanksMsg;

	@FindBy(how= How.ID, using= "BVQAQuestionFormErrorTitleID") WebElement errorMsg;
	
	
	//Action class initialization
	Actions action= new Actions(driver);
	
	//Constructor
	public AskYourQuePage(WebDriver driver) {
		super(driver);
	}
	
	//Clicks on Gift card and  Opens the product detail page
	public void clickOnCard() {
		jsExecute();				// small scroll to bring card into view
		waitUntilElementToBeClickable(card);
		card.click();
		waitUntilDocumentReady();
	}
	
	// Click the Question and Answer button on the product page
	public void clickOnQueAnsBtn() {
		scrollByActions(0, 5000);					// ensure Q&A section is visible
		waitUntilVisibilityOfElement(queAnsBtn);
		waitUntilElementToBeClickable(queAnsBtn);
		queAnsBtn.click();	
	}
	
	// Open the Ask a Question form
	public void clickOnAskQueBtn() {
		waitUntilElementToBeClickable(askQueBtn);
		askQueBtn.click();
		waitUntilDocumentReady();
	}
	
	 // Fill nickname, question, and email by tabbing through fields
	 public void typeData(String ncName, String que, String eml) {
		 waitUntilVisibilityOfElement(nickName);
		 nickName.clear();
		 nickName.sendKeys(ncName);
		 
		 //Enters data in Question field
		 action.sendKeys(Keys.TAB).sendKeys(que).build().perform();
		 
		 action.sendKeys(Keys.TAB).build().perform();			//move to next element
		 action.sendKeys(Keys.TAB).build().perform();			//move to next element
		 action.sendKeys(Keys.TAB).build().perform();			//move to next element
		 
		 //Enters data in email field
	     action.sendKeys(Keys.TAB).sendKeys(eml).build().perform();  			 
	}
	 
	 
	// Submit flow using keyboard (TAB -> ENTER)
	public void clickButton() {
	        try {
	            Thread.sleep(3000);
	        } catch (InterruptedException ie) {
	            Thread.currentThread().interrupt();
	        }
	        
	        //Clicks on Preview Button
	        action.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();
	        waitUntilDocumentReady();
	
	        try {
	            Thread.sleep(3000);
	        } catch (InterruptedException ie) {
	            Thread.currentThread().interrupt();
	        }
	        
	        //Clicks on Submit Button
	        action.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();
	        waitUntilDocumentReady();
	        
	        //Scrolls Up
	        scrollByActions(0, -300);
	
	        try {
	            Thread.sleep(4000);
	        } catch (InterruptedException ie) {
	            Thread.currentThread().interrupt();
	        }
	   }

	 
	// Click preview button
	public void clickPreview() {
	        try {
	            Thread.sleep(3000);
	        } catch (InterruptedException ie) {
	            Thread.currentThread().interrupt();
	        }
	        
	        action.sendKeys(Keys.TAB).sendKeys(Keys.ENTER).build().perform();		// trigger preview
	        
	        try {
	            Thread.sleep(3000);
	        } catch (InterruptedException ie) {
	            Thread.currentThread().interrupt();
	        }
	   }

	 
	// Read success message after submission
	 public String getThanksMsg() {
		 waitUntilVisibilityOfElement(thanksMsg);
	    	return thanksMsg.getText().trim();
	 }
	 
	// Read error message when validation fails
	 public String getErrorMsg() {
		 waitUntilVisibilityOfElement(errorMsg);
	    	return errorMsg.getText().trim();
	 }

}
