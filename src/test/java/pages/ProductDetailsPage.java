package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ProductDetailsPage extends BasePage{
	
	private By productName = By.xpath("//h2[contains(text(),\"Blue Top\")]");
	private By category = By.xpath("//p[contains(text(), \"Category:\")]");
	private By price = By.xpath("//span[contains(text(), \"Rs.\")]");
	private By availability = By.xpath("//b[contains(text(), \"Availability\")]");
	private By condition = By.xpath("//b[contains(text(), \"Condition\")]");
	private By brand = By.xpath("//b[contains(text(), \"Brand\")]");
	private By quantity = By.id("//input[@type='number' and @id='quantity']");
	private By addToCart = By.xpath("//button[@type = \"button\"]");
	private By continueShopping = By.xpath("//button[@data-dismiss = \"modal\"]");
	
	public ProductDetailsPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void isDetailedDetailIsVisible()
	{
		waitForVisibilityOfElement(productName);
		isDisplayed(productName);
		waitForVisibilityOfElement(category);
		isDisplayed(category);
		waitForVisibilityOfElement(price);
		isDisplayed(price);
		waitForVisibilityOfElement(availability);
		isDisplayed(availability);
		waitForVisibilityOfElement(condition);
		isDisplayed(condition);
		waitForVisibilityOfElement(brand);
		isDisplayed(brand);
	}
	
	public void getCurrentUrlAndVerify() throws InterruptedException
	{
		Thread.sleep(10000);
		String currenturl = driver.getCurrentUrl();
		Thread.sleep(10000);
		System.out.println(currenturl);
		Assert.assertTrue(currenturl.contains("product_details/1"),"URL does not contain expected text");
		System.out.println("Current URL passed");
	}
	
	public void increaseQuantityToFour()
	{
		waitForVisibilityOfElement(addToCart);
		click(addToCart);
		click(continueShopping);
	}
	
	
}
