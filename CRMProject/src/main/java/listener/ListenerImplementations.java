package listener;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import configuration.BaseClass;

public class ListenerImplementations implements ITestListener,ISuiteListener {
	
	ExtentReports report;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("excution started",true);
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO,result.getMethod().getMethodName()+ " execution started");//return method name 
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("excution completed Successfully",true);
		test.log(Status.PASS,result.getMethod().getMethodName()+ "execution completed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testcasename = result.getMethod().getMethodName();
		test.log(Status.FAIL, result.getMethod().getMethodName()+ "execution failed");
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		 TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		String file = ts.getScreenshotAs(OutputType.BASE64); // base64 is used for extent report for screenshots...file type is not supported for  extent report
		test.addScreenCaptureFromBase64String(file,testcasename+newdate);
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		Reporter.log("excution Skipped",true);
		test.log(Status.SKIP,result.getMethod().getMethodName()+ " Execution skipped");
	}
	  
	@Override
	public void onStart(ISuite suite) {
		Date d = new Date();
		String newdate = d.toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./Report/Ninza_"+newdate+".html");
		spark.config().setDocumentTitle("Reports");
		spark.config().setReportName("CRMNinza");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "Windows");
		report.setSystemInfo("browser", "Chrome");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
		
	}

	

}
