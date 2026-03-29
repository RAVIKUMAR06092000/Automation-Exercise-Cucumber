package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BrandProductsPage extends BasePage
{
	private By madameProductsPage = By.xpath("//h2[contains(text(),\"Brand - Madame Products\")]");
	private By poloProductsPage = By.xpath("//h2[contains(text(),\"Brand - Polo Products\")]");
	
	public BrandProductsPage(WebDriver driver)
	{
		super(driver);
	}
	
	public void verifyBrandMadameProductsVisible()
	{
		waitForVisibilityOfElement(madameProductsPage);
		isDisplayed(madameProductsPage);
	}
	
	public void verifyBrandPoloProductsVisible()
	{
		waitForVisibilityOfElement(poloProductsPage);
		isDisplayed(poloProductsPage);
	}
	
}