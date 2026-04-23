package tests;
import java.awt.AWTException;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.remote.MobileCapabilityType;
import pages.ItemsLocator;
import pages.PageLocator;
import pages.PartiesLocator;
import pages.ReportsLocator;
import utilities.PropertyReader;

public class BaseTest {
	public static AppiumDriver driver; //AndroidDriver
    protected static PropertyReader my_prop_Reader;
    public static Logger testlogger;
    protected ItemsLocator myItem;
    protected PageLocator myPage;
    protected ReportsLocator myReportPg;
    protected static PartiesLocator myPartiesPg;
	protected SoftAssert mySoft;
	protected WebDriverWait xpWait;
	protected static DesiredCapabilities dp_Caps;
	protected static URL url;
	
	protected static String xlfile = "./voucherData.xlsx";
    protected static String itemSheet = ".\\ITEMS_DATA.xlsx";
	
	@BeforeClass(alwaysRun=true)
	public void setup(){
	  try {
		    my_prop_Reader = new PropertyReader(".\\src\\main\\resources\\config.properties");
		    my_prop_Reader.loadfile();
		    testlogger = LogManager.getLogger(this.getClass());
			
			dp_Caps = new DesiredCapabilities();
            
			dp_Caps.setCapability(MobileCapabilityType.DEVICE_NAME, my_prop_Reader.Mydevice_name()); //deviceName
			dp_Caps.setCapability(MobileCapabilityType.UDID, my_prop_Reader.Mydevice_udid()); //udid
			dp_Caps.setCapability(MobileCapabilityType.PLATFORM_NAME, my_prop_Reader.Mydevice_platform()); //platformName
			dp_Caps.setCapability(MobileCapabilityType.AUTOMATION_NAME, my_prop_Reader.Myautomation_name()); //automationName
			//dp_Caps.setCapability("app", "C:\\Users\\VishnuK\\Desktop\\base.apk");  // script to install apk
			dp_Caps.setCapability("appPackage", my_prop_Reader.Myapp_package()); //appPackage
			dp_Caps.setCapability("appActivity", my_prop_Reader.Myapp_appActivity()); //appActivity
			dp_Caps.setCapability(MobileCapabilityType.PLATFORM_VERSION, my_prop_Reader.Myplatform_version()); //platformVersion
			
			dp_Caps.setCapability("enforceXPath1", true); // to enable advanced xpath
			dp_Caps.setCapability("disableIdLocatorAutocompletion", true);
			dp_Caps.setCapability("appium:newCommandTimeout", 60); //newCommandTimeout
			//dp_Caps.setCapability("forceEspressoRebuild", true); //**
			dp_Caps.setCapability("adbExecTimeout", 60000);  //**
			dp_Caps.setCapability("uiautomator2ServerLaunchTimeout", 60000); //**
			dp_Caps.setCapability("uiautomator2ServerInstallTimeout", 60000); //**
			
			//dp_Caps.setCapability("noReset", true);       
			//dp_Caps.setCapability("fullReset", false); 
		
			url = URI.create(my_prop_Reader.Myhostport()).toURL();
		    /*driver = new AndroidDriver(url, dp_Caps);  //(new URL("http://192.168.0.146:4723/wd/hub")
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30)); //60, TimeUnit.SECONDS
		    xpWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    testlogger.info("Application started...");*/
		    
	  }catch(Exception e){
	       e.printStackTrace();
	       testlogger.info("Error happened while starting application..");
	  }
   }

	   @BeforeMethod(groups="functional")
	   public void login() throws InterruptedException, AWTException {
		  boolean access = false;
		  try {
			    driver = new AndroidDriver(url, dp_Caps);  //(new URL("http://192.168.0.146:4723/wd/hub")
			    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30)); //60, TimeUnit.SECONDS
			    xpWait = new WebDriverWait(driver, Duration.ofSeconds(10));
			    testlogger.info("Application started...");
			    
			    testlogger.info("going to log in");
			    objectInitializer();
			    //myPage.countryCodeSelector("+91");
			    while(!access) {
				   Thread.sleep(1000);
				   if(myPage.isRefreshShown()) continue;
				   myPage.loginInto();
				   Thread.sleep(1000);
				   if(myPage.isSessionExpiredDisplayed()) continue;
				   if(!myPage.isSelectCompanyShowed()) myPage.editPhoneNo();
				   else access = true;
			   }
			   //myPage.isSessionExpiredDisplayed();
			  // myPage.resend_otp();
		  }catch(Exception e) {
			  testlogger.info("Error happened in login.."+ e);
		  } 
	   }
	   
	   @AfterMethod(groups="functional")
	   public void logout() throws InterruptedException {
		  testlogger.info("going to log out");
		   myPage.clickMoreOptions();
		   myPage.clickProfileIcon();
		   myPage.clickLogOutButton();
		   myPage.clicklogOutYes();
		   driver.quit();
	   }
   
	@AfterClass(alwaysRun=true)
	public void tearDown() {
		dp_Caps = null;
	}
	
	public void objectInitializer() {
		testlogger.info("Going to intialize objects...");
		myPage = new PageLocator(driver);
		myItem = new ItemsLocator(driver);
		myReportPg = new ReportsLocator(driver);
		myPartiesPg = new PartiesLocator(driver);
		mySoft = new SoftAssert();
	}
	
	public String captureScreenshot(ITestResult test) {
		testlogger.info("Going to take screenshot for.."+test.getName());
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+ test.getMethod().getDescription() +"_"+timeStamp +".png"; 
	    File targetFile = new File(targetFilePath);
	    
	    sourceFile.renameTo(targetFile);
	    
	    return targetFilePath;
	}
}

