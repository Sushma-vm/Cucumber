package stepDefinations;

import factory.BrowserFactory;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.LoginPage;
import pages.PractisePage;

public class PractiseStepDefs {
    LoginPage loginPage;
    LoginStepDefination loginStepDefination=new LoginStepDefination();
    HomePage homePage;
    WebDriver driver;
    PractisePage practisePage;

    public PractiseStepDefs() {
        this.driver = BrowserFactory.getDriver();   // ✅ get driver instance
        this.practisePage = new PractisePage(driver);  // ✅ initialize page
        this.homePage = new HomePage(driver);
        this.loginPage = new LoginPage(driver);
    }
    @When("User clicks on menu and {string} option")
    public void user_clicks_on_menu_and_option(String Practise)
    {
        practisePage.clickpractise(Practise);
    }

    @Then("Practise page is displayed")
            public void practise_page_is_displayed()
    {
        practisePage.practisepage();

    }
}
