package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.LoginPage;
import io.cucumber.java.en.Given;

public class CommunStepDef {
	
	@Given("User is logged in with the correct username {string} and correct password {string}")
	public void user_is_logged_in_with_the_correct_username_and_correct_password(String username, String password) {
	    Config.driver = new ChromeDriver();
	    Config.maximaizeXindow();
	    
	    String url="https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	    
	    Config.driver.get(url);
	    
	    LoginPage login = new LoginPage();
	    login.connect(username, password);
	}

}
