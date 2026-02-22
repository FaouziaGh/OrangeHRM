package StepDef;

import org.junit.Assert;
import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	
	@Given("User is on the home page")
	public void user_is_on_the_home_page() {
	    Config.driver = new ChromeDriver();
	    Config.maximaizeXindow();
	    String url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	    Config.driver.get(url);
	}
	
	@When("User clic on the {string}")
	public void user_clic_on_the(String menu) {
	    HomePage home = new HomePage();
	    home.clickOnMenu(menu);
	}
	
	@Then("The menu page is displayed {string}")
	public void the_menu_page_is_displayed(String menu) {
	    HomePage home = new HomePage();
	    String actualText = home.verifMenu();
	    Assert.assertEquals(menu, actualText);
	    Config.driver.quit();
	}


}
