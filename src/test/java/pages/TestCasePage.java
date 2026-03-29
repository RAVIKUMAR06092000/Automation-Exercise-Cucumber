package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasePage extends BasePage {
	
	private By testCasePageTitle = By.xpath("//h2[@class =\"title text-center\"]");
	//b[contains(text(),"Test Cases")]
	//h2[@class ="title text-center"]
	
	
	public TestCasePage(WebDriver driver)
	{
		super(driver);
	}
	
	public void isTitleVisible()
	{
		waitForVisibilityOfElement(testCasePageTitle);
		isDisplayed(testCasePageTitle); 
	}
	
}
