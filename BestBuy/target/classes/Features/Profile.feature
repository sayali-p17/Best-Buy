Feature: To test the Gift card module of Best Buy website

Background:
	Given User is on Gift Card page of Best Buy website
	
@validEGiftCard
Scenario Outline: To validate e-gift card form with valid set of data
	When Navigate to Shop e-gift cards
	And Enter valid sets of data from <sheetno> and <rowno>
	And click on Add to Cart button
	Then It should navigate to Review your cart page
	
Examples:
	|sheetno |rowno |
	|0       |1     |
	|0       |2     |
	|0       |3     |
	


@invalidEGiftCard
Scenario Outline: To validate e-gift card form with invalid set of data
	When Go to Shop e-gift cards
	And Enter invalid data from <sheetno> and <rowno>
	And click on Add to Cart
	Then Error message display
	
Examples:
	|sheetno |rowno |
	|1       |1    	|
	|1       |2     |
	|1       |3     |
   

@removeGiftCard
Scenario: To validate searching gift card and removing gift card from cart
	When Search Gift card in searchbox
	And click Add to Cart
	And Click on Remove
    Then Item should be removed
    
    

@searchQuery
Scenario: To validate Question and Answer section and search a query
  When navigate to all occasion gift card page
  And click on product
  And click on question and answer section
  And enter data and click on search
    | key        |
    | qna.query1 |
  Then see the results



@askYourQue
Scenario Outline:  To validate Ask your question form with valid set of data
	When goto to all occasion gift card page
  	And click on card
  	And goto question and answer section
	And click on Ask a question
	And enter valid data from <sheetno> and <rowno>
	And Click on Preview button and submit button
	Then It should navigate to Thank you page
	
Examples:
	|sheetno |rowno |
	|2       |1     |
	|2       |2     |
	|2       |3     |
	
	
	
@askYourQueInvalid
Scenario Outline:  To validate Ask your question form with invalid set of data
	When goto all occasion gift card page
  	And click on item card
  	And goto question and answer 
	And click on Ask a question button
	And enter invalid set of data from <sheetno> and <rowno>
	And Click on Preview button
	Then It should throw error
	
Examples:
	|sheetno |rowno |
	|3       |1     |
	|3       |2     |
	|3       |3     |
	
	

