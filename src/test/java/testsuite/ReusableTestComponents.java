package testsuite;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import PageObjects.LoginPageObject;

public class ReusableTestComponents {

	WebDriver driver;

	public WebDriver initializeDriver() throws IOException {

		Properties prop = new Properties();

		FileInputStream fis = new FileInputStream(
				"C:\\Users\\amitj\\OneDrive\\Desktop\\Demo_Test\\automation_work\\src\\main\\java\\resources\\globaldata.properties");
		prop.load(fis);

		String browserName = prop.getProperty("browser");

		if (browserName.equalsIgnoreCase("chrome")) {

			driver = new ChromeDriver();
		}
		
		return driver;
	}
	
	public void launchAndLogin() throws IOException {
		
		driver = initializeDriver();
		LoginPageObject lg = new LoginPageObject(driver);
		lg.launchFb();
		lg.doLogIn("amitj0437", "amitj");
		
	}

}
