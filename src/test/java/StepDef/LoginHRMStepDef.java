package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginHRMStepDef {
	
	@Given("admin is on login page")
	public void admin_is_on_login_page() {
	    Config.driver = new ChromeDriver();
	    Config.maximaizeXindow();
	    String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	    Config.driver.get(url);
	    
	}
	@When("admin enter correct username {string} and correct password {string}")
	public void admin_enter_correct_username_and_correct_password(String nom, String password) {
	    LoginPage login = new LoginPage();
	    login.connect(nom, password);
	}
	@Then("admin is directed to home page that containes MSG {string}")
	public void admin_is_directed_to_home_page_that_containes_msg(String msg) {
		LoginPage login = new LoginPage();
	    login.verifLogin(msg);
	    Config.driver.quit();
	}
	
	@When("admin enter incorrect username {string} and incorrect password {string}")
	public void admin_enter_incorrect_username_and_incorrect_password(String nom, String password) {
		LoginPage login = new LoginPage();
	    login.connect(nom, password);
	}
	@Then("admin is still on login page that contains message {string}")
	public void admin_is_still_on_login_page_that_contains_message(String verif) {
		LoginPage login = new LoginPage();
	    login.verifInvalidLogin(verif);
	    Config.driver.quit();
	}
	
}
