package Listeners;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Utils.CommonUtils;

public class MyListeners implements ITestListener {

	private ExtentReports extentReports;
	private ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();
	private WebDriver driver;

	@Override
	public void onStart(ITestContext context) {
		extentReports = CommonUtils.getextentreport();
	}

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = extentReports.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, result.getMethod().getMethodName() + " executed successfully");
	}

	@Override
	public void onTestFailure(ITestResult result) {

	    extentTest.get().log( Status.FAIL,result.getMethod().getMethodName() + " got failed");  
	    extentTest.get().log(Status.FAIL, result.getThrowable());
	    try {
	        driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver").get(result.getInstance());
	    } catch (Exception e)
	    {
	        e.printStackTrace();
	    }
	    String screenshotPath = CommonUtils.takeScreenshot(driver, result.getMethod().getMethodName());
	    extentTest.get().addScreenCaptureFromPath(screenshotPath);
	}


	@Override
	public void onTestSkipped(ITestResult result) {
		extentTest.get().log(Status.SKIP, result.getMethod().getMethodName() + " skipped");
	}

	@Override
	public void onFinish(ITestContext context) {
		extentReports.flush();
		File reportFile = new File(System.getProperty("user.dir") + "//Reports//extentReport.html");
		try {
			Desktop.getDesktop().browse(reportFile.toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
