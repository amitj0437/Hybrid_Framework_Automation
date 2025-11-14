package utilitiesPackage;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtilitie {
	WebDriver driver;
	
	public ScreenshotUtilitie(WebDriver driver){
		this.driver = driver;
	}
	
	public void takeScreenshot(WebDriver driver) throws IOException {
		
		TakesScreenshot src = (TakesScreenshot)driver;
		File source = src.getScreenshotAs(OutputType.FILE);
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
		
		File destination = new File("C:\\Users\\amitj\\OneDrive\\Desktop\\Demo_Test\\automation_work\\src\\main\\java\\resources\\Screenshot\\sc_"+timeStamp+".png");
		FileUtils.copyFile(source, destination);
		
		
	}

}
