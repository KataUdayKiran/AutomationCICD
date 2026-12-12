package udayacademy.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import udayacademy.resources.ExtentReportNg;

public class Listeners extends BaseTest implements ITestListener{
	
    ExtentReports extent = ExtentReportNg.getReportObject();
    ExtentTest test;
    ThreadLocal<ExtentTest> extentThread = new ThreadLocal();
    
	@Override
	public void onTestStart(ITestResult result) {
		test=extent.createTest(result.getMethod().getMethodName());
		extentThread.set(test); //it will generate unique id for each thread with hashmap(id,testcasename)
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentThread.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		extentThread.get().fail(result.getThrowable());
		
		try {
			 BaseTest testClass = (BaseTest) result.getInstance();
	             driver = testClass.driver;
		} catch (Exception e) {			
			e.printStackTrace();
		} 
		
		String filepath = null;
		try {
			filepath =getScreenShotAs(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {			
			e.printStackTrace();
		}
		extentThread.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}
	
	

}
