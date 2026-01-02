package com.stepDefinition;

import java.awt.AWTException;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.pages.AskYourQuePage;
import com.pages.BasePage;
import com.pages.EGiftCardFormPage;
import com.pages.GiftCardHomePage;
import com.pages.RemoveCardPage;
import com.pages.SearchQueryPage;

import com.parameters.ExcelReader;
import com.parameters.PropertyReader;
import com.setup.BaseSteps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class ProfileStepDef {
	
	// WebDriver and Page Object references
	WebDriver driver;
	GiftCardHomePage giftCard;
	EGiftCardFormPage egiftCard;
	RemoveCardPage removePage;
	SearchQueryPage searchPage;
	AskYourQuePage askQuePage;
    ExcelReader excel;
   
	
	 //------ Background -----------------
    @Given("User is on Gift Card page of Best Buy website")
	public void user_is_on_gift_card_page_of_best_buy_website() throws IOException, InterruptedException {
    	PropertyReader.loadProperties();

    	// Launch the browser with options
        String browser = PropertyReader.getData("browser");
        driver = BaseSteps.getDriver(browser);

        //Page Initialization
        giftCard = new GiftCardHomePage(driver);
        egiftCard= new EGiftCardFormPage(driver);
        removePage= new RemoveCardPage(driver);
        searchPage= new SearchQueryPage(driver);
        askQuePage= new AskYourQuePage(driver);
        excel = new ExcelReader(PropertyReader.getData("excel.path"));

        giftCard.openMoreBtn();
        giftCard.openGiftCardsModule();
        giftCard.selectCountry();
	}
	
    
	//--------------------- Scenario 1-------------------------
			/*
			 * Created By: Sayali
			 * Reviewed By: SME
			 * Motive: To validate e-gift card form with valid set of data
			 */
	
    
		@When("Navigate to Shop e-gift cards")
		public void navigate_to_shop_e_gift_cards() {
			giftCard.openEGiftCards();
		}
		
		@When("Enter valid sets of data from {int} and {int}")
		public void enter_valid_sets_of_data_from_and(Integer sheetNo, Integer rowNo) throws IOException {
				String[] cred = excel.validDataReader(sheetNo, rowNo); 					// Read valid data from Excel
			    int daysPlus = Integer.parseInt(PropertyReader.getData("daysAdd"));		// Read number of days to add
			    egiftCard.enterData(cred[0], cred[1], cred[2], cred[3], cred[4], daysPlus);
		}
		
		@When("click on Add to Cart button")
		public void click_on_add_to_cart_button() {
			egiftCard.addToCart();
		}
		
		// Verify it land on Review Cart page
		@Then("It should navigate to Review your cart page")
		public void it_should_navigate_to_review_your_cart_page() {
			String expectedMsg = PropertyReader.getData("reviewPage.sucess");
		    String actualMsg = egiftCard.getreviewPageHeader();
			Assert.assertTrue(actualMsg.equalsIgnoreCase(expectedMsg) || actualMsg.contains(expectedMsg),
			            "Expected page heading '" + expectedMsg + "' but found '" + actualMsg + "'");
		}

	
		
    
		  //--------------------- Scenario 2-------------------------
			/*
			 * Created By: Sayali
			 * Reviewed By: SME
			 * Motive:To validate e-gift card form with invalid set of data
			 */
		
		@When("Go to Shop e-gift cards")
		public void go_to_shop_e_gift_cards() {
			giftCard.openEGiftCards();
		}
		
		// Read invalid data from Excel
		@When("Enter invalid data from {int} and {int}")
		public void enter_invalid_data_from_and(Integer sheetNo, Integer rowNo) throws IOException {
			String[] cred = excel.validDataReader(sheetNo, rowNo); 
		    int daysPlus = Integer.parseInt(PropertyReader.getData("daysAdd"));
		    egiftCard.enterData(cred[0], cred[1], cred[2], cred[3], cred[4], daysPlus);
		}
		
		@When("click on Add to Cart")
		public void click_on_add_to_cart() {
			egiftCard.addToCart();
		}
		
		// Verify error message appears
		@Then("Error message display")
		public void error_message_display() {
			String expectedMsg = PropertyReader.getData("reviewPage.failure");
		    String actualMsg = egiftCard.getEmailErrorMsg();
			Assert.assertTrue(actualMsg.equalsIgnoreCase(expectedMsg) || actualMsg.contains(expectedMsg),
			            "Invalid email error msg not found");
		}
	    
	
    	//--------------------- Scenario 3-------------------------
  		/*
  		 * Created By: Sayali
  		 * Reviewed By: SME
  		 * Motive: To validate searching gift card and removing gift card from cart
  		 */
		
		// Search for gift card via header search
		@When("Search Gift card in searchbox")
		public void search_gift_card_in_searchbox() throws AWTException {
			// Type search text and submit
			removePage.searchText(PropertyReader.getData("searchData"));
		}
		
		// Add the searched item to cart
		@And("click Add to Cart")
		public void click_add_to_card() throws AWTException {
			removePage.clickOnAddToCart();
		}
		
		@And("Click on Remove")
		public void click_on_remove() {
			removePage.clickOnRemoveBtn();
		}
		
		// Read banner text after removal and Compare 
		@Then("Item should be removed")
		public void item_should_be_removed() {
			String actual = removePage.getRemoveMsg();
			Assert.assertEquals(actual, "We’ve removed this item from your cart.", "Product not found");
		}
		
		
		
		//--------------------- Scenario 4-------------------------
  		/*
  		 * Created By: Sayali
  		 * Reviewed By: SME
  		 * Motive: To validate Question and Answer section and search a query
  		 */
		
		@When("navigate to all occasion gift card page")
		public void navigate_to_all_occasion_gift_card_page() {
		   giftCard.openAllOcasionGiftCard();
		}
		
		@When("click on product")
		public void click_on_product() {
			searchPage.clickOnCard();
		}
		
		@When("click on question and answer section")
		public void click_on_question_and_answer_section() {
			searchPage.clickOnQueAnsBtn();
		}
		
		@When("enter data and click on search")
		public void enter_data_and_click_on_search(DataTable data) throws InterruptedException, AWTException {
			//Used DataTable key to fetch query from properties
			List<List<String>> rows = data.asLists(String.class);
			
			// Read a key from the DataTable (second row, first col)
		    String key = rows.get(1).get(0);          
		    String query = PropertyReader.getData(key); 
		    searchPage.searchData(query);
		}
		
		// Verify filter message matches expected
		@Then("see the results")
		public void see_the_results() {
			String actual = searchPage.getFilterMsg();
			String expected= PropertyReader.getData("qna.query1");
			Assert.assertTrue(actual.equalsIgnoreCase(expected) || actual.contains(expected),
		            "Filter not Applied");
		}
		
		
		//--------------------- Scenario 5-------------------------
  		/*
  		 * Created By: Sayali
  		 * Reviewed By: SME
  		 * Motive: To validate Ask your Question form  with valid set of data
  		 */
		
		@When("goto to all occasion gift card page")
		public void goto_to_all_occasion_gift_card_page() {
			giftCard.openAllOcasionGiftCard();
		}
		
		@When("click on card")
		public void click_on_card() {
			askQuePage.clickOnCard();
		}
		
		@When("goto question and answer section")
		public void goto_question_and_answer_section() {
			askQuePage.clickOnQueAnsBtn();
		}
		
		@When("click on Ask a question")
		public void click_on_ask_a_question() {
			askQuePage.clickOnAskQueBtn();
		}
		
		// Fill Ask Question form with valid data from Excel file
		@When("enter valid data from {int} and {int}")
		public void enter_valid_data_from_and(Integer sheetNo, Integer rowNo) throws IOException {
			String[] cred = excel.askYourQuedata(sheetNo, rowNo); 
			
			// Fill fields on the form
			askQuePage.typeData(cred[0], cred[1], cred[2]);
		}
		
		@When("Click on Preview button and submit button")
		public void click_on_preview_button_and_submit_button() throws InterruptedException {
			askQuePage.clickButton();
		}
		
		// Verify thank-you message
		@Then("It should navigate to Thank you page")
		public void it_should_navigate_to_thank_you_page() {
			String expectedMsg = PropertyReader.getData("thankYouPage");
		    String actualMsg = askQuePage.getThanksMsg();
			Assert.assertTrue(actualMsg.equalsIgnoreCase(expectedMsg) || actualMsg.contains(expectedMsg),
			            "Thank you Page not found");
		}

		
		//--------------------- Scenario 6-------------------------
  		/*
  		 * Created By: Sayali
  		 * Reviewed By: SME
  		 * Motive: To validate Ask your Question form  with invalid set of data
  		 */
		
		
		@When("goto all occasion gift card page")
		public void goto_all_occasion_gift_card_page() {
			giftCard.openAllOcasionGiftCard();
		}
		
		@And("click on item card")
		public void click_on_item_card() {
			askQuePage.clickOnCard();
		}
		
		@And("goto question and answer")
		public void goto_question_and_answer() {
			askQuePage.clickOnQueAnsBtn();
		}
		
		@And("click on Ask a question button")
		public void click_on_ask_a_question_button() {
			askQuePage.clickOnAskQueBtn();
		}
		
		// Fill with invalid data from excel file
		@And("enter invalid set of data from {int} and {int}")
		public void enter_invalid_set_of_data_from_and(Integer sheetNo, Integer rowNo) throws IOException {
			String[] cred = excel.askYourQuedata(sheetNo, rowNo); 
			askQuePage.typeData(cred[0], cred[1], cred[2]);
		}
		
		@And("Click on Preview button")
		public void click_on_preview_button() throws InterruptedException {
			askQuePage.clickPreview();
		}
		
		// Verify error message appears
		@Then("It should throw error")
		public void it_should_throw_error() {
			String expectedMsg = PropertyReader.getData("errorMsg");
		    String actualMsg = askQuePage.getErrorMsg();
			Assert.assertTrue(actualMsg.equalsIgnoreCase(expectedMsg) || actualMsg.contains(expectedMsg),
			            "Error Not found");
		}

		
			
	//	------------------------------Screenshot and teardown-------------------------------
		
		// Cucumber hook: runs after each scenario
		@After
		public void TakeScreenshot(Scenario scenario) {
			// Take screenshot bytes
			final byte[] screenshot= ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
			
			// Attach screenshot to repor
			scenario.attach(screenshot, "image/png", scenario.getName());
			
			// Close the browser session
			driver.quit();
		}
	

	
}
