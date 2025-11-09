package WebFramework.testComponent;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import WebFramework.resources.ExtentReporterNG;

public class Listener extends BaseTest implements ITestListener {
	
	ExtentTest test;
	ExtentReports extent=ExtentReporterNG.getReport(); //calling method by classname.methodname
	ThreadLocal<ExtentTest> threadLocal = new ThreadLocal<ExtentTest>(); // to make thread safe
	
	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		test = extent.createTest(result.getMethod().getMethodName());
		threadLocal.set(test);//unique thread id
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		threadLocal.get().log(Status.PASS, "Passed sucessfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
//		test.fail(result.getThrowable()); // will give the error message
		threadLocal.get().fail(result.getThrowable());
		
			try {
				d=(WebDriver) result.getTestClass().getRealClass().getField("d").get(result.getInstance());
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
		
		//if test fails, take screenshot and attache screenshot
		
		String filePath = null;
		try {
			 filePath = takeScreenShot(result.getMethod().getMethodName(), d);//takeScreenShot,is a method present in BaseTest
		} 
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		threadLocal.get().addScreenCaptureFromPath(filePath, result.getMethod().getMethodName());
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	}

	@Override
	public void onStart(ITestContext context) {
		
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

	

}
