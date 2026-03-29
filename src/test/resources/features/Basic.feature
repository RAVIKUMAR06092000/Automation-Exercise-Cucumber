Feature: Automation Exercise

Scenario: Testcase_11_Verify Subscription in Cart page
	Given user login to application
	When he tries to load the cart page
	Then he enters subscription email and verifies it

Scenario: Testcase_12_Add products in cart
	Given user login to application
	When he tries to load the product page
	Then he adds the first product to cart and continue shopping
	
Scenario: Testcase_13_Verify Product quantity in Cart
	Given user login to application
	When he tries to click on view_product on home page
	Then verify and increase the product quantity to four
	And add to cart and click on view cart and verify on cart page

Scenario: Testcase_14_Place Order: Register while Checkout
	Given user login to application
	When add product to cart and verify cart page and proceed to checkout
	Then click register or login and enter details verify account created and continue
	And verify logged in and proceed to checkout and verify address detail and review your order
	And enter description and enter payment details and confirm order
	Then verify success message and delete the account
	
Scenario: Testcase_15_Place Order: Register before Checkout
	Given user login to application
	When create account with signup or login button
	Then add products to cart and proceed to checkout
	And verify addressdetails and review your code and enter description to place order
	And enter payment details to confirm order and delete account 

Scenario: Testcase_16_Place Order: Login before Checkout
	Given user login to application
	When login to your account
	Then add products to cart and proceed to checkout
	And verify addressdetails and review your code and enter description to place order
	And enter payment details to confirm order and delete account 
	
Scenario: Testcase_17 Remove Products From Cart
	Given user login to application
	When add products to cart and click cart button
	Then click on X button and check it is removed

Scenario: Testcase_18 View Category Products
	Given user login to application
	And verify categories are visible on leftside bar
	Then move on to subcategory of women and verify women categories
	Then move on to subcategory of men and verify men categories

Scenario: Testcase_19 View & Cart Brand Products
	Given user login to application
	And click on products and verify brands are visible
	When clicked on any brand name verify the user is navigated to brands page and all brand products are displayed
	Then click on any other brand link and verify the user is navigated to that brand page

Scenario: Testcase_20 Search Products and Verify Cart After Login
	Given user login to application
	And click on Products and verify all products visible 
	And enter product name and click on search and verify all products related to search are visible 
	Then add products to cart and verify products are visible in cart
    And click on signup or login submit login details goto cart page and verify all the products are visible
	