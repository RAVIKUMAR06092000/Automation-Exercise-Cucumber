package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContactUsPage extends BasePage{
	
	private By name = By.name("name");
	private By email = By.name("email");
	private By subject = By.name("subject");
	private By message = By.name("message");
	private By subscribeMail = By.id("susbscribe_email");
	private By submit = By.name("submit");
	

	public void contact_us_name()
	{
		type(name,"Testing purpose");
	}
	
	public void contact_us_email()
	{
		type(email,"test@gmail.com");
	}
	
	public void contact_us_subject()
	{
		type(subject, "This is For testing purpose only....");
	}
	
	public void contact_us_message()
	{
		type(message,"This is a sample message to verify the textbox accepts"
				+ " text input correctly and stores the typed content without errors.");
	}
	
	public void contact_us_subscribe_mail()
	{
		type(subscribeMail,"Test@gmail.com");
	}
	
	public void contact_us_submit()
	{
		click(submit);
	}
	
	public ContactUsPage(WebDriver driver)
	{
		super(driver);
	}
	
}