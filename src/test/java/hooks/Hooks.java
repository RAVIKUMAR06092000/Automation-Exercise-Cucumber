package hooks;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import utils.DriverFactory;

public class Hooks {
	
	public static WebDriver driver;
	
	@Before
	public void setUp()
	{
		driver= DriverFactory.initDriver();
	}
	
	@After
	public void tearDown()
	{
		DriverFactory.quitDriver();
	}	

}
