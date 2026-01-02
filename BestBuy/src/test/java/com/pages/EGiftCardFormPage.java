package com.pages;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EGiftCardFormPage extends BasePage {
	//Locating elements
	
    @FindBy(how= How.ID, using = "recipientName-input") WebElement theirName;
    
    @FindBy(how= How.NAME, using= "senderName") WebElement yourName;
    
    @FindBy(how= How.XPATH, using= "//button[@data-cashbot-id=\"recipient-button-submit\"]") WebElement sendCardBtn;
    
    @FindBy(how= How.XPATH, using ="//button[@data-cashbot-id=\"choice-button-submit\"]") WebElement contBtn;
    
    @FindBy(how= How.XPATH, using ="//button[@data-cashbot-id=\"amount-button-submit\"]") WebElement addMsgBtn;
    
    @FindBy(how= How.ID, using= "message-input") WebElement inputMsg; 
    
    @FindBy(how= How.XPATH, using ="//button[@data-cashbot-id=\"message-button-submit\"]") WebElement continueBtn;
    
    @FindBy(how= How.NAME, using= "recipientEmail") WebElement email;
    
    @FindBy(how= How.ID, using= "recipientEmailConfirmation-input") WebElement cemail;
    
    @FindBy(how= How.ID, using = "deliveryDate-input") WebElement selectDate;
    
    @FindBy(how= How.XPATH, using = "//button[@data-cashbot-id=\"delivery-button-submit\"]")WebElement addToCart;
    
    @FindBy(how=How.XPATH, using= "//span[text()=\"Review your cart.\"]") WebElement reviewPageHeader;
    
    @FindBy(how=How.XPATH, using= "//span[@class=\"button-error\"]") WebElement emailErrorMsg;
  
    
    
    //constructor
    public EGiftCardFormPage(WebDriver driver) { 
    	super(driver); 
    }
    
    // Fill the e-gift card form
    public void enterData(String thName, String yrName, String msg, String eml, String ceml, int daysPlus) {
    	
    	//scrolls down
    	jsExecute();
    	
    	//Their name
		waitUntilVisibilityOfElement(theirName);
		theirName.clear();
		theirName.sendKeys(thName);
		
		//Your name
		yourName.clear();
		yourName.sendKeys(yrName);
		
		//Click on send card button
		waitUntilElementToBeClickable(sendCardBtn);
		sendCardBtn.click();
		
		//Click on continue button
		waitUntilElementToBeClickable(contBtn);
		contBtn.click();
		
		//Click on Add msg button
		waitUntilElementToBeClickable(addMsgBtn);
		addMsgBtn.click();
		
		// Enter message and continue
		waitUntilVisibilityOfElement(inputMsg);
		inputMsg.clear();
		inputMsg.sendKeys(msg);
		continueBtn.click();
		
		//Enter email
		waitUntilVisibilityOfElement(email);
		email.clear();
		email.sendKeys(eml);
		
		//Enter confirm email
		cemail.clear();
		cemail.sendKeys(ceml);
		
		// Pick delivery date relative to today
		selectDatePlusDays(daysPlus); 
	}

    
    //Click on Add to cart button
    public void addToCart() {
        waitUntilElementToBeClickable(addToCart);
        addToCart.click();
        waitUntilDocumentReady();
     
    }
    
    
    // Read the review page header text for Assertion
    public String getreviewPageHeader() {
    	 waitUntilVisibilityOfElement(reviewPageHeader);
         return reviewPageHeader.getText().trim();
    }
    
    
    // Read the inline email error for Assertion
    public String getEmailErrorMsg() {
    	waitUntilVisibilityOfElement(emailErrorMsg);
    	return emailErrorMsg.getText().trim();
    }
    
  

    // Open date picker and select a date 'daysPlus' days from today
	public void selectDatePlusDays(int daysPlus) {
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    
		    // open the calendar
		    selectDate.click();
		
		    LocalDate localDate = LocalDate.now().plusDays(daysPlus);				// current date + daysPlus
		    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d"); 
		    String dateText = localDate.format(formatter);							// formatted text
	
		    //pick the date cell by aria-label containing "Month day"
		    WebElement dateCell = wait.until(ExpectedConditions.elementToBeClickable(
		        By.xpath("//table//td[contains(@aria-label,'" + dateText + "')]")
		    ));
		
		    // Use JS to ensure click
		    js.executeScript("arguments[0].click();", dateCell);
	}


}
