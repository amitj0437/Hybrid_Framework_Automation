package reusableAbstractComponents;

import org.openqa.selenium.WebDriver;

public class AbstractComponents {

	WebDriver driver;

	// constructor
	public AbstractComponents(WebDriver driver) {
		this.driver = driver;
	}

	public void max() {

		driver.manage().window().maximize();

	}

	public void close() {
		driver.close();
	}

	public void waitForXSeconds(int a) throws InterruptedException {
		int sec = a * 1000;
		Thread.sleep(sec);
	}

}
