package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutPage extends BasePage
{
	private By addressDetail = By.xpath("//h2[contains(text(),\"Address Details\")]");
	private By reviewYourOrder = By.xpath("//h2[contains(text(),\"Review Your Order\")]");
	private By description = By.xpath("//textarea[@class = \"form-control\"]");
	private By placeOrder = By.xpath("//a[@href = \"/payment\"]");
	
	
	public CheckOutPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void isAddressDetailVisible()
	{
		isDisplayed(addressDetail);
	}
	
	public void isReviewYourOrderVisible()
	{
		isDisplayed(reviewYourOrder);
	}
	
	public void descriptionDetailsAndPlaceOrder()
	{
		type(description,"This is the detailed description of the products purchased.");
		click(placeOrder);
	}
	
}
