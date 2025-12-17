package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	private WebDriver driver;
	
	//Locators
	private By username = By.id("username");
	private By password = By.id("password");
	private By loginBtn = By.id("loginbutton");
	
	
	//Constructor
	public LoginPage(WebDriver driver) {
		this.driver =driver;
	}
	
	
	//Actions
	public void enterUsername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	
	public void enterPassword(String pass) {
		driver.findElement(password).sendKeys(pass);
	}
	
	public void clickLogin() {
		driver.findElement(loginBtn).click();
	}
	
	public void login(String user,String pass) {
		enterUsername(user);
		enterPassword(pass);
		clickLogin();
		
	}

}
