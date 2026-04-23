package tests;

import java.awt.AWTException;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import utilities.ExtentReportListener;

@Listeners(ExtentReportListener.class)
public class MyTest extends BaseTest{
    
	   //@Test(priority=2, groups="functional")
	   public void comTest() throws InterruptedException, AWTException {
		   testlogger.info("verify company test..");
		   myPage.justSearch("vishnu");
		   Thread.sleep(2000);
		   myPage.verticalSwipe(0.8f,0.2f);
		   //myPage.selectfromSharedCompanies("Abcd Pvt Ltd", true);
		   //myPage.selectfromNewCompanies("DELL");
		   myPage.selectfromMyCompanies("NATASHA Distributors Pvt. Ltd.",false,"");
		   //myPage.comNotSyncedMsgClose();
		   myPage.financialYearSelector("01 Apr 25 - 31 Mar 26", true); // duration_of_timeline, future
		   Thread.sleep(2000);
		   myPage.selectBackEntry("Sales"); //Quotation
		   Thread.sleep(2000);
		   //myPage.proto("Sales","Sunrise Clinic", "Sales Item Wise");
		   //System.out.println(driver.getPageSource());  //
		   //myPage.selectVoucher(); 
		   //Thread.sleep(5000);  Antacid Tablets  Paracetamol 500mg
	   }
	   
	  // @Test(priority=0, groups="sanity")
	   public void swipeTest() throws InterruptedException {
		   Thread.sleep(3000);
		   SoftAssert mySoft = new SoftAssert();
		   boolean testResult = false;
		 try {
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		   objectInitializer();
		   WebElement image = null;
		   int i=0;
    	   //left swipe ~
		   while(i<3) {
			   if(i==0) image = myPage.oddSwipeImage();
	    	   if(i==1 | i==2) image = myPage.evenSwipeImage();
	    	   testResult = myPage.swipeElementHorizontal(image,"left");
	    	   mySoft.assertEquals(testResult, true);
	    	   i++;
		   }
    	   i=0;
    	   //right swipe ~
    	   while(i<3) {
			   if(i==0) image = myPage.oddSwipeImage();
	    	   if(i==1 | i==2) image = myPage.evenSwipeImage();
	    	   testResult = myPage.swipeElementHorizontal(image,"right");
	    	   mySoft.assertEquals(testResult, true);
	    	   i++;
		   } 
		 }catch(Exception e) {
			 mySoft.fail();
		 }
		 mySoft.assertAll(); // asserting all combined results
	  }
	   
	  @Test(priority=1, groups="sanity")
	   public void countryPhoneTest() throws InterruptedException {
		 try {
		   objectInitializer();
		   myPage.countryCodeSelector("Zimbabwe"); // enter code | country | code country
		 }catch(Exception e) {
			 testlogger.error(e);
		 }
	   }
	   
  }
