package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ViewCartPage extends BasePage{
	
	private By subscriptionEmail = By.xpath("//a[contains(text(),'Contact us')]");
	private By submitButton = By.id("subscribe");
	private By product1 = By.id("product-1");
	private By description1 = By.xpath("//a[contains(text(),\"Blue Top\")]");
	private By price1 = By.xpath("//p[contains(text(),\"Rs. 500\")]");
	private By quantity = By.xpath("//td[contains(@class,'cart_quantity')]//button[normalize-space()='1']");
	private By totalPrice1 = By.xpath("//p[@class='cart_total_price' and normalize-space()='Rs. 500']");
	
	private By product2 = By.id("product-2");
	private By description2 = By.xpath("//a[contains(text(),\"Men Tshirt\")]");
	private By price2 = By.xpath("//p[contains(text(),\"Rs. 400\")]");
	private By totalPrice2 = By.xpath("//p[@class='cart_total_price' and normalize-space()='Rs. 400']");
	
	private By item = By.xpath("//td[@class=\"cart_product\"]");
	private By quantity1 = By.xpath("//td[contains(@class,'cart_quantity')]");
	private By proceedToCheckOut = By.xpath("//a[contains(@class,'check_out')]");
	private By registerLoginButton = By.xpath("//a[@href = \"/login\"]/u[contains(text(),\"Register / Login\")]");
	
	private By viewCartPage = By.xpath("//li[contains(@class,'active')]");
	private By xButton = By.xpath("(//i[@class=\"fa fa-times\"])[1]");
	private By product = By.className("cart_product");
	
	public ViewCartPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void cart_subscription_email()
	{
		type(subscriptionEmail,"ravikumar123@gmail.com");
	}
	
	public void cart_submit_button()
	{
		click(submitButton);
	}
	
	public void itemVisible()
	{
		isDisplayed(product1);
		isDisplayed(product2);
	}
	
	public void descriptionVisible()
	{
		isDisplayed(description1);
		isDisplayed(description2);
	}
	
	public void priceVisible()
	{
		isDisplayed(price1);
		isDisplayed(price2);
	}
	
	public void quantity()
	{
		isDisplayed(quantity);
	}
	
	public void totalPriceVisible()
	{
		isDisplayed(totalPrice1);
		isDisplayed(totalPrice2);
	}
	
	public void productDisplayedWithExactQuantity()
	{
		isDisplayed(item);
		isDisplayed(quantity1);
	}
	
	public void proceedToCheckOut()
	{
		waitForVisibilityOfElement(proceedToCheckOut);
		click(proceedToCheckOut);
	}
	
	public void clickOnRegisterOrLogin()
	{
		click(registerLoginButton);
	}
	
	public void viewCartPageVisible()
	{
		waitForVisibilityOfElement(viewCartPage);
		isDisplayed(viewCartPage);
	}
	
	public void removeFirstProduct()
	{
		waitForVisibilityOfElement(xButton);
		click(xButton);
	}
	
	public boolean verifyFirstProductIsRemoved()
	{
		return	isDisplayed(product1);
	}
	
	public void verifyProductIsVisible()
	{
		waitForVisibilityOfElement(product);
		isDisplayed(product);
	}
}
