package hooks;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

import dataprovider.ConfigReader;
import factory.BrowserFactory;
import helper.Utility;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.bidi.log.Log;

public class Hook {

	private static final Logger log = LogManager.getLogger(Hook.class);

	public WebDriver driver;
	
	@Before
	public void startSession()
	{
		log.info("Running Before Hook- Creating Browser Session");

		driver=BrowserFactory.startBrowser(ConfigReader.getProperty("browser"), ConfigReader.getProperty("url"));
	}

	@After
	public void closeSession() throws InterruptedException {
		Thread.sleep(1000);
		log.info(driver.getTitle());
		System.out.println(driver.getTitle());
		log.info("Running After Hook- Deleting Browser Session");
		driver.quit();
	}
	
	@AfterStep
	public void tearDown(Scenario scenario)
	{
		
		
		if(scenario.isFailed())
		{
			System.out.println("LOG:INFO - Running AfterStep Hook- Step Failed - Capturing Screenshot");
			System.out.println("LOG:INFO - Adding Screenshot To The Report");
			
			byte []arr=Utility.captureScreenshot(driver);
			
			scenario.attach(arr, "image/png", scenario.getName());
		}
		
	}
	
}
