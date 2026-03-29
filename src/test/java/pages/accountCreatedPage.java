package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class accountCreatedPage extends BasePage{
	
	private By accountCreated = By.xpath("//b[contains(text(),\"Account Created!\")]");
	private By accountCreatedContinueButton = By.xpath("//*[contains(text(),\"Continue\")]");
	
	public accountCreatedPage(WebDriver driver)
	{
		super(driver);
	}
	
	public boolean accountCreated()
	{
		return isDisplayed(accountCreated);
		
	}
	public void clickContinue()
	{
		click(accountCreatedContinueButton);
	}

}
