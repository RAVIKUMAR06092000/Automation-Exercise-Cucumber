package StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BrandProductsPage;
import pages.CheckOutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.PaymentPage;
import pages.ProductDetailsPage;
import pages.ProductPage;
import pages.ViewCartPage;
import pages.accountCreatedPage;
import pages.deleteAccountPage;
import pages.signUpPage;
import sun.misc.Signal;
import utils.DriverFactory;

public class LoginSteps {
	
	WebDriver driver ;
	
	@Given ("user login to application")
	public void browserNavigationWithVerification()
	{
		driver = DriverFactory.getDriver();
		Assert.assertTrue(driver.getTitle().contains("Automation Exercise"), "Title does not match!");
	}
	
	@When("he tries to load the cart page")
	public void cartPageLoading()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickViewCartButton();
	}
	
	@Then ("he enters subscription email and verifies it")
	public void verifiesSubscriptionEmail()
	{
		driver.findElement(By.id("susbscribe_email")).sendKeys("ravikumar123@gmail.com");
		driver.findElement(By.id("subscribe")).click();
		WebElement message = driver.findElement(By.id("success-subscribe"));
		Assert.assertTrue((driver.findElement(By.id("success-subscribe")).isDisplayed()),"The message is not displayed");
	}
	
	@When("he tries to load the product page")
	public void productPageLoading()
	{
		driver = DriverFactory.getDriver();
		HomePage homepage = new HomePage(driver);
		homepage.clickProductsButton();
	}
	
	@Then("he adds the first product to cart and continue shopping")
	public void addProductAndContinueShopping()
	{
		driver = DriverFactory.getDriver();
		ProductPage productpage = new ProductPage(driver);
		productpage.addFirstTwoProductsToCart();
		HomePage homepage = new HomePage(driver);
		homepage.clickViewCartButton();
		
		ViewCartPage viewcartpage = new ViewCartPage(driver);
		viewcartpage.itemVisible();
		viewcartpage.descriptionVisible();
		viewcartpage.priceVisible();
		viewcartpage.totalPriceVisible();
		viewcartpage.quantity();
		
	}
	
	@When("he tries to click on view_product on home page")
	public void triesToClickOnView_ProductOnHomePage()
	{
		HomePage homepage = new HomePage(driver);
		homepage.viewProduct();
	}
	
	@Then("verify and increase the product quantity to four")
	public void verifyAndIncreaseQuantityToFour() throws InterruptedException
	{
		ProductDetailsPage productpage = new ProductDetailsPage(driver);
		productpage.getCurrentUrlAndVerify();
		productpage.increaseQuantityToFour();
	}
	
	@And("add to cart and click on view cart and verify on cart page")
	public void verifyOnCartPage()
	{
		ViewCartPage viewcartpage = new ViewCartPage(driver);
		HomePage homepage = new HomePage(driver);
		homepage.clickViewCartButton();
		viewcartpage.productDisplayedWithExactQuantity();
	}
	
	@When("add product to cart and verify cart page and proceed to checkout")
	public void addProductToCartAndVerifyCartPage()
	{
		ProductPage productpage = new ProductPage(driver);
		productpage.addFirstTwoProductsToCart();
		
		HomePage homepage = new HomePage(driver);
		homepage.clickViewCartButton();

		ViewCartPage viewcartpage = new ViewCartPage(driver);
		viewcartpage.viewCartPageVisible();
		viewcartpage.proceedToCheckOut();
	}
	
	@Then("click register or login and enter details verify account created and continue")
	public void verifyAccountCreatedAndContinue()
	{
		ViewCartPage viewcartpage = new ViewCartPage(driver);
		viewcartpage.clickOnRegisterOrLogin();
		HomePage homepage = new HomePage(driver);
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterSignUpDetails();
		signUpPage signuppage = new signUpPage(driver);
		signuppage.enterAccountInformation();
		signuppage.addressInformation();
		signuppage.createAccount();
		accountCreatedPage accountcreatedpage = new accountCreatedPage(driver);
		accountcreatedpage.accountCreated();
		accountcreatedpage.clickContinue();
	}
	
	@And("verify logged in and proceed to checkout and verify address detail and review your order")
	public void verifyLoggedInAndVerifyAddressDetails_ThenMoveOnToReviewYourOrder()
	{
		HomePage homepage = new HomePage(driver);
		homepage.isLoggedInVisible();
		homepage.clickViewCartButton();
		ViewCartPage viewcartpage = new ViewCartPage(driver);
		viewcartpage.proceedToCheckOut();
      	CheckOutPage checkoutpage = new CheckOutPage(driver);
		checkoutpage.isAddressDetailVisible();
		checkoutpage.isReviewYourOrderVisible();
		checkoutpage.descriptionDetailsAndPlaceOrder();
	}
	
	@And("enter description and enter payment details and confirm order")
	public void enterDescriptionDetailsAndEnterPaymentToConfirmOrder()
	{
		PaymentPage paymentpage = new PaymentPage(driver);
		paymentpage.enterPaymentsDetailsAndConfirmOrder();
		paymentpage.verifySuccessMessage();
	}
	
	@Then("verify success message and delete the account")
	public void verifySuccessMessageAndDeleteAccount()
	{
		LoginPage loginpage = new LoginPage(driver);
		loginpage.deleteAccount();
		deleteAccountPage deleteaccountpage = new deleteAccountPage(driver);
		deleteaccountpage.accountDelete();
	}
	
	@When("create account with signup or login button")
	public void createAccountWithSignUpOrLoginButton()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickSignupLogin();
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterSignUpDetails();
		
		signUpPage signuppage = new signUpPage(driver);
		signuppage.enterAccountInformation();
		signuppage.addressInformation();
		signuppage.createAccount();
		accountCreatedPage accountcreatedpage = new accountCreatedPage(driver);
		accountcreatedpage.accountCreated();
		accountcreatedpage.clickContinue();
	}
	
	@Then("add products to cart and proceed to checkout")
	public void addProductsToCartAndProceedToCheckOut()
	{
		HomePage homepage = new HomePage(driver);
		homepage.isLoggedInVisible();
		homepage.addFirstTwoProductsToCart();
		homepage.clickViewCartButton();
		
		ViewCartPage viewcartpage = new ViewCartPage(driver);
		viewcartpage.viewCartPageVisible();
		viewcartpage.proceedToCheckOut();
	}
	
	@And("verify addressdetails and review your code and enter description to place order")
	public void verifyAddressDetailsAndReviewYourCodeAndEnterDescriptionToPlaceOrder()
	{
		CheckOutPage checkoutpage = new CheckOutPage(driver);
		checkoutpage.isReviewYourOrderVisible();
		checkoutpage.isAddressDetailVisible();
		checkoutpage.descriptionDetailsAndPlaceOrder();	
	}
	
	@And("enter payment details to confirm order and delete account")
	public void enterPaymentDetailsToConfirmOrderAndDeleteAccount()
	{
		PaymentPage paymentpage = new PaymentPage(driver);
		paymentpage.enterPaymentsDetailsAndConfirmOrder();
		paymentpage.verifySuccessMessage();
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.deleteAccount();
		deleteAccountPage deleteaccountpage = new deleteAccountPage(driver);
		deleteaccountpage.accountDelete();
	}
	
	@When("login to your account")
	public void logintToYoourAccount()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickSignupLogin();
		
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterLoginDetails();
		homepage.isLoggedInVisible();	
	}
	
	@When("add products to cart and click cart button")
	public void addProductsToCartAndClickCartButton()
	{
		HomePage homepage = new HomePage(driver);
		homepage.addFirstTwoProductsToCart();
		homepage.clickViewCartButton();
	}
	
	@Then("click on X button and check it is removed")
	public void ClickOnXButtonAndCheckItIsRemoved()
	{
		ViewCartPage viewcart = new ViewCartPage(driver);
		viewcart.removeFirstProduct();
		viewcart.verifyFirstProductIsRemoved();
	}
	
	@And("verify categories are visible on leftside bar")
	public void verifyCategoiesAreVisible()
	{
		HomePage homepage = new HomePage(driver);
		homepage.categoryVisible();
	}
	
	@Then("move on to subcategory of women and verify women categories")
	public void verifySubCategoryOfWomen() throws InterruptedException
	{
		HomePage homepage = new HomePage(driver);
		homepage.verifyWomenCategoryAndMoveToSubCategory();
	}
	
	@Then("move on to subcategory of men and verify men categories")
	public void acv() throws InterruptedException
	{
		HomePage homepage = new HomePage(driver);
		homepage.verifyMenCategoryAndMoveToSubCategory();
	}
	
//	And click on products and verify brands are visible
//	When clicked on any brand name verify the user is navigated to brands page and all brand products are displayed
//	Then click on any other brand link and verify the user is navigated to that brand page
	
	@And("click on products and verify brands are visible")
	public void clickOnProductsAndVerifyBrands()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickProductsButton();
		homepage.brandsVisible();
	}
	
	@When("clicked on any brand name verify the user is navigated to brands page and all brand products are displayed")
	public void clickOnMadameBrand()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickOnProductMadame();
		
		BrandProductsPage brandproductpage = new BrandProductsPage(driver); 
		brandproductpage.verifyBrandMadameProductsVisible();
	}
	
	@Then("click on any other brand link and verify the user is navigated to that brand page")
	public void clickOnPoloBrand()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickOnProductPolo();
		
		BrandProductsPage brandproductpage = new BrandProductsPage(driver); 
		brandproductpage.verifyBrandPoloProductsVisible();
	}
	
	@And("click on Products and verify all products visible")
	public void  clickProductsAndVerifyAllProductsVisible()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickProductsButton();
		ProductPage productpage = new ProductPage(driver);
		productpage.isAllProductsVisible();
	}
	
	@And("enter product name and click on search and verify all products related to search are visible")
	public void enterProductAndSearchThenVerifyAllProductsRelatedToSearch()
	{
		ProductPage productpage = new ProductPage(driver);
		productpage.searchProductAndVerify();
	}
	
	@Then("add products to cart and verify products are visible in cart")
	public void addProductsToCartAndVerifyProductsAreVisible()
	{
		ProductPage productpage = new ProductPage(driver);
		productpage.addProductToCart();
		HomePage homepage = new HomePage(driver);
		homepage.clickViewCartButton();
		ViewCartPage viewcartpage = new ViewCartPage(driver);
		viewcartpage.verifyProductIsVisible();
	}
	
	@And("click on signup or login submit login details goto cart page and verify all the products are visible")
	public void loginAndVerifyAllProductsAreVisibleInCartPage()
	{
		HomePage homepage = new HomePage(driver);
		homepage.clickSignupLogin();
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterLoginDetails();
		homepage.clickViewCartButton();
		ViewCartPage viewcartpage = new ViewCartPage(driver);
		viewcartpage.verifyProductIsVisible();
		
	}
	
}
