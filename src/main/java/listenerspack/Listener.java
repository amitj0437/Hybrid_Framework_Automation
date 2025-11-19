package listenerspack;

import org.testng.ITestListener;
import org.testng.ITestResult;


public class Listener implements ITestListener {
	
	public void onTestStart(ITestResult result) {
		System.out.println("Hello, I'm started........."+result.getMethod().getMethodName());
	}
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("I have executed successfully........."+result.getMethod().getMethodName());
	}
	
	
	public void onTestFailure(ITestResult result) {
		System.out.println("I have failed.........."+ result.getMethod().getMethodName());
	}
	
	

}
