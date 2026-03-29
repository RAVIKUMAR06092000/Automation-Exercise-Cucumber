package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptExecutor;

public class BasePage 
{
	protected WebDriver driver;
	public BasePage(WebDriver driver)
    {
        this.driver = driver;
    }

	public String getPageTitle()
    {
        return driver.getTitle();
    }
    
    public void click(By locator)
    {
    		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    	    WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
    		driver.findElement(locator).click();
    }
    
    public void type(By locator, String text)
    {
    		driver.findElement(locator).sendKeys(text);
    }
    
    public void types(By locator)
    {
		driver.findElement(locator).sendKeys(Keys.CONTROL + "a");  // select existing value
		driver.findElement(locator).sendKeys(Keys.DELETE);         // delete it
		driver.findElement(locator).sendKeys(String.valueOf("4"));
    }
    
    public boolean isDisplayed(By locator)
    {
    		return driver.findElement(locator).isDisplayed();
    }
    
    public String getText(By locator)
    {
    		return driver.findElement(locator).getText();
    }
    
    public void clear(By locator)
    {
    		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	    WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    	    
    	    element.clear();
    }
    
    public void isClickable(By locator)
    {
    		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    		wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
	    
    public void waitForVisibilityOfElement(By locator)
    {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    public void acceptAlert()
    {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    	Alert alert = wait.until(ExpectedConditions.alertIsPresent());
	    	alert.accept();
    }
    
    public void hover(By locator)
    {
        WebElement element = driver.findElement(locator);
        Actions act = new Actions(driver);
        act.moveToElement(element).perform();
    }
    
    public void scrollToElement(By locator)
    {
    		WebElement element = driver.findElement(locator);
    		((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }
    
}