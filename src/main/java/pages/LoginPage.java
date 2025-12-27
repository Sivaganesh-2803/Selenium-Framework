package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import utils.CommonMethods;
public class LoginPage {

	
	private By usernameInput =By.id("user-name");
	private By passwordInput =By.id("password");
	private By loginBtn =By.id("login-button");
	//private By header =By.xpath("//title[text()='Swag Labs']");
	private By usernameList=By.xpath("//div[@id='login_credentials']");
	private By passwordList=By.xpath("//div[@class='login_password']");
	private By errorMsg=By.xpath("//h3[@data-test='error']");
	
	
	public void login(String username,String password)
	{ //  CommonMethods.findElement(header);
		CommonMethods.sendKeys(usernameInput, username);
		CommonMethods.sendKeys(passwordInput, password);
		CommonMethods.click(loginBtn);
		
		
	}
	
	public String getUsernameDetails() {
	    return CommonMethods.getText(usernameList);
	}

	public String getPasswordDetails() {
	    return CommonMethods.getText(passwordList);
	}
	
	
	
	
	
}
