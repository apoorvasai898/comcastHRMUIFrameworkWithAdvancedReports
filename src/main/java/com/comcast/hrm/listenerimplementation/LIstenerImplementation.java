package com.comcast.hrm.listenerimplementation;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.comcasr.hrm.baseclassutility.BaseClass;
import com.comcast.hrm.generic.webdriverutility.UtilityClassObject;

public class LIstenerImplementation implements ITestListener, ISuiteListener {
	public static ExtentReports report;
	public  ExtentTest test;
	String time = new Date().toString().replace(" ", "_").replace(":", "_");

	public static ExtentSparkReporter spark;

	@Override
	public void onStart(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onStart(suite);
		spark = new ExtentSparkReporter("./AdvancedReport/report" + "_" + time + ".html");
		spark.config().setDocumentTitle("report");
		spark.config().setReportName("Ninza_HRM_Report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "WINDOWS 11");
		report.setSystemInfo("BROWSER", "Chrome-125");
	}

	@Override
	public void onFinish(ISuite suite) {
		// TODO Auto-generated method stub
		ISuiteListener.super.onFinish(suite);
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestStart(result);

		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		
		test.log(Status.INFO, result.getMethod().getMethodName() + "===Started===");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		test.log(Status.PASS, result.getMethod().getMethodName() + "===PASS===");
	}

	@Override
	public void onTestFailure(ITestResult result) {

	    String methodName = result.getMethod().getMethodName();

	    WebDriver driver = UtilityClassObject.getDriver();

	    TakesScreenshot ts = (TakesScreenshot)UtilityClassObject.getDriver();
	    String base64 = ts.getScreenshotAs(OutputType.BASE64);

	    UtilityClassObject.getTest()
	        .addScreenCaptureFromBase64String(base64, methodName);

	    UtilityClassObject.getTest()
	        .log(Status.FAIL, methodName + " === FAILED ===");
	}


	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
		test.log(Status.SKIP, result.getMethod().getMethodName() + "===SKIPped===");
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

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}

	@Override
	public int hashCode() {
		// TODO Auto-generated method stub
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		return super.equals(obj);
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.toString();
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}

}
