package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {
	
	private By productsVisible = By.xpath("//h2[contains(normalize-space(.), \'All Products\')]");
	private By searchBox = By.xpath("//input[@name = \"search\"]");
	private By searchButton = By.id("submit_search");
	private By viewproduct = By.cssSelector(".fa.fa-plus-square");
	private By searchedProductText = By.xpath("//h2[contains(text(),\"Searched Products\")]");
	private By searchedProduct = By.xpath("(//p[contains(text(),\"Beautiful Peacock Blue Cotton Linen Saree\")])[1]");
	
	private By product1 = By.xpath("//div[@class=\"features_items\"]/div[2]");
	private By addToCartP1 = By.xpath("(//a[contains(@class,'add-to-cart')])[1]");
	private By continueShoppingButton = By.xpath("//button[@data-dismiss=\"modal\"]");
	
	private By product2 = By.xpath("//div[@class=\"features_items\"]/div[3]");
	private By addToCartP2 = By.xpath("(//a[contains(@class,'add-to-cart')])[3]");
	
	public ProductPage(WebDriver driver)
	{
		super(driver);
	}
	
	public boolean isAllProductsVisible()
	{
		waitForVisibilityOfElement(productsVisible);
		return isDisplayed(productsVisible);
	}
	
	public void clickOnSearchBoxAndEnterProductName()
	{
		type(searchBox, "sleeveless");
		click(searchButton);
	}
	
	public void clickViewProduct()
	{
		waitForVisibilityOfElement(viewproduct);
		click(viewproduct);
	}
	
	
	public void addFirstTwoProductsToCart()
	{
		waitForVisibilityOfElement(product1);
		isClickable(product1);
		scrollToElement(product1);
		waitForVisibilityOfElement(addToCartP1);
		click(addToCartP1);
		waitForVisibilityOfElement(continueShoppingButton);
		click(continueShoppingButton);
		
		waitForVisibilityOfElement(product2);
		isClickable(product2);
		scrollToElement(product2);
		waitForVisibilityOfElement(addToCartP2);
		click(addToCartP2);
		waitForVisibilityOfElement(continueShoppingButton);
		click(continueShoppingButton);
	}
	
	public void searchProductAndVerify()
	{
		waitForVisibilityOfElement(searchBox);
		type(searchBox,"Beautiful Peacock Blue Cotton Linen Saree");
		click(searchButton);
		waitForVisibilityOfElement(searchedProductText);
		isDisplayed(searchedProduct);
	}
	
	public void addProductToCart()
	{
		waitForVisibilityOfElement(product1);
		isClickable(product1);
		scrollToElement(product1);
		waitForVisibilityOfElement(addToCartP1);
		click(addToCartP1);
		waitForVisibilityOfElement(continueShoppingButton);
		click(continueShoppingButton);
	}
	
}