package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage
{
	private By singnup_loginbutton = By.xpath("//a[contains(text(),' Signup / Login')]");
	private By contact_Us_Page = By.xpath("//a[contains(text(),'Contact us')]");
	private By loggedInAs = By.xpath("//a[contains(text(),\"Logged in as\")]");
	private By logOutButton = By.xpath("//a[contains(text(),\"Logout\")]");
	private By viewCartButton = By.xpath("//a[contains(text(),'Cart')]");
	private By testCaseButton = By.xpath("//a[contains(text(),\"Test Cases\")]");
	private By productsButton = By.xpath("//a[@href='/products']");

	private By subscription = By.xpath("//h2[contains(text(),\"Subscription\")]");
	private By subscriptionEmail = By.id("susbscribe_email");
	private By subscriptionArrowButton = By.id("subscribe");
	private By subscriptionMessage = By.xpath("//div[contains(text(),\"You have been successfully subscribed!\")]");
	private By viewProduct = By.xpath("//a[@href=\"/product_details/1\"]");
	
	private By product1 = By.xpath("//div[@class=\"features_items\"]/div[2]");
	private By addToCartP1 = By.xpath("(//a[contains(@class,'add-to-cart')])[1]");
	private By continueShoppingButton = By.xpath("//button[@data-dismiss=\"modal\"]");
	
	private By product2 = By.xpath("//div[@class=\"features_items\"]/div[3]");
	private By addToCartP2 = By.xpath("(//a[contains(@class,'add-to-cart')])[3]");
	
	private By category = By.xpath("//h2[contains(text(),\"Category\")]");
	private By women = By.xpath("//*[@href= '#Women']");
	private By dress = By.xpath("//a[@href=\"/category_products/1\"]");
	private By men = By.xpath("//a[@href=\"#Men\"]");
	private By Tshirt = By.xpath("//a[@href=\"/category_products/3\"]");
	
	private By brands = By.xpath("//h2[contains(text(),\"Brands\")]");
	private By brandMadame = By.xpath("//a[@href=\"/brand_products/Madame\"]");
	private By brandPolo = By.xpath("//a[@href=\"/brand_products/Polo\"]");
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
 
	public String fetchHomePageTitle() 
	{
		return getPageTitle();
	}

	public boolean isHomePageVisible()
	{
		return driver.getTitle().contains("Automation Exercise");
	}

	public void view_cart()
	{
		driver.findElement(viewCartButton);
	}

	public void move_To_Contact_Us_page()
	{
		driver.findElement(contact_Us_Page);
	}

	public void clickSignupLogin() 
	{
		waitForVisibilityOfElement(singnup_loginbutton);
		click(singnup_loginbutton);
	}
	
	public void clickContactUsPage()
	{
		waitForVisibilityOfElement(contact_Us_Page);
		click(contact_Us_Page);
	}
	
	public void clickViewCartButton()
	{
		click(viewCartButton);
	}
	
	public void clickTestCaseButton()
	{
		click(testCaseButton);
	}
	
	public void clickProductsButton()
	{
		waitForVisibilityOfElement(productsButton);
		click(productsButton);
	}
	
	public void isLoggedInVisible()
	{
		waitForVisibilityOfElement(loggedInAs);
		isDisplayed(loggedInAs);
	}
	
	public void logOutUser()
	{
		click(logOutButton);
	}
	
	public boolean isSubscriptionVisible()
	{
		return isDisplayed(subscription);
	}
	
	public void typeSubscEmailAndOk()
	{
		type(subscriptionEmail, "ravi.kumar.123@gmail.com");
		click(subscriptionArrowButton);
		isDisplayed(subscriptionMessage);
	}
	
	public void viewProduct()
	{
		waitForVisibilityOfElement(viewProduct);
		isClickable(viewProduct);
		scrollToElement(viewProduct);
		click(viewProduct);
	}
	
	public void addFirstTwoProductsToCart()
	{
		waitForVisibilityOfElement(product1);
		isClickable(product1);
		scrollToElement(product1);
		waitForVisibilityOfElement(addToCartP1);
		click(addToCartP1);
		waitForVisibilityOfElement(continueShoppingButton);
		click(continueShoppingButton);
		
		waitForVisibilityOfElement(product2);
		isClickable(product2);
		scrollToElement(product2);
		waitForVisibilityOfElement(addToCartP2);
		click(addToCartP2);
		waitForVisibilityOfElement(continueShoppingButton);
		click(continueShoppingButton);
	}
	
	public void categoryVisible()
	{
		waitForVisibilityOfElement(category);
		scrollToElement(category);
		isDisplayed(category);
	}
	
	public void brandsVisible()
	{
		waitForVisibilityOfElement(brands);
		isDisplayed(brands);
	}
	
	public void verifyWomenCategoryAndMoveToSubCategory() throws InterruptedException
	{
		waitForVisibilityOfElement(women);
		scrollToElement(women);
		Thread.sleep(6000);
		System.out.println("Inside the women.................");
		click(women);
		waitForVisibilityOfElement(dress);
		scrollToElement(dress);
		System.out.println("Inside the dress.................");
		click(dress);
	}
	
	public void verifyMenCategoryAndMoveToSubCategory() throws InterruptedException
	{
		waitForVisibilityOfElement(men);
		scrollToElement(men);
		Thread.sleep(2000);
		click(men);
		waitForVisibilityOfElement(Tshirt);
		scrollToElement(Tshirt);
		click(Tshirt);
	}
	
	public void clickOnProductMadame()
	{
		waitForVisibilityOfElement(brandMadame);
		click(brandMadame);
	}
	
	public void clickOnProductPolo()
	{
		waitForVisibilityOfElement(brandPolo);
		click(brandPolo);
	}
	
}