package stepD;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Seleniumpagefactory.Blazemeterpagefactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginstep {
	WebDriver driver;
	Blazemeterpagefactory bpf;
	@Given("open the browser")
	public void open_the_browser() {
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@And("go to application")
	public void go_to_application() {
		driver.get("https://auth.blazemeter.com/auth/realms/blazect/protocol/saml/clients/blazemeter#/");
	}

	@When("enter valid username")
	public void enter_valid_username(String username) {
	  bpf =new Blazemeterpagefactory(driver);
		bpf.getUsername().sendKeys(username);
	}

	@And("enter valid password")
	public void enter_valid_password(String password) {
		bpf.getPassword().sendKeys(password);
	}

	@Then("Click sign-in button")
	public void click_sign_in_button() {
		bpf.getLgbutton().click();
	}

	@When("enter invalid username")
	public void enter_invalid_username() {
		bpf.getUsername().sendKeys("mesbahulislam");
	}

	@And("enter invalid password")
	public void enter_invalid_password() {
		bpf.getPassword().sendKeys("Dhaka12345678");
		
	}

	@Then("click sign-in button")
	public void click_sign_inbutton() {
		bpf.getLgbutton().click();
	}



}
