package testsuite;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.LoginPageObject;
import utilitiesPackage.ScreenshotUtilitie;

public class BaseTest extends ReusableTestComponents{

	@Test
	public void tc01() throws IOException {
		
		launchAndLogin();
		ScreenshotUtilitie sc = new ScreenshotUtilitie(driver);
		sc.takeScreenshot(driver);
	}
	
	@Test 
	public void tc02() {
		Assert.assertTrue(false);
	}
}
