package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage 
{
	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	By manageOption=By.xpath("//span[normalize-space()='Manage']");
	
	public boolean isManageDisplayed() throws InterruptedException {
		Thread.sleep(2000);
		return driver.findElement(manageOption).isDisplayed();
	}
}
