package com.pages;

import java.awt.AWTException;
import java.awt.Point;
import java.awt.Robot;
import java.awt.event.InputEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class RemoveCardPage extends BasePage{
	
	//Locating elements
	@FindBy(how= How.ID, using= "autocomplete-search-bar") WebElement searchBar; 
	
	@FindBy(css = "li[data-testid='6576811'] button[data-test-id='add-to-cart']")WebElement addToCart;

	@FindBy(how= How.XPATH, using= "//button[@title=\"Remove\"]") WebElement remove;
	
	@FindBy(css = "div.removed-item-info__message > span")WebElement removeMsg;

	

	//constructor
	public RemoveCardPage(WebDriver driver) {
		super(driver);
	}
	

	// Search gift card in search bar and hit Enter through Robot
	public void searchText(String text) {
        waitUntilElementToBeClickable(searchBar);
        searchBar.sendKeys(text);
        
        try {
            enterKey();
        } catch (RuntimeException e) {
            throw e;
        }
        
     // ensure page updates after search
        waitUntilDocumentReady();
    }

	
	// Click Add to Cart for the targeted item
	public void clickOnAddToCart(){
		waitUntilVisibilityOfElement(addToCart);
		scrollByActions(0,470);
		addToCart.click();
		waitUntilDocumentReady();
	}
	
	
	// Click Remove button on the cart item
	public void clickOnRemoveBtn() {
		waitUntilElementToBeClickable(remove);
		remove.click();
		waitUntilDocumentReady();
	}
	

	 // Read the removal confirmation message
	public String getRemoveMsg() {
    	waitUntilVisibilityOfElement(removeMsg);
    	return removeMsg.getText().trim();
    }

}
