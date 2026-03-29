package pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.TestDataGenerator;

public class LoginPage extends BasePage{

	private By newUserSignUpText = By.xpath("//h2[text()='New User Signup!']");
	private By newUserName = By.name("name");
	private By emailAddress = By.xpath("//input[@data-qa=\"signup-email\"]");
	private By Signup = By.xpath("//button[contains(text(),\"Signup\")]");
	private By loggedInAs = By.xpath("//a[contains(text(),\"Logged in as \")]");
	private By deleteAccountButton = By.xpath("//a[contains(text(), \"Delete Account\")]");
	private By loginToYourAccount = By.xpath("//h2[contains(text(),\"Login to your account\")]");
	private By loginEmailAddress = By.xpath("//input[@data-qa=\"login-email\"]");
	private By password = By.name("password");
	private By loginButton = By.xpath("//button[contains(text(),\"Login\")]");
	private By invalidEmailOrPassword = By.xpath("//p[contains(text(), \"Your email or password is incorrect!\")]");
	private By emailAlreadyExist =  By.xpath("//p[contains(text(),\"Email Address already exist\")]");
	
	
	String email = TestDataGenerator.generalEmail();
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	public String isNewUserSignUpVisible()
	{
		return getText(newUserSignUpText);
	}
	
	public String isLoginToYourAccountVisible()
	{
		waitForVisibilityOfElement(loginToYourAccount);
		return getText(loginToYourAccount);
	}
	
	public void enterSignUpDetails()
	{
		waitForVisibilityOfElement(newUserName);
		type(newUserName,"RaviNs");
		waitForVisibilityOfElement(emailAddress);
		type(emailAddress, email);
		waitForVisibilityOfElement(Signup);
		click(Signup);
	}
	
	public void enterLoginDetails()
	{
		waitForVisibilityOfElement(loginEmailAddress);
		type(loginEmailAddress, "ravikumar123@gmail.com");
		waitForVisibilityOfElement(password);
		type(password, "123");
		waitForVisibilityOfElement(loginButton);
		isClickable(loginButton);
		click(loginButton);
	}
	
	public void enterIncorrectLoginDetails()
	{
		waitForVisibilityOfElement(loginEmailAddress);
		type(loginEmailAddress, "ravikumar12323@gmail.com");
		waitForVisibilityOfElement(password);
		type(password, "123456");
		click(loginButton);
	}
	
	public void enterExistingSignUpEmailDetails()
	{
		waitForVisibilityOfElement(newUserName);
		type(newUserName, "Ravi kumar");
		waitForVisibilityOfElement(emailAddress);
		type(emailAddress, "ravikumar123@gmail.com");
		click(Signup);
	}

	public void deleteAccount()
	{
		isDisplayed(loggedInAs);
		click(deleteAccountButton);
	}
	
	public void isInvalidEmailOrPasswordVisible()
	{
		waitForVisibilityOfElement(invalidEmailOrPassword);
		isDisplayed(invalidEmailOrPassword);
	}
	
	public void isAlreadyExistEmailVisible()
	{
		waitForVisibilityOfElement(emailAlreadyExist);
		isDisplayed(emailAlreadyExist);
	}
	
//	public void login_to_your_account(WebDriver driver)
//	{
//		driver.findElement(By.xpath("//input[@data-qa=\"login-email\"]"));
//	}
}