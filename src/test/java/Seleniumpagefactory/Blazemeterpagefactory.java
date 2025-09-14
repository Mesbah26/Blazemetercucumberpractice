package Seleniumpagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Blazemeterpagefactory {
	
	 public Blazemeterpagefactory(WebDriver driver){
		PageFactory.initElements(driver, this );
	}
	
	@FindBy(xpath="//input[@id='username']")
	private WebElement username;
	
	@FindBy(xpath="//input[@id='password']")
	private WebElement password;
	@FindBy(xpath="//input[@id='kc-login']")
	private WebElement lgbutton;
	
	
	public WebElement getUsername() {
		return username;
	}
	public WebElement getPassword() {
		return password;
	}
	public WebElement getLgbutton() {
		return lgbutton;
	}
	
	
}
