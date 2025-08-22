package pages;

import io.cucumber.java.bs.A;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Assert.*;

import java.time.Duration;

public class PractisePage {
   WebDriver driver;

  By menu=By.xpath("//img[@alt='menu']");

    public PractisePage(WebDriver driver)
    {
        this.driver=driver;
    }

        public void clickhome()
        {

        }

    public void clickpractise(String option)
    {

        driver.findElement(menu).click();

        By practise2=By.xpath("//a[@class='nav-menu-item']/div[contains(.,'"+option+"')]");
        driver.findElement(practise2).click();

    }

    public void practisepage()
    {
       Wait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='test']/button[contains(.,'Enable field')]")));
        String exptitle=driver.getTitle();

        Assert.assertEquals(exptitle,"Learn Automation Courses");
    }



    public void signout()
    {

    }


}
