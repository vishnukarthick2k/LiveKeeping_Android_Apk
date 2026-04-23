package pages;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumDriver;
import utilities.ExcelUtils;

public class PartiesLocator extends PageLocator{
	
	static boolean grandLocation = false;
	//Constructor ~
    public PartiesLocator(AppiumDriver driver){
    	super(driver);
    } 
    
    //Locators ~ 
    private By ptyBackButton = By.xpath("//android.view.View[contains(@content-desc, 'Parties')]//preceding-sibling ::android.widget.Button[1]");
    private By ptySearchButton = By.xpath("//android.view.View[contains(@content-desc, 'Parties')]//following-sibling ::android.widget.ImageView[1]");
    private By ptySearchBox = By.xpath("//android.widget.EditText[1]");
    private By ptyCloseButton = By.xpath("//android.widget.EditText[1]//android.view.View[1]");
    private By ptySearchBackButton = By.xpath("//android.widget.EditText[1]//preceding :: android.widget.Button[1]");
    private By ptyAll = By.xpath("//android.view.View[@content-desc='All']");
    private By ptySundryCreditors = By.xpath("//android.view.View[@content-desc='Sundry Creditors']");
    private By ptySundryDebitors = By.xpath("//android.view.View[@content-desc='Sundry Debtors']");
    private By ptyNameSort = By.xpath("//android.view.View[@content-desc='All']//following :: android.view.View[contains(@content-desc,'Name')]");
    private By ptyBalanceSort = By.xpath("//android.view.View[@content-desc='All']//following :: android.view.View[contains(@content-desc,'Balance')][1]");
    private By ptyPartyList = By.xpath("//android.view.View[5]//android.view.View[@content-desc]");
    private By myPtyPhPdfButtons = By.xpath(".//android.widget.ImageView");
    
    // if phone# not added already call by enter phone# ~
    private By ptyMobileNoInput = By.xpath("//android.view.View[@content-desc='Mobile Number']//following :: android.widget.EditText[1]");
    private By ptyMobileCaller = By.xpath("//android.view.View[@content-desc='Mobile Number']//following :: android.widget.EditText[1]//following :: android.view.View[1]");
    private By ptySaveAndCall = By.xpath("//android.widget.Button[@content-desc='Save & Call']");
    private By ptyPhoneAdderClose = By.xpath("//android.view.View[@content-desc='Mobile Number']//preceding :: android.widget.Button[1]");
    
    // after selecting party ~  
    private By myPtyInfo = By.xpath("//android.view.View[contains(@content-desc, 'Closing Balance:')]//following-sibling :: android.view.View[1]");
    private By myPtyDetails = By.xpath("//android.view.View[@content-desc='Party Details']//following-sibling ::android.view.View[2]//android.view.View[@content-desc]");
    private By myPtyLocation = By.xpath("//android.view.View[contains(@content-desc, 'Closing Balance:')]//following-sibling :: android.view.View[2]");
    private By myPtyCheckMsg = By.xpath("//android.view.View[contains(@content-desc, 'Are you sure')]");
    private By myPtyCheckYes = By.xpath("//android.view.View[contains(@content-desc, 'Yes')]");
    private By myPtyCheckNo = By.xpath("//android.view.View[contains(@content-desc, 'No')]");
    private By myPtySelectAdrssClose = By.xpath("//android.view.View[@content-desc='Select Address']//following-sibling :: android.view.View[1]");
    private By myPtyAvlAdrss = By.xpath("//android.view.View[@content-desc='Select Address']//following :: android.widget.RadioButton[@content-desc]");
    private By myPtyAdrssSubmit = By.xpath("//android.widget.Button[@content-desc='Submit']");
    
    private By myPtyPdf = By.xpath("//android.view.View[contains(@content-desc, 'Closing Balance:')]//following-sibling :: android.widget.ImageView[1]");
    private By myPtyPdfBack = By.xpath("//android.view.View[@content-desc='PDF']//preceding-sibling :: android.widget.Button[1]");
    private By callButton = By.xpath("//android.widget.ImageView[@content-desc='Call']"); 
    //..
    private By createEntry = By.xpath("//android.view.View[@content-desc='Create Entry']"); 
    //..
    private By setReminder = By.xpath("//android.view.View[@content-desc='Create Entry']//following-sibling :: android.widget.ImageView[@content-desc][1]"); //android.widget.ImageView[@content-desc='Set Reminder']
    private By instantReminder = By.xpath("//android.view.View[@content-desc='Instant Reminder']//preceding-sibling ::android.widget.RadioButton[1]");
    private By smsCheckBox = By.xpath("//android.view.View[@content-desc='SMS']//preceding-sibling :: android.widget.CheckBox[1]");
    private By setRemMobInput = By.xpath("//android.view.View[@content-desc='SMS']//following :: android.widget.EditText[1]");
    private By setRemAddEmail = By.xpath("//android.view.View[@content-desc='ADD EMAIL']");
    private By emailCheckBox = By.xpath("//android.view.View[@content-desc='EMAIL']//preceding-sibling :: android.widget.CheckBox[1]");
    private By setRemEmailInput = By.xpath("//android.view.View[@content-desc='EMAIL']//following :: android.widget.EditText[1]");
    private By sendReminderButton = By.xpath("//android.widget.Button[@content-desc='Send Reminder']");
    private By sr_creditsLeft = By.xpath("//android.widget.Button[@content-desc='Send Reminder']//preceding-sibling :: android.view.View[@content-desc][1]");
    
    private By scheduleReminder = By.xpath("//android.view.View[@content-desc='Schedule Reminder']//preceding-sibling ::android.widget.RadioButton[1] ");
    // set Frequency ~
    private By daily = By.xpath("//android.view.View[@content-desc='Daily']//preceding-sibling :: android.widget.RadioButton[1]");
    private By weekly = By.xpath("//android.view.View[@content-desc='Weekly']//preceding-sibling :: android.widget.RadioButton[1]");
    private By weekList = By.xpath("//android.view.View[@content-desc='Weekly']//following-sibling :: *//android.view.View[@content-desc]");
    private By monthly = By.xpath("//android.view.View[@content-desc='Monthly']//preceding-sibling :: android.widget.RadioButton[1]");
    private By allDates = By.xpath("//android.view.View[@content-desc='Monthly']//following-sibling :: *//android.view.View[@content-desc]");
    private By onDueDate = By.xpath("//android.view.View[@content-desc='On due Date']//preceding-sibling :: android.widget.RadioButton[1]");
    private By sendReminderEvery = By.xpath("//android.view.View[contains(@content-desc, 'Send reminder in every')]//following-sibling ::android.widget.EditText[1]");
    private By selectTime = By.xpath("//android.view.View[@content-desc='Select Time']//following-sibling :: android.widget.Button[@content-desc][1]");
    private By selectTimeList = By.xpath("//android.view.View//android.widget.Button[@content-desc]");
    private By sessionAM = By.xpath("//android.view.View[@content-desc='Select Time']//following-sibling :: android.widget.CheckBox[@content-desc='AM']");
    private By sessionPM = By.xpath("//android.view.View[@content-desc='Select Time']//following-sibling :: android.widget.CheckBox[@content-desc='PM']");
    private By preViewTemplate = By.xpath("//android.view.View[contains(@content-desc,'Preview Template')]");
    private By preViewTemplateClose = By.xpath("//android.view.View[@content-desc='Templates to be sent']//following-sibling :: android.view.View[2]");
    private By updateReminder = By.xpath("//android.widget.Button[@content-desc='Update Reminder']");
    private By upr_creditsLeft = By.xpath("//android.widget.Button[@content-desc='Update Reminder']//preceding-sibling :: android.view.View[@content-desc][1]");
    private By setRemButton = By.xpath("//android.widget.Button[@content-desc='Set Reminder']");
    private By setRemCreditsLeft = By.xpath("//android.widget.Button[@content-desc='Set Reminder']//preceding-sibling :: android.view.View[@content-desc][1]");
    
    private By ptyLedger = By.xpath("//android.view.View[contains(@content-desc,'Ledger')]");
    private By ptyLedgerList = By.xpath("//android.view.View[contains(@content-desc, 'Ledger')]//following-sibling ::*//android.view.View/android.view.View[@content-desc]");
    private By ptySummary = By.xpath("//android.view.View[contains(@content-desc,'Summary')]");
    private By ptyPendingVouchers = By.xpath("//android.widget.ImageView[contains(@content-desc, 'Pending Vouchers')]");
    private By ptyNotes = By.xpath("(//android.view.View[contains(@content-desc, 'Notes')])[1]");
    private By mySelectedPtyName = By.xpath("(//android.view.View[@content-desc])[1]");
    private By notesNoActivityMsg = By.xpath("//android.view.View[@content-desc='No activities available']");	
    private By ptyNotesList = By.xpath("(//android.view.View[contains(@content-desc, 'Notes')])[1]//following :: *//android.view.View/android.view.View[@content-desc]");
    private By notesInputBox = By.xpath("//android.view.View[contains(@content-desc, 'Notes')]//following :: android.widget.EditText[1]");
    private By notesInputAdd = By.xpath("//android.view.View[contains(@content-desc, 'Notes')]//following :: android.widget.EditText[1]//android.view.View[@content-desc='Add']");
    private By notesInputAttachBtn = By.xpath("//android.view.View[contains(@content-desc, 'Notes')]//following :: android.widget.EditText[1]//android.view.View[@content-desc='Add']//following-sibling :: android.view.View[1]");
    
    // calender ~
    private By myPtyFinYr = By.xpath("//android.view.View[contains(@content-desc,'Notes')]//following-sibling :: android.widget.ImageView[contains(@content-desc, ' - ')]");
    private By myPtyPrevFinYr = By.xpath("//android.view.View[contains(@content-desc,'Notes')]//following-sibling :: android.widget.ImageView[contains(@content-desc, ' - ')]//android.view.View[1]");
    private By myPtyNxtFinYr = By.xpath("//android.view.View[contains(@content-desc,'Notes')]//following-sibling :: android.widget.ImageView[contains(@content-desc, ' - ')]//android.view.View[2]");
    
    //.. 
    private By myPtyOpeningBal = By.xpath("//android.view.View[contains(@content-desc,'Opening Balance')]//following-sibling :: android.view.View[@content-desc][1]");
    private By myPtyClosingBal = By.xpath("//android.view.View[contains(@content-desc,'Closing Balance')]//following-sibling :: android.view.View[@content-desc][1]");
    private By myPtyLedgerList = By.xpath("//android.view.View[contains(@content-desc,'Opening Balance')]//following-sibling ::*//android.view.View/android.view.View[@content-desc]");
    private By myPtySmryList = By.xpath("//android.view.View[@content-desc='Summary']//following :: android.view.View[6]//android.view.View/android.view.View[@content-desc]");
    
    private By myPtyVocSection = By.xpath("//android.view.View[contains(@content-desc, 'Vouchers')]");
    private By myPtySmVocList = By.xpath("//android.view.View[contains(@content-desc, 'Vouchers')]//following :: android.view.View[2]//android.view.View/android.view.View[@content-desc]");
    private By myPtyItmSection = By.xpath("//android.view.View[contains(@content-desc, 'Items')]"); 
    private By myPtyItmSecBack = By.xpath("(//android.widget.Button)[1]");
    private By myPtySelected = By.xpath("(//android.widget.Button)[1]//following-sibling :: android.view.View[@content-desc]");
    private By myPtyItmSecList = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//following-sibling :: *//android.view.View/android.view.View[@content-desc]");
    private By myPtySmItmList = By.xpath("//android.view.View[contains(@content-desc, 'Items')]//android.view.View[@content-desc]");
    private By myGroupMonthWiseList = By.xpath(".//android.view.View[contains(@content-desc, 'TOTAL')]//following-sibling :: *//android.view.View[@content-desc]"); // need to change loc
    private By myGroupTotalWise = By.xpath(".//android.view.View[contains(@content-desc, 'TOTAL')]");
    private By myPtyGrpQtySort = By.xpath("//android.view.View[contains(@content-desc, 'Quantity')]");
    private By myPtyGrpLstDateSort = By.xpath("//android.view.View[contains(@content-desc, 'Last')]");
    
    //Methods ~  
    public void switchPartyHeader(String myHeader) {
    	try {
    		switch(myHeader.toLowerCase()) {
    		   case "all" : {clickBy(ptyAll); break;}
    		   case "sundry creditors" : {clickBy(ptySundryCreditors); break;}
    		   case "sundry debtors" : {clickBy(ptySundryDebitors); break;}
    		   default : System.out.println("Invalid PartyHeader: "+myHeader);
    		}
    	}catch(Exception e) {
    		pagelogger.info("Error happened in switchPartyHeader... "+e);
    	}
    }
    
    public void myPartyReaderSelector(String partyHeader, String targetParty) {
    	myItemLocs = new ItemsLocator(driver);
    	try {
    		clickWebElement(partiesOption);
    		Thread.sleep(1500);
			// SWITCH PARTY HEADER ~
    		switchPartyHeader(partyHeader);
    		Thread.sleep(1000);
    		List<String> avlParties = myItemLocs.ListScroller(7, ptyPartyList, targetParty);
    		// printing
    		avlParties.stream().forEach(System.out :: println);
    		//  - slider
    		/*WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyPrevFinYr));
    		WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyNxtFinYr));
    		
    		Thread.sleep(1000);
    		swipeUsingW3C(finYrPrev.getLocation().getX()-100, finYrPrev.getLocation().getY(), 
    				      finYrNxt.getLocation().getX()+100, finYrPrev.getLocation().getY(), 
    				      500);
    		Thread.sleep(1000);
    		*/
    		
    	}catch(Exception e) {
    		pagelogger.info("Error happened in myPartyReaderSelector... "+e);
    	}
    }
    
    public boolean checkPartyInfoLocPdf(Queue<Map.Entry<Boolean,String>> checkInOption, String myAddress) { // myPtyInfo myPtyDetails myPtyLocation myPtyPdf
    	boolean verified = false;
    	try {
    		Thread.sleep(1000);
    		// info check ~
    		wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyInfo)).click();
    		Thread.sleep(1000);
    		List<WebElement> receivedContents = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myPtyDetails));
    		System.out.println("SHOWN PARTY DETAILS:-");
    		receivedContents.stream().forEach(option -> { 
    			                                  String textContent = option.getAttribute("content-desc").trim();
    			                                  System.out.println(textContent);
    		                                 });
    		
    		int height = driver.manage().window().getSize().height;
		    int width = driver.manage().window().getSize().width;
		    int xPoint = width / 2;
		    int yPoint = (int)(height * 0.3);
		    myTap(xPoint, yPoint);
		    
		   // location check in/out ~  myPtyCheckInMsg myPtyCheckInYes myPtyCheckInNo  myPtySelectAdrssClose myPtyAvlAdrss myPtyAdrssSubmit
		   for(Map.Entry<Boolean,String> locOption : checkInOption) {
			    Thread.sleep(1000); 
			    if(locOption.getKey()) {
				    wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyLocation)).click();
				    Thread.sleep(1000);
				    String CheckinMsg = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyCheckMsg)).getAttribute("content-desc").trim();
				    System.out.println("Displayed: "+ CheckinMsg);
				    if(locOption.getValue().toLowerCase().equals("yes")) {
				    	wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyCheckYes)).click();
				    	Thread.sleep(1000);
				    	if(!grandLocation) {
				    		By locPermission = By.xpath("//android.widget.Button[@text='While using the app']");
					    	wbd.until(ExpectedConditions.presenceOfElementLocated(locPermission)).click(); 
					    	grandLocation = true;
					    	Thread.sleep(1500);
				    	}
				    	receivedContents = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myPtyAvlAdrss));
				    	
				    	try {
				    	   receivedContents.stream().forEach(address -> System.out.println(address.getAttribute("content-desc"))); //***
				    	   WebElement matchedAddress = receivedContents.stream().filter(address -> address.getAttribute("content-desc")
				    			                                       .toLowerCase().equals(myAddress.toLowerCase())).collect(Collectors.toList()).get(0);
				    	   matchedAddress.click();
				    	   Thread.sleep(1000);
				    	   wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyAdrssSubmit)).click();
				    	}catch(Exception e) {
				    		System.out.println("No matched address found for: "+myAddress);
				    		wbd.until(ExpectedConditions.presenceOfElementLocated(myPtySelectAdrssClose)).click();
				    	}
				    }
				    else if(locOption.getValue().toLowerCase().equals("no")) wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyCheckNo)).click();
				    else System.out.println("No matched address found for: "+myAddress);
			   }
		   }
		
		// Pdf View Check ~  
	    Thread.sleep(1000);
	    wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyPdf)).click();
	    Thread.sleep(1000);
	    wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyPdfBack)).click();
	    
	    // hit backs ~
	    Thread.sleep(1000);
   	    WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyPrevFinYr));
   		WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyNxtFinYr));
   	
   		swipeUsingW3C(finYrPrev.getLocation().getX()-100, finYrPrev.getLocation().getY(), 
   				      finYrNxt.getLocation().getX()+100, finYrPrev.getLocation().getY(), 
   				      500);
   		Thread.sleep(1000);
   		verified = true; // if all done well ~
      }catch(Exception e) {
	    	 pagelogger.info("Error happened in checkPartyInfoLocPdf... "+e);
	    	 // - slider
	    	 try {
	    		 Thread.sleep(1500);
		    	 WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyPrevFinYr));
		         WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyNxtFinYr));
		    	
		         swipeUsingW3C(finYrPrev.getLocation().getX()-100, finYrPrev.getLocation().getY(), 
		    				      finYrNxt.getLocation().getX()+100, finYrPrev.getLocation().getY(), 
		    				      500);
		         Thread.sleep(1000);
	    	}catch(Exception inner) {
	    		 pagelogger.info("Error happened in Method checkPartyInfoLocPdf, While Swiping Horizontal...");
	    	}
       }
       return verified;
    }
    
   public void checkCallCreateEntrySetReminder(String option, List<String> serialData) { //, String radioOption
    	myItemLocs = new ItemsLocator(driver);
    	boolean shownPartiesPg = false;
    	try {
    		Thread.sleep(1000); //  
    		switch(option.toLowerCase()) {
    		   case "call" : {
    			   clickBy(callButton); 
    			   Thread.sleep(1000);
    			   Runtime.getRuntime().exec("adb shell monkey -p com.finlitetech.livekeeping -c android.intent.category.LAUNCHER 1");
    		       break; // call
    		   }
    		   case "createentry" : {
    			    clickBy(createEntry);
    			    if(serialData.get(0).equalsIgnoreCase("SALES")) {
        			    // voc details ~
        				List<String> vocData = ExcelUtils.getDataList(vocDataPath,"createVoc","TC_01",0,3);
        				// item Data ~
        				List<List<String>> addOnItems = ExcelUtils.getSimilarDataList(vocDataPath,"itemDetails","TC_01", 0, 3);
        				
        			    List< ArrayList<String> > voucherData = createVoucherMandatory(vocData.get(0),vocData.get(1),vocData.get(2),addOnItems); //true-edit, false-delete
    			    }
    			    else if(serialData.get(0).equalsIgnoreCase("SALES ORDER")) {
    			    	// voc details ~
    					List<String> vocData = ExcelUtils.getDataList(vocDataPath,"createVoc","TC_04",0,3);
    					// item Data ~
    					List<List<String>> addOnItems = ExcelUtils.getSimilarDataList(vocDataPath,"itemDetails","TC_04", 0, 3);
        				
        			    List< ArrayList<String> > voucherData = createVoucherMandatory(vocData.get(0),vocData.get(1),vocData.get(2),addOnItems); //true-edit, false-delete
    			    }
    			    else if(serialData.get(0).equalsIgnoreCase("PURCHASE")) {
                    	// voc details ~
            			List<String> vocData = ExcelUtils.getDataList(vocDataPath,"createVoc","TC_06",0,3);
            			// item Data ~
            			List<List<String>> addOnItems = ExcelUtils.getSimilarDataList(vocDataPath,"itemDetails","TC_06", 0, 3);
        				
        			    List< ArrayList<String> > voucherData = createVoucherMandatory(vocData.get(0),vocData.get(1),vocData.get(2),addOnItems); //true-edit, false-delete
    			    }
    			    else if(serialData.get(0).equalsIgnoreCase("RECEIPT")) {
        			    // voc details ~
                    	List<String> repData = ExcelUtils.getDataList(vocDataPath,"receiptData","TC_01",0,10);
                   
            			List<String> voucherData = createReceiptPaymentMandatory(repData.get(0),repData.get(1),repData.get(2),repData.get(3),repData.get(4), 
            					                                                 repData.get(5),repData.get(6),repData.get(7),repData.get(8),repData.get(9));
    			    }
    			    else System.out.println("For now Script have been configured with creating Sales,Purchase,Receipt not for: "+serialData.get(0)+ "Wanna Create more Entry? Pls Update Code :)");
    			    
    			    //createVoucherMandatory("Sales","Pure Pharma & Co.","NatashaSales", new String[] {"Calcium Tablets", "Collagen", "Iron Tablets"});
    			    shownPartiesPg = true;
    			    break; // createentry
    			}
    		   case "setreminder" : {
    			   clickBy(setReminder); 
    			   Thread.sleep(1000);
    			   if(serialData.get(0).toLowerCase().equals("sms")) { // sms 
    				    WebElement smsCkBox = wbd.until(ExpectedConditions.presenceOfElementLocated(smsCheckBox));
    				    String isChecked = smsCkBox.getAttribute("checked");
    				    System.out.println("SMS CHECKBOX STS: "+isChecked);
    				    if(!"true".equals(isChecked)) clickWebElement(smsCkBox); else System.out.println("SMS CheckBox is already checked..");
			    		Thread.sleep(1000); 
			    		WebElement mbField = wbd.until(ExpectedConditions.presenceOfElementLocated(setRemMobInput));
			    		mbField.click(); mbField.clear(); mbField.sendKeys(serialData.get(1));
			       }
			       if(serialData.get(2).toLowerCase().equals("email")) { // email
			        	try{
			        		clickBy(setRemAddEmail);
			        	}catch(Exception addEmlExp) {
			        		System.out.println("AddEmail Button not found..."); 
			        	}
			        	Thread.sleep(1000);
			        	WebElement emlCkBox = wbd.until(ExpectedConditions.presenceOfElementLocated(emailCheckBox));
    				    String isChecked = emlCkBox.getAttribute("checked");
    				    System.out.println("EMAIL CHECKBOX STS: "+isChecked);
    				    if(!"true".equals(isChecked)) clickWebElement(emlCkBox); else System.out.println("EMAIL CheckBox is already checked..");
    				    Thread.sleep(1000); 
			        	WebElement emlField = wbd.until(ExpectedConditions.presenceOfElementLocated(setRemEmailInput));
			        	emlField.click(); emlField.clear(); emlField.sendKeys(serialData.get(3));
			       }
			       Thread.sleep(1000);
			       switch(serialData.get(4).toLowerCase()) {
				       case "instantreminder" : { 
				    	   clickBy(instantReminder);
				    	   //send reminder button ~   
					       Thread.sleep(1000);
					       String myCreditsLeft = wbd.until(ExpectedConditions.presenceOfElementLocated(sr_creditsLeft)).getAttribute("content-desc");
					       System.out.println("REMAINING CREDITS LEFT: "+myCreditsLeft);
					       wbd.until(ExpectedConditions.presenceOfElementLocated(sendReminderButton)).click();
				    	   break; // instantreminder
				       }
				       case "schedulereminder" : { 
				    	  clickBy(scheduleReminder); 
				    	  // set time ~ 
				    	  if(serialData.get(5).equalsIgnoreCase("settime")) {
				    		 clickBy(selectTime); Thread.sleep(1000);
					    	 selectTime(serialData.get(6), serialData.get(7)); // time, session
				    	  }
				    	  
				    	  // set frequency ~  daily weekly weekList monthly allDates onDueDate 
				    	  switch(serialData.get(8).toLowerCase()) {
				    	     case "daily" : {clickBy(daily); break;}
				    	     case "weekly" : {clickBy(weekly); Thread.sleep(1000); selectWeekDay(serialData.get(9)); break;}
				    	     case "monthly" : {clickBy(monthly); Thread.sleep(1000); selectDateOfMonth(serialData.get(9)); break;}
				    	     case "onduedate" :	{
				    	    	 clickBy(onDueDate); Thread.sleep(1000); 
				    	    	 WebElement dayfield = wbd.until(ExpectedConditions.presenceOfElementLocated(sendReminderEvery));
				    	    	 dayfield.click(); dayfield.clear(); dayfield.sendKeys(serialData.get(9));
				    	    	 Thread.sleep(1000);
				    	    	 verticalSwipe(0.4f, 0.7f);
				    	    	 break;
				    	     }
				    	  }
				    	  break; // schedulereminder
				       }
			          default : System.out.println("Invalid Radio Button >> Set Reminder");
			      }
			       Thread.sleep(1000);
			       //update / set reminder button ~  
			       verticalSwipe(0.5f, 0.2f);
			       Thread.sleep(1000);
			       String myCreditsLeft = "";
			       boolean setRemBtnFound = false;
			       try {  
			    	   myCreditsLeft = wbd.until(ExpectedConditions.presenceOfElementLocated(setRemCreditsLeft)).getAttribute("content-desc");
			    	   wbd.until(ExpectedConditions.presenceOfElementLocated(setRemButton)).click();
			    	   setRemBtnFound = true;
			       }catch(Exception uptRem) {
			    	    System.out.println("Set_Reminder Button not shown...");
			       }
			       if(!setRemBtnFound) { // then proceed to find and click update reminder ~
			    	   try {
				    	   myCreditsLeft = wbd.until(ExpectedConditions.presenceOfElementLocated(upr_creditsLeft)).getAttribute("content-desc");
				    	   wbd.until(ExpectedConditions.presenceOfElementLocated(updateReminder)).click();
				       }catch(Exception setRem) {
				    	    System.out.println("Update_Reminder Button not shown...");
				       }
			       }
			       System.out.println("REMAINING CREDITS LEFT: "+myCreditsLeft);
    			   break; // setreminder
    		   }
    		   default : System.out.println("Invalid Action: "+option);
    		}
    		
    		// hit backs ~
    	    if(!shownPartiesPg) {
    	        Thread.sleep(1000);
    	    	WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyPrevFinYr));
           		WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyNxtFinYr));
           	
           		swipeUsingW3C(finYrPrev.getLocation().getX()-100, finYrPrev.getLocation().getY(), 
           				      finYrNxt.getLocation().getX()+100, finYrPrev.getLocation().getY(), 
           				      500);
    	    }
    	    
       		Thread.sleep(1000);
       		wbd.until(ExpectedConditions.presenceOfElementLocated(ptyBackButton)).click();
       		
    	}catch(Exception e) {
    		pagelogger.info("Error happened in checkCallCreateEntrySetReminder..."+e);
    	}
    }
   
   
   private void selectWeekDay(String myDay) {
	   try { 
		   Thread.sleep(1000);
		   List<WebElement> ALLDAYS = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(weekList));
		   WebElement matchedDay = ALLDAYS.stream().filter(day -> day.getAttribute("content-desc")
		                                                              .equalsIgnoreCase(myDay.trim()))
				                                                      .findFirst()
				                                                      .orElse(null);
		   if(matchedDay!=null) clickWebElement(matchedDay);
		   else System.out.println("No Match Found for: "+myDay);
		   
	   }catch(Exception e) {
		   pagelogger.info("Error happened in selectWeekDay..."+e);
	   }	
   }
   
   private void selectDateOfMonth(String myDate) {
	   try {
		   Thread.sleep(1000);
		   int tarDate = Integer.parseInt(myDate);
		   boolean found = false;
		   int viewSize = 1;
		   int frameSize = 7;
		   String prevContent = "";
		   List<WebElement> ALLDATES = null;
		   while(!found) {
		  			if(viewSize > frameSize) {
		  				    viewSize = 1;
		  				    WebElement CurrentfirstOption = ALLDATES.get(0);
			    			WebElement CurrentlastOption = ALLDATES.get(ALLDATES.size()-1);
			    			   
			   			    int Element_X1 = CurrentfirstOption.getLocation().getX();
			   			    int Element_Y1 = CurrentfirstOption.getLocation().getY();
			   			    
			   			    int Element_X2 = CurrentlastOption.getLocation().getX();
			   			    int Element_Y2 = CurrentlastOption.getLocation().getY();
			   			     
			   			    // swipe ~
			   			    int headerDate = Integer.parseInt(CurrentfirstOption.getAttribute("content-desc").trim());  
			   			    int tailDate = Integer.parseInt(CurrentlastOption.getAttribute("content-desc").trim()); 
			   			    System.out.println(headerDate +" "+tailDate+ " == "+ tarDate);
			   			    
			   		        if(tarDate < headerDate && tarDate < tailDate) my_action.dragAndDropBy(CurrentfirstOption, Element_X2, Element_Y2).perform();
			   		        else my_action.dragAndDropBy(CurrentlastOption, -Element_X2, Element_Y2).perform();
			    			Thread.sleep(2000);
		  			}
		  			ALLDATES = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(allDates));
		  			
		  			String curListLastOption = ALLDATES.get(ALLDATES.size()-1).getAttribute("content-desc");
		  			// if same then immediately break ~
		  			if(curListLastOption.equals(prevContent)) break;
		  			// get the list last item after read it ~
		  			prevContent = ALLDATES.get(ALLDATES.size()-1).getAttribute("content-desc");
		  			for(WebElement item :ALLDATES) {
		  				 viewSize++;
		  				 String optionContext = item.getAttribute("content-desc");
		  				 if(!myDate.isEmpty() && myDate !=null) {
		  	  				 if(optionContext.toLowerCase().equals(myDate.toLowerCase())) {
		  	  					 item.click(); found=true; break; 
		  	  			     } 
		  		         }
		  		   }
		  	 }
		   
		   if(!found) System.out.println("REQUESTED DATE: "+ myDate +" NOT FOUND...");
		   
	   }catch(Exception e) {
		   pagelogger.info("Error happened in selectDateOfMonth..."+e);
	   }
   }  
	
  private void selectTime(String myTime, String session) { //  
	      try {
	    	   System.out.println("Excel time:"+ myTime);
	    	   Thread.sleep(1000);
	    	   // ✅ Use formatter that accepts both "5:30" and "05:30"
	           DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("H:mm");
	           DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("HH:mm");
	           LocalTime tarTime = LocalTime.parse(myTime.trim(), inputFormatter);

	           // ✅ Format tarTime into consistent display format for comparison
	           String formattedTargetTime = tarTime.format(displayFormatter);
	           System.out.println("Formatted target time: " + formattedTargetTime);
			   boolean found = false;
			   int viewSize = 1;
			   int frameSize = 4;
			   String prevContent = "";
			   List<WebElement> ALLTIME_STAMPS = null;
			   while(!found) {
			  			if(viewSize > frameSize) {
			  				    viewSize = 1;
			  				    WebElement CurrentfirstOption = ALLTIME_STAMPS.get(0);
				    			WebElement CurrentlastOption =  ALLTIME_STAMPS.get(ALLTIME_STAMPS.size()-1);
				    			   
				   			    int Element_X1 = CurrentfirstOption.getLocation().getX();
				   			    int Element_Y1 = CurrentfirstOption.getLocation().getY();
				   			    
				   			    int Element_X2 = CurrentlastOption.getLocation().getX();
				   			    int Element_Y2 = CurrentlastOption.getLocation().getY();
				   			     
				   			    // swipe ~
				   			    LocalTime headerTime = LocalTime.parse(CurrentfirstOption.getAttribute("content-desc").trim());  
				   			    LocalTime tailTime = LocalTime.parse(CurrentlastOption.getAttribute("content-desc").trim()); 
				   			    System.out.println(headerTime +" "+tailTime+ " == "+ tarTime);
				   			    
				   		        if(tarTime.isBefore(headerTime) && tarTime.isBefore(tailTime)) swipeUsingW3C(Element_X1,Element_Y1, Element_X2,Element_Y2, 500);
				   		        else swipeUsingW3C(Element_X2,Element_Y2, Element_X1,Element_Y1, 500);
				    			Thread.sleep(2000);
			  			}
			  			ALLTIME_STAMPS = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(selectTimeList));
			  			
			  			String curListLastOption = ALLTIME_STAMPS.get(ALLTIME_STAMPS.size()-1).getAttribute("content-desc");
			  			// if same then immediately break ~
			  			if(curListLastOption.equals(prevContent)) break;
			  			// get the list last item after read it ~
			  			prevContent = ALLTIME_STAMPS.get(ALLTIME_STAMPS.size()-1).getAttribute("content-desc");
			  			for(WebElement item :ALLTIME_STAMPS) {
			  				 viewSize++;
			  				 String optionContext = item.getAttribute("content-desc");
			  				 if(!myTime.isEmpty() && myTime !=null) {
			  	  				 if(optionContext.toLowerCase().equals(formattedTargetTime.toLowerCase())) {
			  	  					 item.click(); found=true; break; 
			  	  			     }
			  		         }
			  		   }
			  	 }
			   if(!found) System.out.println("REQUESTED DATE: "+ myTime +" NOT FOUND...");
			   
			   // session ~
			   Thread.sleep(1000);
		       if(session.equalsIgnoreCase("am")) clickBy(sessionAM); //am
		       if(session.equalsIgnoreCase("pm")) clickBy(sessionPM); //pm
			   
		  }catch(Exception e) {
			 pagelogger.info("Error happened in selectTime..."+ e);
		  }
	   }
//ptyLedger ptyLedgerList ptySummary ptyPendingVouchers ptyNotes ptyNotesList myPtyOpeningBal myPtyClosingBal myPtyLedgerList myPtySmryList myGroupMonthWiseList myGroupTotalWise 
      public void lsnChanger(String mySection) {
    	 try {
    		 switch(mySection.toLowerCase()) {
    			 case "ledger" : {clickBy(ptyLedger); break;}
    			 case "summary" : {clickBy(ptySummary); break;}
    			 case "notes" : {clickBy(ptyNotes); break;}
    		     default : System.out.println("Invalid choice: "+mySection);
    		 }
    	 }catch(Exception e) {
    		 pagelogger.info("Error happened in lsnChanger..."+ e);
    	 }
      }
      
      public void ledgerScroll() {
    	  myItemLocs = new ItemsLocator(driver);
    	  try {
    		  String balance = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyOpeningBal)).getAttribute("content-desc").replace("\n", "");
    		  System.out.println("Opening Balance: "+balance);
    		  balance = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyClosingBal)).getAttribute("content-desc").replace("\n", "");;
    		  System.out.println("Closing Balance: "+balance);
    		  
    		  List<String> allVouchers = myItemLocs.ListScroller(5, ptyLedgerList, "");
    		  if(allVouchers!=null) allVouchers.stream().forEach(System.out :: println);
    		  else System.out.println("vouchers from ledger Section is null...");
    	  }catch(Exception e) {
    		  pagelogger.info("Error happened in ledgerScroll..."+ e);
    	  }
      }
      
     public void summaryScroll(String group, String type, String typeOption) {
    	  myItemLocs = new ItemsLocator(driver);
    	  try {
    		  // if shows pending vouchers pop-up button ~ 
    		  try {
    			 WebElement pendVoc = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyPendingVouchers));
    			 String pendingCount = pendVoc.getAttribute("content-desc").replace("Pending Vouchers\n", "");
    			 System.out.println("PENDING TO SYNC VOUCHER: "+pendingCount);
    			 pendVoc.click();
    			 Map<String, Integer> receivedStatus = readAndCountVocStatus("pending");
    			 receivedStatus.entrySet().stream().forEach(status -> System.out.println(status.getKey() + ": " + status.getValue()));
                 //... no.of pending == pending count...
    			 if(pendingCount.equals(receivedStatus.get("not synced")+"")) 
    				 System.out.println("SHOWN PENDING_VOUCHERS: "+ pendingCount+" equals "+receivedStatus.get("not synced") +" LISTED PENDING_VOUCHERS");
    			 else System.out.println("SHOWN PENDING_VOUCHERS: "+ pendingCount+" not_equals "+receivedStatus.get("not synced") +" LISTED PENDING_VOUCHERS");
    		  }catch(Exception smryScroll) {
    			  pagelogger.info("Pending Vouchers not found...");
    		  }
    		  
    		  // myGroupMonthWiseList myGroupTotalWise
    		  int hitBackCount = 0;
    		  if(group.equalsIgnoreCase("vouchers")) {
    			  int i = 2;
    			  while(i-- > 0) {
    				  Thread.sleep(1000);
    				  WebElement tarSection = null;
    				  try {
    					  tarSection = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyVocSection)); 
    				  }catch(Exception e) {
    					   System.out.println("Vouchers Section is not available..");
    				  }  
    				  if(tarSection!=null) break;
    				  else verticalSwipe(0.8f, 0.2f);
    			  }
    			  myItemLocs.ListScroller(7, myPtySmVocList, type);
    			  Thread.sleep(1000);
    			  if(typeOption.equalsIgnoreCase("total")) {
    				  wbd.until(ExpectedConditions.presenceOfElementLocated(myGroupTotalWise)).click(); 
    			  }else{
    				  try {
    					  List<WebElement> avlMonths = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myGroupMonthWiseList));
        				  avlMonths.stream().filter(month -> month.getAttribute("content-desc").toLowerCase().contains(typeOption.toLowerCase())).collect(Collectors.toList()).get(0).click();
    				  }catch(Exception avlMonth) {
    					  pagelogger.info("Either Month section / No matching Month found: "+typeOption);
    				  }
    			  }
    			  hitBackCount = 1;
    		  }
    		  else if(group.equalsIgnoreCase("items")) {
    			  int i = 2;
    			  while(i-- > 0) {
    				  Thread.sleep(1000);
    				  WebElement tarSection = null;
    				  try {
    					  tarSection = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyItmSection)); 
    				  }catch(Exception e) {
    					   System.out.println("Items Section is not available..");
    				  }  
    				  if(tarSection!=null) break;
    				  else verticalSwipe(0.8f, 0.2f);
    			  }
    			  myItemLocs.ListScroller(7, myPtySmItmList, type);
    			  Thread.sleep(1000);
    			  // myPtyItmSecBack  myPtyItmSecList
				  // reading ~
				  List<String> all_Items = myItemLocs.ListScroller(11, myPtyItmSecList, "");
				  
				  if(all_Items.size() > 0 && all_Items!=null) {
					  System.out.println("<< ITEMS FOUND ARE >>"); all_Items.stream().forEach(System.out :: println);
				  }
				  else System.out.println("0 items found... when clicked: "+group +" >"+type);
		          // resetting list by swiping up ~
				  verticalSwipe(0.2f, 0.8f);
				  Thread.sleep(1500);
				  // selecting item ~
				  myItemLocs.ListScroller(11, myPtyItmSecList, typeOption);
				  hitBackCount = 2;
    		  }
    		  
    		  Thread.sleep(1000);
    		  String SELECTED_PARTY = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtySelected)).getAttribute("content-desc");
			  List<String> entryList = myItemLocs.ListScroller(9, myItemLocs.itemHoldersList, "");
			  if(entryList.size() > 0) entryList.stream().forEach(System.out :: println);
			  else System.out.println("No Entry found inside --> "+SELECTED_PARTY);
			  
			  // hit back ~
			  while(hitBackCount-- > 0) {
				  Thread.sleep(1500);
				  wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyItmSecBack)).click(); 
			  }
			 
    	  }catch(Exception e) {
    		  pagelogger.info("Error happened in summaryScroll..."+ e);
    	  }
      }
     
     public void notesScroll(String myNotes) { // ptyNotes notesNoActivityMsg ptyNotesList notesInputBox notesInputAdd notesInputAttachBtn
    	 boolean notesDisplayed = true;
    	 try { 
    		 String myPartyName = wbd.until(ExpectedConditions.presenceOfElementLocated(mySelectedPtyName)).getAttribute("content-desc").replaceAll("\n", "").trim();
    		 try {
    			 String noNotesMsg = wbd.until(ExpectedConditions.presenceOfElementLocated(notesNoActivityMsg)).getAttribute("content-desc").replaceAll("\n", "").trim();
    			 System.out.println("Displayed Message >> Notes_Section "+ noNotesMsg + " for Selected Party: "+myPartyName);
    			 notesDisplayed = false;
    		 }catch(Exception noNotesFound) {
    			 System.out.println("Notes Found... under: "+myPartyName);
    		 }
    		 
    		// NO NOTES DATA PROVIDED ~
    		if(!myNotes.isEmpty()) System.out.println("Going To Add Notes: "+myNotes);
			else { System.out.println("No Notes Provided, So Exit..."); return;}
    		
    		if(notesDisplayed) {
    			myItemLocs.ListScroller(4, ptyNotesList, "").stream().forEach(System.out :: println);
    	    }
			Thread.sleep(1000);
			WebElement notesInput = wbd.until(ExpectedConditions.presenceOfElementLocated(notesInputBox));
			notesInput.click(); notesInput.clear(); notesInput.sendKeys(myNotes);
			Thread.sleep(1000);
			wbd.until(ExpectedConditions.presenceOfElementLocated(notesInputAdd)).click();
			Thread.sleep(1000);
			// checking if the added notes has been registered ~
			verticalSwipe(0.2f, 0.8f); // one-time swipe-up ~
			Thread.sleep(1000);
			
			List<String> addedNotes = myItemLocs.ListScroller(4, ptyNotesList, myNotes);
			if(addedNotes!=null) System.out.println("Added Notes: "+addedNotes.get(0));
    	 }catch(Exception e) {
    		 pagelogger.info("Error happened in notesScroll..."+ e);
    	 }
     }
     
     public void lsnChecker(String section, List<String> my_Data) {
    	 try {
    		 lsnChanger(section);
    		 Thread.sleep(1000);
    		 switch(section.toLowerCase()) {
    		   case "ledger" : { ledgerScroll(); break;}
    		   case "summary" : { summaryScroll(my_Data.get(0), my_Data.get(1), my_Data.get(2)); break;}
    		   case "notes" : { notesScroll(my_Data.get(0)); break;}
    		 }
    		
    		// Hit backs ~ ptyLedger ptyNotes myPtyPrevFinYr myPtyNxtFinYr
    		Thread.sleep(2000);
 	    	WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyLedger));
            WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyNotes));
        	
        	swipeUsingW3C(finYrPrev.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
        				  finYrNxt.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
        				  500);
    		Thread.sleep(1000);
            wbd.until(ExpectedConditions.presenceOfElementLocated(ptyBackButton)).click();
    	 }catch(Exception e) {
    		 pagelogger.info("Error happened in lsnChecker..."+ e);
    	 }
     }
     
     public void switchAndSearch(String myHeader, String myParty) { // ptySearchButton ptySearchBox ptyCloseButton ptySearchBackButton ptyPartyList
    	 try {
     		 clickWebElement(partiesOption);
     		 // switch headers ~
     		 Thread.sleep(1500);
    		 switchPartyHeader(myHeader);
    		 Thread.sleep(1000);
    		 wbd.until(ExpectedConditions.presenceOfElementLocated(ptySearchButton)).click();
    		 Thread.sleep(1000);
    		 WebElement ptySearchBx = wbd.until(ExpectedConditions.presenceOfElementLocated(ptySearchBox));
    		 ptySearchBx.click(); ptySearchBx.clear(); ptySearchBx.sendKeys(myParty);
    		 Thread.sleep(1500);
    		 
    		 try {
    			 List<WebElement> matchedParty = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ptyPartyList));
        		 matchedParty.stream().filter(party -> party.getAttribute("content-desc").toLowerCase().contains(myParty.toLowerCase()))
        		                                                                                       .collect(Collectors.toList())
        		                                                                                       .get(0).click();
    		 }catch(Exception whenNoMatchedParty) {
    			 System.out.println("No Matching Party Found For Party: "+myParty);
    			 wbd.until(ExpectedConditions.presenceOfElementLocated(ptyCloseButton)).click();
    		 }
    		 
    		 // Hit Backs ~
    		 Thread.sleep(1000);
    		 WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyLedger));
             WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyNotes));
         	
         	 swipeUsingW3C(finYrPrev.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
         				  finYrNxt.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
         				  500);
     		 Thread.sleep(1000);
     		 // clear the input to show the parties back button ~
     		 wbd.until(ExpectedConditions.presenceOfElementLocated(ptyCloseButton)).click();
     		 Thread.sleep(1000);
     		 wbd.until(ExpectedConditions.presenceOfElementLocated(ptyBackButton)).click();
    		 
    	 }catch(Exception e) {
    		 pagelogger.info("Error happened in switchAndSearch..."+ e);
    	 }
     }
     
    public void verifySortAmtBalance(String myHeader) { // ptyNameSort ptyBalanceSort ptyPartyList
    	 List<SimpleEntry<String, By>> sortButtons = new ArrayList<>();
			sortButtons.add(new SimpleEntry<String, By>("Name",ptyNameSort));
			sortButtons.add(new SimpleEntry<String, By>("Balance",ptyBalanceSort));
			sortButtons.add(new SimpleEntry<String, By>("NameAndBalance", null));
    	 try {
    		 clickWebElement(partiesOption);
      		 // switch headers ~
      		 Thread.sleep(1500);
     		 switchPartyHeader(myHeader);
     		 Thread.sleep(1000);
    		 nameBalanceResultAnnouncer(7, ptyPartyList, sortButtons);
    	 }catch(Exception e) {
    		 pagelogger.info("Error happened in verifySortAmtBalance..."+ e);
    	 }
     }
     
     
  private void nameBalanceResultAnnouncer(int frameSize, By optionList, List< SimpleEntry<String, By> > sortBtns) {
   	  try {
   		 myItemLocs = new ItemsLocator(driver);
   		 int typeChanger= 0;
   		 while(typeChanger < 3) {
   			     Thread.sleep(1000);
   				 String sortButton = "";
   				 // before sort
   				 List<String> BEFORE_DATA = myItemLocs.ListScroller(frameSize, optionList, "");
   				 if(typeChanger == 0 || typeChanger == 2) {
   				     sortButton = sortBtns.get(typeChanger).getKey();
   					 // after sort
   				     if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
   				     else clickBy(sortBtns.get(typeChanger).getValue());
   				     Thread.sleep(1000);
   					 List<String> AFTER_DATA = myItemLocs.ListScroller(frameSize, optionList, "");
   					 BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
   						                                                String [] splitContent = option.split("\n");
   						                                                return splitContent[0].trim();
   				                                                     }).collect(Collectors.toList());
   					 AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
   				                                                       String [] splitContent = option.split("\n");
   				                                                       return splitContent[0].trim();
   				                                                   }).collect(Collectors.toList());
   					String result = myItemLocs.stringSortValidator(BEFORE_DATA);
   					System.out.println("Before sorting "+ sortButton +"Order: "+result);
   								
   					result = myItemLocs.stringSortValidator(AFTER_DATA);
   					System.out.println("After sorting "+ sortButton +"Order: "+result);
   			
   				 }
   				if(typeChanger == 1 || typeChanger == 2) {
   				   sortButton = sortBtns.get(typeChanger).getKey();
   				   // after sort
   				   if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
   				   else clickBy(sortBtns.get(typeChanger).getValue());
   				   Thread.sleep(1000);
   				   List<String> AFTER_DATA = myItemLocs.ListScroller(frameSize, optionList, "");
   				   List<Double> AMTS_BEFORE = BEFORE_DATA.stream().map(option ->{ 
   					                                                     String [] splitContent = option.split("\n");
   					                                                     if(splitContent.length > 1) {
   					                                                         return Double.parseDouble(splitContent[3].replaceAll(",", ""));
   					                                                     }else {
   					                                                    	 System.out.println("less string length: "+Arrays.toString(splitContent)); return 0.0;
   				                                                         }
   				                                                   }).collect(Collectors.toList());
   				   List<Double> AMTS_AFTER = AFTER_DATA.stream().map(option ->{ 
   																	    String [] splitContent = option.split("\n");
   												                        if(splitContent.length > 1) {
   												                           return Double.parseDouble(splitContent[3].replaceAll(",", ""));
   												                        }else {
   												                      	 System.out.println("less string length: "+Arrays.toString(splitContent)); return 0.0;
   												                        }
   				                                                   }).collect(Collectors.toList());
   				   
   				  String result = myItemLocs.numberSortValidator(AMTS_BEFORE);
   				  System.out.println("Before sorting "+ sortButton +"Order: "+result);
   								
   				  result = myItemLocs.numberSortValidator(AMTS_AFTER);
   				  System.out.println("After sorting "+ sortButton +"Order: "+result);
  				
   			   }
   			  // resetting list ~
			  Thread.sleep(1000);
			  if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
			  else clickBy(sortBtns.get(typeChanger).getValue());
   			  typeChanger++;
   		   }
   		}catch(Exception e){
   			pagelogger.info("Error happened in nameBalanceResultAnnouncer..."+ e);
   		} 
     }
  
  private void dateQtySortResultAnnouncer(int frameSize, By optionList, List< SimpleEntry<String, By> > sortBtns) {
	  myItemLocs = new ItemsLocator(driver);
	  try {
		 int typeChanger= 0;
		 while(typeChanger < 3) { 
			     Thread.sleep(1000);
				 String sortButton = "";
				 // before sort
				 List<String> BEFORE_DATA = myItemLocs.ListScroller(frameSize, optionList, "");
				 if(typeChanger == 0 || typeChanger == 2) {
				     sortButton = sortBtns.get(typeChanger).getKey();
					 // after sort
				     if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				     else clickBy(sortBtns.get(typeChanger).getValue());
				     Thread.sleep(1000);
					 List<String> AFTER_DATA = myItemLocs.ListScroller(frameSize, optionList, "");
					 BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
						                                                String [] splitContent = option.split("\n");
				                                                        return splitContent[1].substring(0, splitContent[1].indexOf("|")).trim();
				                                                      }).collect(Collectors.toList());
					 AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
				                                                       String [] splitContent = option.split("\n");
				                                                       return splitContent[1].substring(0, splitContent[1].indexOf("|")).trim();
				                                                    }).collect(Collectors.toList());
					String result = myItemLocs.dateSortValidator(BEFORE_DATA);
					System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
					result = myItemLocs.dateSortValidator(AFTER_DATA);
					System.out.println("After sorting "+ sortButton +"Order: "+result);
						
				 }
				if(typeChanger == 1 || typeChanger == 2) {
				   sortButton = sortBtns.get(typeChanger).getKey();
				   // after sort
				   if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				   else clickBy(sortBtns.get(typeChanger).getValue());
				   Thread.sleep(1000);
				   List<String> AFTER_DATA = myItemLocs.ListScroller(frameSize, optionList, "");
				   List<Double> BEFORE_AMTS = BEFORE_DATA.stream().map(option ->{ 
					                                                    String [] splitContent = option.split("\n");
					                                                    if(splitContent.length > 4) {
						                                                     try {
						                                                         return Double.parseDouble(splitContent[5].replace(",", "").trim());
						                                                     }catch (NumberFormatException e) {
						                                                         System.out.println("Invalid number format in: " + Arrays.toString(splitContent));
						                                                         return 0.0;
						                                                     }
					                                                    }else { System.out.println("less string size: "+Arrays.toString(splitContent)); return 0.0; }
				                                                   }).collect(Collectors.toList());
				   List<Double> AFTER_AMTS = AFTER_DATA.stream().map(option ->{ 
					                                                     String [] splitContent = option.split("\n");
													                     if(splitContent.length > 4) {
													                          try {
													                                return Double.parseDouble(splitContent[5].replace(",", ""));
													                          }catch (NumberFormatException e) {
													                                System.out.println("Invalid number format in: " + Arrays.toString(splitContent));
													                                return 0.0;
													                          }
													                      }else { System.out.println("less string size: "+Arrays.toString(splitContent)); return 0.0; }
				                                                   }).collect(Collectors.toList());
				   
				   String result = myItemLocs.numberSortValidator(BEFORE_AMTS);
				   System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
				   result = myItemLocs.numberSortValidator(AFTER_AMTS);
				   System.out.println("After sorting "+ sortButton +"Order: "+result);
				   			
				}
				
				// resetting list ~
			    Thread.sleep(1000);
			    if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				else clickBy(sortBtns.get(typeChanger).getValue());
			
		    typeChanger++;
		  }
		}catch(Exception e) {
			pagelogger.info("Error happened in dateAmtSortResultAnnouncer..."+ e);
		} 
     }
  
   public void sumryItemSelector(String section, String type) {
	   try {
		 if(section.equalsIgnoreCase("items")) {
	 		  int i = 2;
	 		  while(i-- > 0) {
	 			  Thread.sleep(1000);
	 			  WebElement tarSection = null;
	 			  try {
	 				  tarSection = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyItmSection)); 
	 			  }catch(Exception e) {
	 				  System.out.println("Voucher Section is not available..");
	 			  }  
	 			  if(tarSection!=null) break;
	 			  else verticalSwipe(0.8f, 0.2f);
	 		  }
	 		  myItemLocs.ListScroller(7, myPtySmItmList, type); // to click the preferred item Group ~
		 }else System.out.println("Invalid Section Provided: "+section);  
	   }catch(Exception e) {
		   pagelogger.info("Error happened in sumryItemSelector..."+ e);
	   }
   }
  
	public void verifySortQtyDate(String myHeader, String targetParty, String mySection, List<String> my_GrpData) { // myPtyItmSecList myPtyGrpQtySort myPtyGrpLstDateSort
	 	 List<SimpleEntry<String, By>> sortButtons = new ArrayList<>();
				sortButtons.add(new SimpleEntry<String, By>("GrpLastDate",myPtyGrpLstDateSort));
				sortButtons.add(new SimpleEntry<String, By>("Qty",myPtyGrpQtySort));
				sortButtons.add(new SimpleEntry<String, By>("GrpLastDateAndQty", null));
	 	 try {
   		     clickWebElement(partiesOption);
	   		 // switch headers ~
	   		 Thread.sleep(1500);
	  		 myPartyReaderSelector(myHeader, targetParty);
	  		 Thread.sleep(1000);
	  		 lsnChanger(mySection);
   		     Thread.sleep(1000);
   		     sumryItemSelector(my_GrpData.get(0), my_GrpData.get(1));
   		     Thread.sleep(1000);
	  		 dateQtySortResultAnnouncer(11, myPtyItmSecList, sortButtons);
	  		 Thread.sleep(1000);
	  		 
	  		 //Hit Backs ~ myPtyItmSecBack
	  		 wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyItmSecBack)).click(); 
	  		 Thread.sleep(1000);
 	    	 WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyLedger));
             WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyNotes));
        	
             swipeUsingW3C(finYrPrev.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
        				  finYrNxt.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
        				  500);
    		 Thread.sleep(1000);
             wbd.until(ExpectedConditions.presenceOfElementLocated(ptyBackButton)).click();
	  		 
	 	 }catch(Exception e) {
	 		 pagelogger.info("Error happened in verifySortQtyDate..."+ e);
	 	 }
	 }
	
	
 public void changeDurationInSummaryScroll(String group, String type, String typeOption, String myDurationType, String mySDate, String myEDate) {
  	  myItemLocs = new ItemsLocator(driver);
  	  myReport   = new ReportsLocator(driver);
  	  try {
  		  // if shows pending vouchers pop-up button ~ 
  		  try {
  			 WebElement pendVoc = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyPendingVouchers));
  			 String pendingCount = pendVoc.getAttribute("content-desc").replace("Pending Vouchers\n", "");
  			 System.out.println("PENDING TO SYNC VOUCHER: "+pendingCount);
  			 pendVoc.click();
  			 // fin year selector ~
  			 Thread.sleep(1000);
  			 changeFinYearDuration(myDurationType, mySDate, myEDate);
  			 myItemLocs.ListScroller(6, myReport.getReportPageLocs("createdVouchersList"), "");
  			 Thread.sleep(1000);
  			 wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))).click(); 
  		  }catch(Exception smryScroll) {
  			  pagelogger.info("Pending Vouchers not found...");
  		  }
  		   
  		  // fin year selector ~
		  Thread.sleep(1000);
	      changeFinYearDuration(myDurationType, mySDate, myEDate);
	   
  		  int hitBackCount = 0;
  		  if(group.equalsIgnoreCase("vouchers")) {
  			  int i = 2;
  			  while(i-- > 0) {
  				  Thread.sleep(1000);
  				  WebElement tarSection = null;
  				  try {
  					  tarSection = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyVocSection)); 
  				  }catch(Exception e) {
  					   System.out.println("Vouchers Section is not available.."); return;
  					   
  				  }  
  				  if(tarSection!=null) break;
  				  else verticalSwipe(0.8f, 0.2f);
  			  }
  			  myItemLocs.ListScroller(7, myPtySmVocList, type);
  			  Thread.sleep(1000);
  			  if(typeOption.equalsIgnoreCase("total")) {
  				  wbd.until(ExpectedConditions.presenceOfElementLocated(myGroupTotalWise)).click(); 
  			  }else{
  				  try {
  					  List<WebElement> avlMonths = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myGroupMonthWiseList));
      				  avlMonths.stream().filter(month -> month.getAttribute("content-desc").toLowerCase().contains(typeOption.toLowerCase())).collect(Collectors.toList()).get(0).click();
  				  }catch(Exception avlMonth) {
  					  pagelogger.info("Either Month section / No matching Month found: "+typeOption);
  				  }
  			  }
  			  hitBackCount = 1;
  		  }
  		  else if(group.equalsIgnoreCase("items")){
  			  int i = 2;
  			  while(i-- > 0) {
  				  Thread.sleep(1000);
  				  WebElement tarSection = null;
  				  try {
  					  tarSection = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyItmSection)); 
  				  }catch(Exception e) {
  					   System.out.println("Items Section is not available.."); return;
  				  }  
  				  if(tarSection!=null) break;
  				  else verticalSwipe(0.8f, 0.2f);
  			  }
  			  myItemLocs.ListScroller(7, myPtySmItmList, type);
  			  Thread.sleep(1000);
  	
  			  // fin year selector ~
  			  Thread.sleep(1000);
  		      changeFinYearDuration(myDurationType, mySDate, myEDate);
  		      Thread.sleep(1000);
			  // reading ~
			  List<String> all_Items = myItemLocs.ListScroller(11, myPtyItmSecList, "");
			  Thread.sleep(1000);  
			  if(all_Items.size() > 0 && all_Items!=null) {
				 System.out.println("<< ITEMS FOUND ARE >>"); all_Items.stream().forEach(System.out :: println);
			  }
			  else { 
				  System.out.println("0 items found... when clicked: "+group +" >"+type); 
				  wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyItmSecBack)).click(); return;
			  }
		      // resetting list by swiping up ~
			  verticalSwipe(0.2f, 0.8f);
			  Thread.sleep(1500);
				  
			  // selecting item ~
			  myItemLocs.ListScroller(11, myPtyItmSecList, typeOption);
			  hitBackCount = 2;
  		  }
  		  // fin year selector ~
		  Thread.sleep(1000);
		  changeFinYearDuration(myDurationType, mySDate, myEDate);
		  Thread.sleep(1000);
  		  String SELECTED_PARTY = wbd.until(ExpectedConditions.presenceOfElementLocated(myPtySelected)).getAttribute("content-desc");
	      List<String> entryList = myItemLocs.ListScroller(9, myItemLocs.itemHoldersList, "");
	      if(entryList.size() > 0) entryList.stream().forEach(System.out :: println);
		  else System.out.println("No Entry found inside --> "+SELECTED_PARTY);
			  
		  // hit back ~
		  while(hitBackCount-- > 0) {
		     Thread.sleep(1500);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(myPtyItmSecBack)).click(); 
		  }
			 
  	  }catch(Exception e) {
  		  pagelogger.info("Error happened in changeDurationInSummaryScroll..."+ e);
  	  }
    }

	
	public void selectRandomPartyAndChangeItsFinYear(String myParty, String myHeader, String mySection, String myDurationType, String mySDate, String myEDate, String group, String type, String typeOption) {
		myItemLocs = new ItemsLocator(driver);
		try {
     		 clickWebElement(partiesOption);
     		 // switch headers ~
     		 Thread.sleep(1500);
    		 switchPartyHeader(myHeader);
    		 Thread.sleep(1000);
    		 myItemLocs.ListScroller(7, ptyPartyList, myParty);
    		 lsnChanger(mySection);
    		 Thread.sleep(1000);
    		 if(mySection.toLowerCase().equals("ledger")){
    			 ledgerScroll(); 
    		 }
    		 else if(mySection.toLowerCase().equals("summary")){
    			 changeDurationInSummaryScroll(group, type, typeOption, myDurationType, mySDate, myEDate);
    		 }
    		 
    		 Thread.sleep(1000);
 	    	 WebElement finYrPrev = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyLedger));
             WebElement finYrNxt = wbd.until(ExpectedConditions.presenceOfElementLocated(ptyNotes));
        	
             swipeUsingW3C(finYrPrev.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
        				  finYrNxt.getLocation().getX(), finYrPrev.getLocation().getY()-100, 
        				  500);
    		 Thread.sleep(1000);
             wbd.until(ExpectedConditions.presenceOfElementLocated(ptyBackButton)).click();
           
	    }catch(Exception e) {
		   pagelogger.info("Error happened in selectRandomPartyAndChangeItsFinYear..."+ e);
	    }
	}
	
}

