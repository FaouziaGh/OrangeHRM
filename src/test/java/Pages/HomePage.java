package Pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {
	@FindBy(xpath="/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li/a/span")
	List<WebElement> menus;
	
	@FindBy(xpath="/html/body/div/div[1]/div[1]/header/div[1]/div[1]/span/h6[1]")
	WebElement verifMenu;
	
	public HomePage() {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void clickOnMenu(String menuMane) {
		try {
			for(WebElement menu:menus) {
				if(menu.getText().contains(menuMane)) {
					menu.click();
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public String verifMenu() {
		String actualText = verifMenu.getText();
		return actualText;
	}
	

}
