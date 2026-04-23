package utilities;

import java.awt.Desktop;
import java.io.File;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.appium.java_client.remote.MobileCapabilityType;
import tests.BaseTest;

public class ExtentReportListener extends BaseTest implements ITestListener {
    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;
    public String reportName;
    public URL url;
    public PropertyReader my_prop_Reader;
    
    @Override
    public void onStart(ITestContext testContext){
    	   	
    	//simple
    	String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
    	reportName = "Test-Report-" + timeStamp + testContext.getName()+"_result.html";
    	sparkReporter = new ExtentSparkReporter(".\\extent-reports\\"+reportName); // specify local 
    	
    	sparkReporter.config().setDocumentTitle("LiveKeeping Mobile App - Automation Report"); // report Title
    	sparkReporter.config().setReportName("Functional_Testing"); // report name
    	sparkReporter.config().setTheme(Theme.DARK);
    	
    	extent = new ExtentReports();
    	my_prop_Reader = new PropertyReader(".\\src\\main\\resources\\config.properties");
	    my_prop_Reader.loadfile();
	    
    	extent.attachReporter(sparkReporter);
    	extent.setSystemInfo("Application",my_prop_Reader.Myapp_name());
    	extent.setSystemInfo(MobileCapabilityType.DEVICE_NAME, my_prop_Reader.Mydevice_name());
    	extent.setSystemInfo(MobileCapabilityType.UDID, my_prop_Reader.Mydevice_udid());
    	extent.setSystemInfo(MobileCapabilityType.PLATFORM_NAME, my_prop_Reader.Mydevice_platform());
    	extent.setSystemInfo(MobileCapabilityType.AUTOMATION_NAME, my_prop_Reader.Myautomation_name());
    	extent.setSystemInfo(MobileCapabilityType.PLATFORM_VERSION, my_prop_Reader.Myplatform_version());
    	extent.setSystemInfo("appPackage", my_prop_Reader.Myapp_package());
    	extent.setSystemInfo("appActivity", my_prop_Reader.Myapp_appActivity());
    	extent.setSystemInfo("hostPort",my_prop_Reader.Myhostport());
    	extent.setSystemInfo("UserSystem",System.getProperty("user.name"));
    	extent.setSystemInfo("Environment","QA");
  
    }
    public void onTestStart(ITestContext result) {
    	testlogger.info(result.getName() + "is started...");
    }
    @Override
    public void  onTestSuccess(ITestResult result) {
    	testlogger.info(result.getName() + " is passed..");
    	test = extent.createTest(result.getTestClass().getName());
    	//test.assignCategory(result.getMethod().getGroups()); // to display groups in report
    	test.log(Status.PASS,result.getName()+ " got passed when executed.");
    }
    @Override
    public void onTestFailure(ITestResult result) {
    	testlogger.info(result.getName() + " is failed..");
    	test = extent.createTest(result.getTestClass().getName());
    	test.log(Status.FAIL,result.getName()+ " got failed when executed.");
    	test.log(Status.INFO,result.getThrowable().getMessage());
    	
    	try {
    		String imgPath = captureScreenshot(result);
    		test.addScreenCaptureFromPath(imgPath);
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
    @Override
    public void onTestSkipped(ITestResult result) {
    	testlogger.info(result.getName() + " is skipped..");
    	test = extent.createTest(result.getTestClass().getName());
    	test.log(Status.SKIP,result.getName()+ " got skipped when executed.");
    	test.log(Status.INFO,result.getThrowable().getMessage());
    }
    @Override
    public void onFinish(ITestContext testContext){
    	extent.flush();
    	// open the report automatically on the browser after execution
    	String pathOfExtentReport = System.getProperty("user.dir")+"\\extent-reports\\"+reportName;
        File extentReport = new File(pathOfExtentReport);
        
        try {
        	Desktop.getDesktop().browse(extentReport.toURI());
        }catch(Exception e) {
        	e.printStackTrace();
        }
    }
}