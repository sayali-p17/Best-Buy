package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class GiftCardHomePage extends BasePage {
	
	//Locating elements
	@FindBy(how = How.XPATH, using = "//span[text()=\"More\"]")WebElement moreBtn;
	
	@FindBy(how = How.XPATH, using = "//a[normalize-space()='Gift Cards']")WebElement giftCardsMenu;
	
	@FindBy(how= How.LINK_TEXT, using = "United States") WebElement country;
	
    @FindBy(how= How.XPATH, using = "//span[text()=\"Best Buy E-Gift Cards*\"]") WebElement shopEGift;
    
    @FindBy(how = How.XPATH, using = "//a[contains(.,'All Best Buy Gift Cards')]") WebElement allGiftCards;
    
    @FindBy(how= How.XPATH, using = "//span[normalize-space()='Any Occasion Gift Cards']") WebElement allOcasionCard;
    

    //constructor
    public GiftCardHomePage(WebDriver driver) { 
    	super(driver); 
    }
    
    // Open "More" dropdown in top nav
    public void openMoreBtn(){
    	waitUntilElementToBeClickable(moreBtn);
    	moreBtn.click();
    }
     
    // Navigate to Gift Cards module
    public void openGiftCardsModule() {
    	waitUntilElementToBeClickable(giftCardsMenu);
        giftCardsMenu.click();
        waitUntilDocumentReady(); 
    }
    
    // Select country
    public void selectCountry() {
    	waitUntilElementToBeClickable(country);
    	country.click();
        waitUntilDocumentReady(); 
    }

    // Open E-Gift Cards page
    public void openEGiftCards() {
    	waitUntilElementToBeClickable(shopEGift);
    	jsExecute();
        shopEGift.click();
        waitUntilDocumentReady();
    }
    
    // Open the "All Gift Cards" listing page
    public void openAllGiftCards() {
    	waitUntilElementToBeClickable(allGiftCards);
        allGiftCards.click();
    }

    // Open the "Any Occasion Gift Cards" category
    public void openAllOcasionGiftCard() {
    	waitUntilElementToBeClickable(allOcasionCard);
    	allOcasionCard.click();
    }
}


