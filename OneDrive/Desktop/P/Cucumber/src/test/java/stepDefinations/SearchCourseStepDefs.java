package stepDefinations;

import dataprovider.ConfigReader;
import factory.BrowserFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.eo.Se;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.PractisePage;
import pages.SearchCoursePage;

import java.time.Duration;

public class SearchCourseStepDefs {

    LoginPage loginPage;
    LoginStepDefination loginStepDefination=new LoginStepDefination();

    WebDriver driver;

    SearchCoursePage searchCoursePage=new SearchCoursePage();
    public SearchCourseStepDefs() {
        this.driver = BrowserFactory.getDriver();


    }

    @When("user clicks on manage courses")
    public void user_clicks_on_manage_courses() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        searchCoursePage.managecourses();
    }

    @And("searches for {string}")
    public void searches_for(String course1) throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        searchCoursePage.search(course1);


    }
    @Then("course name is validated with {string}")
    public void course_name_is_displayed(String course1) throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            searchCoursePage.validatecoursename(course1);

    }

}
