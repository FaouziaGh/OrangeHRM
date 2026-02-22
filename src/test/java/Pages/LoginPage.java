package Pages;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class LoginPage {
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")
	WebElement username;
	
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")
	WebElement password;
	
	@FindBy(tagName="h6")
	WebElement loginDashbord;
	
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p")
	WebElement verifIncorrect;
	
	public LoginPage () {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void connect(String uname, String pwd) {
		Config.attent(10);
		username.sendKeys(uname);
		password.sendKeys(pwd+Keys.ENTER);
	}
	
	public void verifLogin(String msg) {
		String actualText = loginDashbord.getText();
		Assert.assertEquals(msg, actualText);
	}
	
	public void verifInvalidLogin(String verif) {
		String actualText = verifIncorrect.getText();
		Assert.assertEquals(verif, actualText);
	}
	
}
