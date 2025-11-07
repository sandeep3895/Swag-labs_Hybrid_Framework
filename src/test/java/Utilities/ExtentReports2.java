package Utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentReports2 implements ITestListener{
	public ExtentSparkReporter sparkreporter;
	public ExtentReports reports;
	public ExtentTest test;


	public void onStart(ITestContext context) {
		
	 sparkreporter=new ExtentSparkReporter(System.getProperty("user.dir")+"\\ExtentReports\\"+"Report1.html");
	 sparkreporter.config().setDocumentTitle("SauceLabs");
	 sparkreporter.config().setReportName("Automation Testing");
	 sparkreporter.config().setTheme(Theme.STANDARD);
	 reports=new ExtentReports();
	 reports.attachReporter(sparkreporter);
	 
	 reports.setSystemInfo("Environment","QA");
	 reports.setSystemInfo("TesterName", "Sandeep");
	 reports.setSystemInfo("OS","Windows");
	 
	 
	  
	  }
	public void onTestSuccess(ITestResult result) {
	    test=reports.createTest(result.getName());
	    test.log(Status.PASS,"Test is passed");
	  }

	public void onTestFailure(ITestResult result) {
	    test=reports.createTest(result.getName());
	    test.log(Status.FAIL, "Test is Failed - "+result.getName());
	    test.log(Status.FAIL, result.getThrowable());
	    
	    
	  }

	public void onTestSkipped(ITestResult result) {
	    test=reports.createTest(result.getName());
	    test.log(Status.SKIP, "Test is skipped - "+result.getName());
	    test.log(Status.SKIP, result.getThrowable());
	  }

	public void onFinish(ITestContext context) {
	    reports.flush();
	  }

}
