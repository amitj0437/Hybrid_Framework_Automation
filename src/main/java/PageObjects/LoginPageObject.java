package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableAbstractComponents.AbstractComponents;

public class LoginPageObject extends AbstractComponents {

	WebDriver driver;
	// constructor
	public LoginPageObject(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// locate the web elements here using pagefactory annotations
	@FindBy(id = "email")   
	WebElement email;
	
	@FindBy(id = "pass")
	WebElement pass;

	@FindBy(name = "login")
	WebElement loginBtn;
	
	// methods to perform the action on the webelements
	public void launchFb() {
		driver.get("https://www.facebook.com/");
		max();
	}
	public void doLogIn(String userName, String pwd) {

		// with the help of PageFactory annotations
		email.sendKeys(userName);
		pass.sendKeys(pwd);
		loginBtn.click();
//		close();
	}

}
