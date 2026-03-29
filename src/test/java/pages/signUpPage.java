package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class signUpPage extends BasePage{
	
	private By title = By.id("uniform-id_gender1");
	private By newUserPassword = By.id("password");
	private By days = By.id("days");
	private By month = By.id("months");
	private By year = By.id("years");
	private By checkBox = By.id("optin");
	private By firstName = By.id("first_name");
	private By lastName = By.id("last_name");
	private By company = By.id("company");
	private By address1 = By.id("address1");
	private By country = By.xpath("//*[@id=\"country\"]/option[1]");
	private By state = By.id("state");
	private By city = By.id("city");
	private By zipcode = By.id("zipcode");
	private By mobileNumber = By.id("mobile_number");
	private By createAccount = By.xpath("//button[contains(text(),\"Create Account\")]");
	
	
	public signUpPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void enterAccountInformation()
	{
		waitForVisibilityOfElement(title);
		click(title);
		waitForVisibilityOfElement(newUserPassword);
		type(newUserPassword, "RaviNs");
		waitForVisibilityOfElement(days);
		type(days,"12");
		waitForVisibilityOfElement(month);
		type(month , "12");
		waitForVisibilityOfElement(year);
		type(year, "2012");
		waitForVisibilityOfElement(checkBox);
		click(checkBox);

	}
	
	public void addressInformation()
	{
		type(firstName, "Ravi");
		type(lastName, "Kumar P");
		type(company, "Maersk");
		type(address1, "123,abc,city-098");
		click(country);
		type(state, "TamilNadu");
		type(city, "Coimbatore");
		type(zipcode, "641098");
		type(mobileNumber, "1234566789");
	}
	
	public void createAccount()
	{
		click(createAccount);
	}


}
