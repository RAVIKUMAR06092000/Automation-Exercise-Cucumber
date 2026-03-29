package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage
{
	private By cardName = By.xpath("//*[@name=\"name_on_card\"]");
	private By cardNumber = By.xpath("//*[@name=\"card_number\"]");
	private By cvv = By.xpath("//*[@name=\"cvc\"]");
	private By expiration = By.xpath("//*[@name=\"expiry_month\"]");
	private By year = By.xpath("//*[@name=\"expiry_year\"]");
	private By payAndConfirmOrder = By.id("submit");
	private By orderPlacedMessage = By.xpath("//p[contains(text(),\"Congratulations! Your order has been confirmed!\")]");
	private By downloadInvoice = By.xpath("//a[@href= '/download_invoice/900']");
	private By continueButton = By.xpath("//a[contains(text(),\"Continue\")]");
	
	public PaymentPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void enterPaymentsDetailsAndConfirmOrder()
	{
		type(cardName, "Ravi kumar");
		type(cardNumber,"1234 5678 9012 3456");
		type(cvv,"911");
		type(expiration,"12");
		type(year, "2019");
		click(payAndConfirmOrder);
	}
	
	public void verifySuccessMessage()
	{
		isDisplayed(orderPlacedMessage);
	}
	
	public void clickDownloadInvoice()
	{
		click(downloadInvoice);
	}
	
	public void clickContinue()
	{
		click(continueButton);
	}
	
}
