package pages;

import factory.BrowserFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;


public class SearchCoursePage {

    WebDriver driver;

    public SearchCoursePage() {
        this.driver = BrowserFactory.getDriver();

    }

    Actions actions = new Actions(BrowserFactory.getDriver());


    By manage = By.xpath("//span[contains(.,'Manage')]");
    By managecourse = By.xpath("//a[contains(.,'Manage Courses')]");
    By search2 = By.xpath("//input[@name='searchText']");
    By tableresult=By.xpath("//tr[@id='course_67b2abd3289e9e7395cbd866']/td[2]");
    public void managecourses() throws InterruptedException {
        try {
            WebElement manageElement = driver.findElement(manage);
            actions.moveToElement(manageElement).click().build().perform();
            driver.findElement(managecourse).click();
        } catch (Exception e) {
            System.out.println("Exception in managecourses method");
        }
    }
        public void search(String course) throws  InterruptedException {
            try {
                driver.findElement(search2).sendKeys(course);

            } catch (Exception e) {
                System.out.println("Exception in search method");
            }
        }
            public void validatecoursename(String course) throws  InterruptedException {
                try {
                    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
                    boolean b = false;
                    List<WebElement> l = driver.findElements(By.xpath("//table//td[2]"));

                    for (WebElement l2 : l) {
                        String actualCourse = l2.getText().trim();
                        if (actualCourse.contains(course)) {

                            b = true;
                            break;
                        }
                    }
                    Assert.assertTrue(b, "Expected course '" + course + "' not found in search results!");


                    String a=driver.findElement(tableresult).getText();
                   System.out.println(a);
                    Assert.assertEquals(a, "Selenium For Web Automation");
                } catch (Exception e) {
                    System.out.println("Exception in validatecoursename method");
                }



            }}



