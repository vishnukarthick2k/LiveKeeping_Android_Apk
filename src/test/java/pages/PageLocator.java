package pages;

import java.time.Duration;
import java.time.Month;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.PointerInput.Origin;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import io.appium.java_client.AppiumDriver;
import utilities.ExcelUtils;  

public class PageLocator {
	 //properties ~
     protected static AppiumDriver driver;
     protected static Actions my_action;
     protected static Logger pagelogger;
     protected static WebDriverWait wbd; 
     protected static WebDriverWait lgDW;
     protected static SoftAssert sa_Validator;
     protected static String xlSheetPath = ".\\ITEMS_DATA.xlsx";
     protected static String vocDataPath = ".\\voucherData.xlsx";
     protected static ReportsLocator myReport;
     protected static ItemsLocator myItemLocs;
     
     //Constructor ~
     public PageLocator(AppiumDriver driver) {
    	PageLocator.driver = driver; 
    	pagelogger = LogManager.getLogger(this.getClass());
    	PageFactory.initElements(driver, this);
    	my_action = new Actions(driver);
    	sa_Validator = new SoftAssert();
    	// kinds of delayTimers ~
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0)); // 5,3 
    	lgDW = new WebDriverWait(driver, Duration.ofSeconds(3));
    	wbd = new WebDriverWait(driver, Duration.ofSeconds(10)); // 10
     } 
     
	 //Locators ~
     private By appRefreshBtn = By.xpath("//android.widget.Button[@content-desc='Refresh']");
     private By swipeImgs_odd = By.xpath("(//android.view.View[@content-desc='Login or Sign up']//android.view.View/android.widget.ImageView)[3]");
     private By swipeImgs_even = By.xpath("(//android.view.View[@content-desc='Login or Sign up']//android.view.View/android.widget.ImageView)[2]");
     
     @FindBy(xpath = "//android.view.View[@content-desc='+91']")
	 private WebElement indiCode;
     
     @FindBy(xpath = "//android.widget.EditText/following-sibling :: android.view.View[@content-desc]")
	 private WebElement countryCodeButton;
     
     @FindBy(xpath = "//android.view.View[@content-desc='Select your country']/following-sibling :: android.widget.EditText")
	 private WebElement countryInput;
     
	 private By countries = By.xpath("//android.widget.ImageView[@content-desc]");
     
     @FindBy(xpath = "//android.view.View[@content-desc='Select your country']/following-sibling :: android.view.View[1]")
	 private WebElement countryButtonClose;
     
	 @FindBy(xpath = "//android.widget.EditText")
	 private WebElement phInput;
	    
	 @FindBy(xpath = "//android.view.View[@content-desc='Login or Sign up']/following-sibling :: android.view.View[2]")  ////android.view.View[@content-desc='Login or Sign up']/android.view.View[4]
	 private WebElement LoginButton;
	    
	 @FindBy(xpath = "//android.view.View[@content-desc='Verify OTP']")
	 private WebElement verifyOTP;
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='+91 9999999999']")
	 private WebElement phNumber;
	 
	 private By editIcon = By.xpath("//android.view.View[@content-desc='Edit']");
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='Not received?']")
	 private WebElement otpNotReceived;
	 
	 @FindBy(xpath = "//android.widget.EditText")
	 private WebElement enterEmailAddress;
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='Back to Login']/android.view.View[3]")
	 private WebElement emailButton;
	 
	 @FindBy(xpath = "//android.view.View[contains(@content-desc,'Please enter a valid email address')]")
	 private WebElement vaildEmailWarn;
	 
	 // backToLogin, create Voucher Button
	 @FindBy(xpath = "//android.widget.Button")
	 private WebElement widgetButton;
	 
	 @FindBy(xpath = ".//android.widget.Button[contains(@content-desc,'Create Entries')]")
	 private WebElement createEntries;
	 
	 @FindBy(xpath = "//android.view.View[contains(@content-desc,'Resend OTP')]")
	 private WebElement resendOtpTiming;
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='Resend OTP']")
	 private WebElement resendOtp; 
	
	 private By selectCompanyHeader = By.xpath("//android.view.View[@content-desc='Select Company']");
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='Select Company']//following-sibling :: android.view.View")
	 private WebElement searchIcon;
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='My Companies']//android.view.View[@content-desc]")
	 private List<WebElement> myCompaniesList;
	 // use this when search company and get sorted com list
	 private By comList = By.xpath("//android.view.View[@content-desc='My Companies']//android.view.View[@content-desc]");
	 

	 @FindBy(xpath = "//android.view.View[@content-desc='My Companies']//android.view.View[@content-desc]/android.view.View")
	 private List<WebElement> companyDots;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.FrameLayout//android.view.View)[4]//android.widget.Button")
	 private List<WebElement> dotSection;
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='Shared Companies']//android.view.View[@content-desc]")
	 private List<WebElement> sharedCompaniesList;
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='Shared Companies']//android.view.View[@content-desc]/android.view.View")
	 private List<WebElement> sharedCompaniesInfos;
	 
	 // Company info locs ~
	 @FindBy(xpath = "//android.widget.FrameLayout//android.view.View[contains(@content-desc,'Company Information')]/following-sibling :: android.widget.Button")
	 private List<WebElement> comInfoCloseButton;
	 
	 @FindBy(xpath = "//android.widget.FrameLayout//android.view.View[@content-desc]")
	 private List<WebElement> comInfoDetails;
	 
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='New Companies']//android.widget.Button[@content-desc]")
	 private List<WebElement> newCompaniesList;
	 
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.FrameLayout//android.view.View)[6]//android.widget.Button")
	 private WebElement searchBackButton;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.FrameLayout//android.view.View)[6]//android.widget.EditText")
	 private WebElement searchBox;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.FrameLayout//android.view.View)[6]/android.widget.EditText/android.view.View")
	 private WebElement searchBarClose;
	 
	 @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'More')]")
	 protected WebElement moreOption;
	 
	 @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Home')]")
	 protected WebElement homeOption;
	 
	 @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Parties')]")
	 protected WebElement partiesOption;
	 
	 @FindBy(xpath = "(//android.widget.ImageView[contains(@content-desc,'Items')])[2]")
	 protected WebElement itemsOption;
	 
	 @FindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'Reports')]")
	 protected WebElement reportsOption;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout//android.view.View)[6]//android.view.View[@content-desc]")
	 private WebElement profileName;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout//android.view.View)[6]//android.view.View[2]")
	 private WebElement profileIcon;
	 
	 @FindBy(xpath = "//android.view.View[@content-desc='Logout']")
	 private WebElement logOutButton;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']//android.view.View)[5]//android.view.View[contains(@content-desc,'logout?')]")
	 private WebElement logOutDialogContent;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']//android.view.View)[5]//android.view.View[@content-desc='Yes']")
	 private WebElement logOutYes;
	 
	 @FindBy(xpath = "(//android.widget.FrameLayout[@resource-id='android:id/content']//android.view.View)[5]//android.view.View[@content-desc='No']")
	 private WebElement logOutNo;
     
	 @FindBy(xpath = "//android.widget.ScrollView/android.view.View[2]//android.view.View/android.widget.ImageView[@content-desc]")
	 private List<WebElement>displayedVoucherList;
	 private By createVoucherList = By.xpath("//android.view.View[contains(@content-desc, 'Create Transaction')]//following-sibling ::*//android.widget.ImageView[@content-desc]");
	 
	 @FindBy(xpath = "//android.widget.FrameLayout//android.view.View[@content-desc='Create Transaction']/following-sibling :: android.widget.Button")
	 private WebElement createTransactionCloseButton;
	 
	 @FindBy(xpath = "//android.view.View[contains(@content-desc,'HOW TO SETUP')]")
	 private WebElement howToSetup;
	 
	 @FindBy(xpath = "//android.view.View[contains(@content-desc, 'Whoops, Your session')]")
	 private WebElement sessionExpiredMsg; 
	 private By loginAfterSessionExp = By.xpath("//android.widget.Button[@content-desc='Login']");
	 
	 
	 private By ViewTallyData = By.xpath("//android.widget.Button[@content-desc='View Tally Data']");
	 
	 protected By financialYear = By.xpath("//android.widget.ScrollView/android.widget.ImageView[@content-desc]");
	 private By prevfinancialYear = By.xpath("//android.widget.ScrollView/android.widget.ImageView[@content-desc]//android.view.View[1]");
	 private By nextfinancialYear = By.xpath("//android.widget.ScrollView/android.widget.ImageView[@content-desc]//android.view.View[2]");
	 private By callSupport = By.xpath("//android.view.View[@content-desc='Call Support']");
	 private By okayGotit = By.xpath("//android.view.View[@content-desc='Okay, Got It']");
	 private By comNotSyncedClose = By.xpath("//android.view.View[contains(@content-desc,'Company not synced in')]//following-sibling::android.view.View[1]");
	 
	 // voucher type, party name, ledger name, items, select reference Type~
	 private By voucherTypeInput = By.xpath("(//android.view.View[contains(@content-desc,'Create')])[1]//following :: android.widget.EditText[1]");
	 private By voucherTypeList = By.xpath("(//android.view.View[contains(@content-desc,'Create')])[1]//following :: android.widget.EditText[1]//following :: android.view.View[@content-desc]");
	 private By partyNameInput = By.xpath("(//android.view.View[contains(@content-desc,'Create')])[1]//following :: android.widget.EditText[2]");
	 private By partyList = By.xpath("(//android.view.View[contains(@content-desc,'Create')])[1]//following :: android.widget.EditText[2]//following :: android.view.View[@content-desc]");
	 private By ledgerNameInput = By.xpath("(//android.view.View[contains(@content-desc,'Create')])[1]//following :: android.widget.EditText[3]");
	 private By ledgerList = By.xpath("(//android.view.View[contains(@content-desc,'Create')])[1]//following :: android.widget.EditText[3]//following :: android.view.View[@content-desc]");
	 private By items = By.xpath("//android.widget.Button[contains(@content-desc,'ITEMS')]");
	 private By itemAdder = By.xpath("(//android.view.View[@content-desc='ADD'])[1]");
	 private By addItem = By.xpath("//android.widget.Button[@content-desc='ADD']"); // add it to section
	 private By searchItems = By.xpath("(//android.view.View[contains(@content-desc,'Total Amount')]//android.widget.EditText)[1]");
	 private By itemsList = By.xpath("//android.view.View[contains(@content-desc,'Total Amount')]//android.view.View[@content-desc]/android.view.View[@content-desc]//parent::android.view.View[1]");
	 private By itemsQtyAmt = By.xpath("//android.view.View[contains(@content-desc, 'Total Qty:' )]");
	 
	 // select refer type ~
	 private By selectRefType = By.xpath("//android.view.View[@content-desc='Select Reference Type']");
	 private By onAccount = By.xpath("//android.widget.Button[@content-desc='On Account']");
	 private By newRef = By.xpath("//android.widget.Button[@content-desc='New Reference']");
	 private By billNumber = By.xpath("(//android.view.View[@content-desc='Select Reference Type']//following :: android.widget.EditText)[2]");
	 private By dueDate = By.xpath("(//android.view.View[@content-desc='Select Reference Type']//following :: android.widget.EditText)[3]");
	 
	 // voucher edit and voc info when creation ~ 
	 private By currentVoucherType = By.xpath("//android.view.View[contains(@content-desc,'Create')]"); // get voc type extractin text
	 // party name / voucher name 
	 private By currentPartyName = By.xpath("(//android.view.View[contains(@content-desc,'Create')])[1]//following :: android.widget.EditText[@text][2]");
	 private By currentVoucherNo = By.xpath("//android.view.View[contains(@content-desc,'Create')]//following :: android.view.View[@content-desc][1]");
	 private By currentVoucherDate = By.xpath("//android.view.View[contains(@content-desc,'Create')]//following :: android.view.View[@content-desc][2]");
	 private By voucherEditPencilIcon = By.xpath("//android.view.View[contains(@content-desc,'Create')]//following :: android.widget.ImageView[1]");
	 private By voucherDetailsClose = By.xpath("//android.view.View[@content-desc='Voucher Details']//following-sibling :: android.view.View[1]");
	 private By voucherDateInput = By.xpath("//android.view.View[@content-desc='Voucher Details']//following :: android.view.View[contains(@content-desc,'Date')]");
	 private By voucherSelectPriceLevelInput = By.xpath("//android.view.View[@content-desc='Select Price Level']");
	 private By voucherSelectPriceLevelList = By.xpath("//android.view.View[@content-desc='Select Price Level']//following-sibling ::*//android.view.View/android.view.View[@content-desc]");
	 private By voucherSelectNotApplicable = By.xpath("//android.view.View[@content-desc='Not Applicable']");
	 private By voucherSelectConsumer = By.xpath("//android.view.View[@content-desc='Consumer']");
	 private By voucherSelectWholeSales = By.xpath("//android.view.View[@content-desc='Wholesales']");
	 private By voucherDetailsRefNo = By.xpath("//android.view.View[@content-desc='Voucher Details']//following :: android.widget.EditText[3]");
	 private By voucherDetailsRefDate = By.xpath("//android.view.View[@content-desc='Voucher Details']//following :: android.widget.EditText[4]");
	 private By voucherGrossAmt = By.xpath("//android.view.View[@content-desc='Gross Total']//following-sibling :: android.view.View[@content-desc][1]");
	 private By voucherGrossAmtInfo = By.xpath("//android.view.View[@content-desc='Gross Total']//following-sibling :: android.view.View[1]");
	 private By vocGrossInfoSummaryClose = By.xpath("//android.view.View[@content-desc='Summary']//following-sibling :: android.view.View[1]");
	 private By vocGrossInfoSubTotal = By.xpath("//android.view.View[@content-desc='Sub Total']//following-sibling :: android.view.View[1]");
	 private By vocGrossInfoTotalAmt = By.xpath("//android.view.View[@content-desc='Total Amount']//following-sibling :: android.view.View[1]");
	 private By voucherDetailsSave = By.xpath("//android.view.View[contains(@content-desc, 'Voucher Details')]//following-sibling :: android.widget.Button[@content-desc='SAVE']");
	
	 // gstAndOtherLedgers locs ~
	 private By gstAndOtherLedgers = By.xpath("//android.view.View[@content-desc='GST and Other Ledgers']");
	 private By selectDutiesandTaxesClose = By.xpath("//android.view.View[@content-desc=\"Select Duties & Taxes and Other Ledgers\"]//following-sibling :: android.widget.Button");
	 private By searchDutiesandLedgers = By.xpath("//android.view.View[@content-desc='Select Duties & Taxes and Other Ledgers']//following :: android.widget.EditText");
	 private By searchDutiesList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");
	 private By selectedGstList = By.xpath("//android.view.View[@content-desc='GST and Other Ledgers']/following :: android.view.View[2]/android.view.View/android.view.View");
	 private By gstCr = By.xpath(".//android.widget.Button[@content-desc='Cr']");
	 private By gstDr = By.xpath(".//android.widget.Button[@content-desc='Dr']");
	 
	 // Bill Wise Details ~ 
	 private By billWiseDetails = By.xpath("//android.view.View[contains(@content-desc, 'BILL WISE DETAILS')]"); // ADD / EDIT
	 private By billWiseDetailsClose = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//preceding-sibling :: android.view.View[1]");
	 private By addBillSelectType = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.EditText[@text='Select Type']");
	 // Advance, Agst Ref, On Account, New Ref
	 private By addBillsOptions = By.xpath("//android.view.View//android.widget.Button[@content-desc]");
	 private By billType = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.EditText[@text][1]");
	 private By billDueDt = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.EditText[@text][2]");
	 private By billName = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.EditText[@text][3]");
	 private By billAmt = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.EditText[@text][4]");
	 private By billAmtType = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.EditText[@text][4]//android.view.View[@content-desc]");
	 private By onAccBillType = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.EditText[@text][2]//android.view.View[@content-desc]");
	 private By creditAmt = By.xpath("//android.widget.Button[@content-desc='Cr']");
	 private By debitAmt = By.xpath("//android.widget.Button[@content-desc='Dr']");
	 private By addBillsTrash = By.xpath("//android.view.View[@content-desc='Add Bill Wise Details']//following :: android.widget.ImageView[1]");
	 
	 // more locs ~     
	 private By more = By.xpath("//android.view.View[@content-desc='MORE']");
	 private By consigneeDetails = By.xpath("//android.view.View[@content-desc=\"Consignee's Details\"]//following-sibling :: android.view.View[@content-desc][1]");
	 private By consigneeDetailsClose = By.xpath("//android.view.View[@content-desc='Consignee Details']//following-sibling :: android.view.View[1]");
	 private By consigneeInput = By.xpath("//android.view.View[@content-desc='Consignee Details']//following :: android.widget.EditText[@text][1]");
	 private By consigneeList = By.xpath("//android.view.View[4]//android.view.View[@content-desc]");
	 private By consigneeAddress = By.xpath("//android.view.View[@content-desc='Consignee Details']//following :: android.widget.EditText[2]");
	 private By consigneeCountry = By.xpath("//android.view.View[@content-desc='Consignee Details']//following :: android.widget.EditText[@text][3]");
	 private By consigneeSelectCtyClose = By.xpath("//android.view.View[@content-desc='Select Country']//..");
	 private By consigneeCtyInput = By.xpath(".//android.view.View[@content-desc='Select Country']//following :: android.widget.EditText");
	 private By consigneeCtyList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");
	 private By consigneeState = By.xpath("//android.view.View[@content-desc='State']//following-sibling ::android.widget.EditText[@text]");	
	 private By consigneeSelectStClose = By.xpath("//android.view.View[@content-desc='Select State']//..");
	 private By consigneeStInput = By.xpath("//android.view.View[@content-desc='Select State']//following-sibling :: android.widget.EditText");
	 private By consigneeStList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");	
	 private By consigneePostal = By.xpath("(//android.view.View/android.widget.EditText)[5]");
	 private By consigneeGstUin = By.xpath("(//android.view.View/android.widget.EditText)[6]");
	 private By consigneeSave = By.xpath("//android.widget.Button[@content-desc='SAVE']");
	  
	 private By buyersDetails = By.xpath("//android.view.View[@content-desc=\"Buyer's Details\"]//following-sibling ::android.view.View[@content-desc]");
	 private By buyersDetailsClose = By.xpath("//android.view.View[@content-desc=\"Buyer's Details\"]//following-sibling :: android.view.View[1]");
	 private By buyerInput = By.xpath("//android.view.View[@content-desc=\"Buyer's Details\"]//following::android.widget.EditText[@text][1]");
	 private By buyerList = By.xpath("//android.view.View[4]//android.view.View[@content-desc]");
	 private By buyerAddress = By.xpath("//android.view.View[@content-desc=\"Buyer's Details\"]//following::android.widget.EditText[@text][2]");
	 private By buyerCountry = By.xpath("//android.view.View[@content-desc=\"Buyer's Details\"]//following :: android.widget.EditText[@text][3]");
	 private By buyerSelectCtyClose = By.xpath("//android.view.View[@content-desc='Select Country']//parent :: android.view.View[1]");
	 private By buyerCtyInput = By.xpath("//android.view.View[@content-desc='Select Country']//following :: android.widget.EditText");
	 private By buyerCtyList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");
	 private By buyerState = By.xpath("//android.view.View[@content-desc=\"Buyer's Details\"]//following :: android.widget.EditText[@text][4]");
	 private By buyerSelectStClose = By.xpath("//android.view.View[@content-desc='Select State']//parent :: android.view.View[1]");
	 private By buyerStInput = By.xpath("//android.view.View[@content-desc='Select State']//following-sibling :: android.widget.EditText");
	 private By buyerStList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");
	 private By buyerPostal = By.xpath("(//android.view.View/android.widget.EditText)[5]");
	 private By buyerPlaceOfSupply = By.xpath("(//android.view.View/android.widget.EditText)[6]");
	 private By buyerPlaceOfSupplyInput = By.xpath("//android.view.View[@content-desc='Select State']//following-sibling :: android.widget.EditText");
	 private By buyerPlaceOfSupplyList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");	
	 
	 //Supplier's Details ~ 
	 private By supplierDetails = By.xpath("//android.view.View[@content-desc=\"Supplier's Details\"]//following-sibling ::android.view.View[@content-desc][1]");
	 private By supplierDetailsClose = By.xpath("//android.view.View[@content-desc=\"Supplier's Details\"]//following-sibling :: android.view.View[1]");
	 private By supplierBuyerInput = By.xpath("//android.view.View[@content-desc=\"Supplier's Details\"]//following :: android.widget.EditText[1]");
	 private By supplierAddress = By.xpath("//android.view.View[@content-desc=\"Supplier's Details\"]//following :: android.widget.EditText[2]");
	 private By supplierCountry = By.xpath("//android.view.View[@content-desc=\"Supplier's Details\"]//following :: android.widget.EditText[3]");
	 private By supplierState = By.xpath("//android.view.View[@content-desc=\"Supplier's Details\"]//following :: android.widget.EditText[4]");
	 
	 
	 private By buyerGstRegType = By.xpath("(//android.view.View/android.widget.EditText)[7]");	 
	 private By buyerGstRegList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");
	 private By buyerGstUin = By.xpath("(//android.view.View/android.widget.EditText)[8]");
	 private By buyerSave = By.xpath("//android.widget.Button[@content-desc='SAVE']");
	 
	 private By dispatchDetails = By.xpath("//android.view.View[@content-desc='Dispatch Details']");
	 private By dispatchDetailsClose = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following-sibling ::android.view.View[1]");
	 private By dispatchDetailsTrashButton = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following-sibling :: android.widget.ImageView");
	 private By dispatchDeliveryNoteDate = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following :: android.widget.EditText[1]");
	 private By dispatchDeliveryNote = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following :: android.widget.EditText[2]");
	 private By dispatchDocNo = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following :: android.widget.EditText[3]");
	 private By dispatchThrough = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following :: android.widget.EditText[4]");
	 private By dispatchDestination = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following :: android.widget.EditText[5]");
	 private By dispathBillofLading = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following :: android.widget.EditText[6]");
	 private By dispatchVehicleNo = By.xpath("//android.view.View[@content-desc='Dispatch Details']//following :: android.widget.EditText[7]");
	 private By dispatchSave = By.xpath("//android.widget.Button[@content-desc='SAVE']");
	 
	 private By orderDetails = By.xpath("//android.view.View[@content-desc='Order Details']");
	 private By orderDetailsClose = By.xpath("//android.view.View[@content-desc='Order Details']//following-sibling :: android.view.View[1]");
	 private By orderDetailsOrderDate = By.xpath("//android.view.View[@content-desc='Order Details']//following-sibling :: android.view.View[2]");
	 private By orderDetailsOrderNo = By.xpath("//android.view.View[@content-desc='Order Details']//following :: android.widget.EditText[@text][2]");
	 private By orderDetailsMTOP = By.xpath("//android.view.View[@content-desc='Order Details']//following :: android.widget.EditText[@text][3]");
	 private By orderDetailsOtherRef = By.xpath("//android.view.View[@content-desc='Order Details']//following :: android.widget.EditText[@text][4]");
	 private By orderDetailsTOD = By.xpath("//android.view.View[@content-desc='Order Details']//following :: android.widget.EditText[@text][5]");
	 private By orderDetailsSave = By.xpath("//android.widget.Button[@content-desc='SAVE']");
	 
	 private By ewayBillDetails = By.xpath("//android.view.View[@content-desc='e-Way Bill Details']");
	 private By ewayBillDetailsClose = By.xpath("//android.view.View[@content-desc='e-Way Bill Details']//following-sibling :: android.view.View[1]");
	 private By ewayBillOutwardRadio = By.xpath("//android.widget.RadioButton[@content-desc='Outward']");
	 private By ewayBillInwardRadio = By.xpath("//android.widget.RadioButton[@content-desc='Inward']");
	 private By ewayBillDate = By.xpath("//android.view.View[@content-desc='Bill Date']");
	 private By ewaySubSupplyType = By.xpath("(//android.view.View[@content-desc='Bill Date']//following :: android.widget.EditText)[2]");
	 private By ewaySubSupplyTypeList = By.xpath("//android.widget.ScrollView/android.widget.Button[@content-desc]");
	 private By ewayBillDocType = By.xpath("(//android.view.View[@content-desc='Bill Date']//following :: android.widget.EditText)[3]");
	 private By ewayBillDocTypeList = By.xpath("//android.view.View/android.widget.Button[@content-desc]");
	 private By ewayBillNo = By.xpath("(//android.view.View[@content-desc='Bill Date']//following :: android.widget.EditText)[4]");
	 private By ewayBillSave = By.xpath("//android.widget.Button[@content-desc='SAVE']");
	 
	 private By narration = By.xpath("//android.view.View[@content-desc='Narration']");
	 private By narrationInput = By.xpath("//android.view.View[@content-desc='MORE']//following :: android.widget.EditText[1]");
	 private By narrationClose = By.xpath("//android.view.View[@content-desc='MORE']//following :: android.widget.Button[1]");
	
	 // item update window locs ~
	 private By addedItemList = By.xpath("//android.view.View[@content-desc='ITEMS']//following-sibling ::*//android.view.View/android.view.View[@content-desc]");
	 private By addedItemName = By.xpath("(//android.view.View[@content-desc])[1]");
	 private By addedItemCloseButton = By.xpath("(//android.view.View[@content-desc])[1]//following-sibling :: android.view.View[1]");
	 private By addedItemRate = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[1]");
	 private By addedItemQty = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[2]");
	 private By addedItemUnit = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[3]"); // disabled bydefault
	 private By addedItemDisc = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[4]");
	 private By addedItemTaxCheckBox = By.xpath("//android.view.View[@content-desc='Tax Inclusive']//preceding-sibling ::android.widget.CheckBox");
	 private By addedItemTax = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[5]");
	 private By addedItemAmount = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[6]");
	 // item update > godown locs ~
	 private By addedItemGodown = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[7]");
	 private By godownClose = By.xpath("//android.view.View[@content-desc='Select Godown']/android.widget.Button");
	 private By godownSearchInput = By.xpath("//android.widget.EditText");
	 private By godownList = By.xpath("//android.widget.EditText//following :: android.widget.Button[@content-desc]");
	 // item update > Hsn ~
	 private By addedItemHsn = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[8]");
	 private By hsnClose = By.xpath("//android.view.View[@content-desc='Select HSN Code']//following-sibling :: android.widget.Button");
	 private By hsnSearchInput = By.xpath("//android.widget.EditText");
	 private By hsnList = By.xpath("//android.widget.EditText//following :: android.widget.Button[@content-desc]");
	 
	 private By addedItemDescrip = By.xpath("((//android.view.View[@content-desc])[1]//following-sibling ::*//android.widget.EditText)[9]");
	 private By updateButton = By.xpath("//android.widget.Button[contains(@content-desc,'UPDATE')]");
	 
	 private By multiButton = By.xpath("//android.widget.ImageView"); // used for edit, delete of item
	 
	 // back_entry back buttons ~
	 private By createQuotationBack = By.xpath("//android.view.View[@content-desc='Create Quotation']//preceding-sibling :: android.widget.Button");
	 private By createSalesBack = By.xpath("//android.view.View[@content-desc='Create Sales']//preceding-sibling :: android.widget.Button");
	 private By createReceiptBack = By.xpath("//android.view.View[@content-desc='Create Receipt']//preceding-sibling :: android.widget.Button");
	 private By createPaymentBack = By.xpath("//android.view.View[@content-desc='Create Payment']//preceding-sibling :: android.widget.Button");
	 private By createSalesOrderBack = By.xpath("//android.view.View[@content-desc='Create Sales Order']//preceding-sibling :: android.widget.Button");
	 private By createDeliveryNoteBack = By.xpath("//android.view.View[@content-desc='Create Delivery Note']//preceding-sibling :: android.widget.Button");
	 private By createPurchaseBack = By.xpath("//android.view.View[@content-desc='Create Purchase']//preceding-sibling :: android.widget.Button");
	 private By createJournalBack = By.xpath("//android.view.View[@content-desc='Create Journal']//preceding-sibling :: android.widget.Button");
	 private By createContraBack = By.xpath("//android.view.View[@content-desc='Create Contra']//preceding-sibling :: android.widget.Button");
	 private By createPurchaseOrderBack = By.xpath("//android.view.View[@content-desc='Create Purchase Order']//preceding-sibling :: android.widget.Button");
	 private By createCreditNoteBack = By.xpath("//android.view.View[@content-desc='Create Credit Note']//preceding-sibling :: android.widget.Button");
	 private By createDebitNoteBack = By.xpath("//android.view.View[@content-desc='Create Debit Note']//preceding-sibling :: android.widget.Button");
	 private By createReceiptNoteBack = By.xpath("//android.view.View[@content-desc='Create Receipt Note']//preceding-sibling :: android.widget.Button");
	 private By createPartyBack = By.xpath("//android.view.View[@content-desc='Create Party']//preceding-sibling :: android.widget.Button");
	 private By createStockItemBack = By.xpath("//android.view.View[@content-desc='Create Item']//preceding-sibling :: android.widget.Button");

	 //Voucher Create Button ~
	 private By saveAndCreateVoucher = By.xpath("//android.widget.Button[@content-desc='SAVE']");
	 
	 //Calender ~
	 private By calCancel = By.xpath("//android.widget.Button[@content-desc='CANCEL']");
	 private By calOk = By.xpath("//android.widget.Button[@content-desc='OK']");
	 private By calPrev = By.xpath("//android.widget.Button[contains(@content-desc, 'Select year')]//following :: android.widget.Button[1]");
	 private By calNext = By.xpath("//android.widget.Button[contains(@content-desc, 'Select year')]//following :: android.widget.Button[2]");
	 private By calMonthYear = By.xpath("//android.widget.Button[contains(@content-desc, 'Select year')]");
	 private By calDates = By.xpath("(//android.view.View/android.widget.Button)[3]//following :: android.view.View/android.widget.Button[@content-desc]");
	 
	 // pdf page locs after voucher creation ~ 
	 private By voucherPdfNoAfterCreation = By.xpath("//android.view.View[contains(@content-desc, '#')]");
	 private By voucherPdfViewBack = By.xpath("//android.view.View[contains(@content-desc, '#')]//preceding :: android.widget.Button");
	 private By voucherPdfEditButton = By.xpath("//android.view.View[contains(@content-desc, '#')]//following-sibling :: android.widget.ImageView");		
	 private By voucherPdf3DotButton = By.xpath("//android.view.View[contains(@content-desc, '#')]//following :: android.widget.Button");
	 private By voucherPdfContent = By.xpath("//android.view.View[contains(@content-desc, '#')]//following :: android.view.View[@content-desc]");
	 private By voucherPdfMaxButton = By.xpath("//android.view.View[contains(@content-desc, '#')]//following :: android.view.View[@content-desc]//following-sibling :: android.widget.ImageView[1]");
	 private By voucherSharePdfButton = By.xpath("//android.widget.ImageView[@content-desc='Share PDF']");
	 private By voucherPrintPdfButton = By.xpath("//android.widget.ImageView[@content-desc='Print']");
	 
	 // update voucher page ~
	 private By updateVoucherBack = By.xpath("(//android.view.View[contains(@content-desc,'Update')]//preceding-sibling :: android.widget.Button)[1]");
	 private By updateVoucherSettingsButton = By.xpath("//android.view.View[contains(@content-desc ,'Update')]//following-sibling :: android.view.View");
	 private By updateVoucherPdfButton = By.xpath("//android.view.View[contains(@content-desc, 'Update')]//following-sibling :: android.widget.ImageView");
	 private By voucherNoInUpdateVoucher = By.xpath("//android.view.View[contains(@content-desc,'Update')]//following :: android.view.View[@content-desc][1]");
	 private By voucherDateInUpdateVoucher = By.xpath("//android.view.View[contains(@content-desc,'Update')]//following :: android.view.View[@content-desc][2]");
	 private By updateVoucherClosingBalAmt = By.xpath("//android.view.View[contains(@content-desc ,'Update')]//following :: android.view.View[@content-desc][4]");
	 private By deleteVoucher = By.xpath("//android.view.View[@content-desc = 'Delete Voucher']");
	 private By deleteVoucherMsg = By.xpath("//android.view.View[contains(@content-desc, 'Cancel this Voucher #')]");
	 private By deleteVoucherClose = By.xpath("//android.view.View[contains(@content-desc, 'Cancel this Voucher #')]//android.widget.ImageView");
	 private By deleteConfirmVoucher = By.xpath("//android.widget.Button[@content-desc='CONFIRM YES']");
	 private By deleteNotVoucher = By.xpath("//android.widget.Button[@content-desc='NO']");
	 
	 private By updateVocType = By.xpath("(//android.view.View[contains(@content-desc,'Update')])[1]");
	 private By updateVocTypeInput = By.xpath("//android.view.View[contains(@content-desc,'Update')]//following :: android.widget.EditText[@text][1]");
	 private By updateVocTypeList = By.xpath("//android.view.View[contains(@content-desc,'Update')]//following :: android.widget.EditText[@text][1]//following :: android.view.View[@content-desc]");
	 private By updateVocPartyInput = By.xpath("//android.view.View[contains(@content-desc ,'Update')]//following :: android.widget.EditText[@text][2]");
	 private By updateVocPartyList = By.xpath("//android.view.View[contains(@content-desc ,'Update')]//following :: android.widget.EditText[@text][2]//following :: android.view.View[@content-desc]");
	 private By updateVocLedgerInput = By.xpath("//android.view.View[contains(@content-desc ,'Update')]//following :: android.widget.EditText[@text][3]");
	 private By updateVocLedgerList = By.xpath("//android.view.View[contains(@content-desc ,'Update')]//following :: android.widget.EditText[@text][3]//following :: android.view.View/android.view.View[@content-desc]");
	 private By updatedVocNo = By.xpath("//android.view.View[contains(@content-desc, 'Update')]//following :: android.view.View[contains(@content-desc, '#')][1]");
	 private By updatedVocDate = By.xpath("//android.view.View[contains(@content-desc, 'Update')]//following :: android.view.View[contains(@content-desc, '#')]//following-sibling :: android.view.View[@content-desc][1]");
	
	 //                              <<<<====================      Receipt Locators     =====================>>>>
	 private By receiptAmtInput = By.xpath("//android.view.View[contains(@content-desc,'Create')]//following :: android.widget.EditText[@text][3]");
	 private By addPendingBills = By.xpath("//android.view.View[@content-desc='ADD PENDING BILLS']");
	 private By addPendingBillsClose = By.xpath("//android.view.View[@content-desc='Add Pending Bills']//following-sibling :: android.view.View[1]");
	 private By addPendingBillsAmt = By.xpath("//android.view.View[contains(@content-desc,'Pending Bills')]//following-sibling :: android.view.View[@text][2]");
	 private By addPendingBillsList = By.xpath("//android.view.View[@content-desc='Add Pending Bills']//following ::android.view.View[4]/android.view.View[@content-desc]");
	 private By addPendingBillsAgstRef = By.xpath(".//android.view.View[@content-desc='Agst Ref']");
	 private By addPendingBillsNewRef = By.xpath(".//android.view.View[@content-desc='New Ref']");
	 private By addPendingAmtInput = By.xpath(".//android.view.View/android.widget.EditText");
	 private By addPendingOnAcc = By.xpath("//android.view.View[@content-desc='On Account: ']/following-sibling :: android.view.View[@content-desc][1]");
	 private By addPendingTotalAmt = By.xpath("//android.view.View[@content-desc='On Account: ']/following-sibling :: android.view.View[@content-desc][3]");
	 private By addButton = By.xpath("//android.widget.Button[contains(@content-desc,'ADD')]");
	 private By pendingBillsEdit = By.xpath("//android.view.View[@content-desc='PENDING BILLS']//following-sibling :: android.view.View[@content-desc='EDIT']");
	 private By addedPendingBillsList = By.xpath("//android.view.View[@content-desc='PENDING BILLS']//following :: android.view.View[3]//android.widget.ImageView[@content-desc]");
	 private By updatePendingBillsClose = By.xpath("//android.view.View[@content-desc='Update Pending Bills']/following-sibling :: android.view.View[1]");
	 private By updatePendingBillsList = By.xpath("//android.view.View[@content-desc='Update Pending Bills']//following ::android.view.View[4]/android.view.View[@content-desc]");
	 
	 // Transaction type ~ 
	 private By cash = By.xpath("//android.view.View[@content-desc='Cash']");
	 private By chequeDD = By.xpath("//android.view.View[@content-desc='Cheque/DD']");
	 private By others = By.xpath("//android.view.View[@content-desc='Others']");
	 private By eFundTransfer = By.xpath("//android.view.View[@content-desc='e-Fund Transfer']");
	 private By receiptLedgerType = By.xpath("//android.widget.ImageView[@content-desc='Ledger Type']");
	 private By receiptSelectLedgerInput = By.xpath("//android.view.View[contains(@content-desc,'Select Ledger')]//following :: android.widget.EditText[1]");
	 private By receiptSelectLedgerList = By.xpath("//android.view.View[contains(@content-desc,'Select Ledger')]//following :: android.widget.EditText[1]//following :: android.view.View[@content-desc]");
	 private By receiptAddedLedgerType = By.xpath("//android.widget.ImageView[contains(@content-desc,'Ledger Type')]");
	 private By receiptBankDetailsAdd = By.xpath("//android.view.View[contains(@content-desc, 'Bank Details')]/android.view.View[@content-desc='ADD']");
	 private By receiptBankDetailsClose = By.xpath("//android.view.View[@content-desc='Bank Details']//following-sibling :: android.view.View[1]");
	 private By receiptBankDetailsCheckDate = By.xpath("//android.view.View[@content-desc='Bank Details']//following-sibling :: android.view.View[2]");
	 private By receiptSelectBank = By.xpath("//android.view.View[@content-desc='Bank Details']//following-sibling :: android.view.View[3]");
	 private By receiptBankListInput = By.xpath("//android.view.View[@content-desc='Bank List']//following-sibling :: android.widget.EditText");
	 private By receiptBankListInputClear = By.xpath("//android.view.View[@content-desc='Bank List']//following-sibling :: android.widget.EditText/android.view.View[1]");
	 private By receiptBankListAvlBanks = By.xpath("//android.view.View[@content-desc='Bank List']//following :: android.widget.ImageView[@content-desc]");
	 private By receiptBankDetailsInsNo = By.xpath("//android.view.View[@content-desc='Bank Details']//following-sibling :: android.view.View[4]/android.widget.EditText[1]");
	 private By receiptBankDetailsEdit = By.xpath("//android.view.View[contains(@content-desc, 'Bank Details')]//following-sibling :: android.view.View[@content-desc='EDIT']");
	 private By receiptAddedBankDetailsDelete = By.xpath("//android.view.View[@content-desc='EDIT']//following-sibling :: android.view.View[1]");
	 
	 private By selectLedgerMsg = By.xpath("//android.view.View[contains(@content-desc, 'Please select ledger')]");
	 private By saveButton = By.xpath("//android.widget.Button[@content-desc='SAVE']"); 
	 private By receiptNarration = By.xpath("//android.view.View[contains(@content-desc,'Transaction Type')]//android.widget.EditText[1]");
	 private By createVoucher = By.xpath("//android.widget.Button[@content-desc='CREATE VOUCHER']"); 
	 
	 // On Acc Balance popUp ~ 
	 private By receiptOnAccBal = By.xpath("//android.view.View[@content-desc='On Account Balance']");
	 private By receiptOnAccBalContent = By.xpath("//android.view.View[@content-desc='On Account Balance']//following-sibling :: android.view.View[@content-desc][1]");
	 private By onAccCancel = By.xpath("//android.widget.Button[@content-desc='Cancel']");
	 private By onAccCreate = By.xpath("//android.widget.Button[@content-desc='Create']");
	 private By onAccUpdate = By.xpath("//android.widget.Button[@content-desc='Update']");
	 
	 // update Receipt page ~ 
	 private By updateReceiptAmt = By.xpath("//android.view.View[contains(@content-desc,'Update')]//following :: android.widget.EditText[@text][3]");
	 private By updRepVoucherType = By.xpath("(//android.view.View[contains(@content-desc,'Update')]//following-sibling :: android.widget.EditText[@text])[1]");
	 private By updRepPartyName = By.xpath("(//android.view.View[contains(@content-desc,'Update')]//following :: *//android.view.View/android.widget.EditText[@text])[2]");
	 private By updRepPencilIcone = By.xpath("//android.view.View[contains(@content-desc, 'Update')]//following :: android.widget.ImageView[2]");
     
     // financial year timeline ~ 
	 private By finYearDuration = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]");
	 private By prevFinYearBtn = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//android.view.View[1]");
	 private By nxtFinYearBtn = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//android.view.View[2]");
	 private By selectDateClose = By.xpath("//android.view.View[@content-desc='Select Date']/android.widget.Button");
	 // today, this week, this month, current quarter, current fiscal year, all time, custom range ~
	 private By durationList = By.xpath("//android.view.View[@content-desc='Select Date']//following-sibling ::*//android.view.View/android.widget.Button[@content-desc]");
	 private By startDate = By.xpath("//android.view.View[@content-desc='Start Date']//android.widget.EditText[@text]");
	 private By endDate = By.xpath("//android.view.View[@content-desc='End Date']//android.widget.EditText[@text]");
	 private By confirmBtn = By.xpath("//android.view.View[contains(@content-desc,'Confirm')]");
	 
	 private By skipButton = By.xpath("//android.view.View[@content-desc='SKIP']");
	 
  //voucher back buttons  ~
  public By getVoucherBackButton(String buttonName) {
	 Map<String, By> backButtons = new HashMap<String, By>();
	  try {
		  backButtons.put("quotation",createQuotationBack);
		  backButtons.put("sales", createSalesBack);
		  backButtons.put("receipt", createReceiptBack);
		  backButtons.put("payment", createPaymentBack);
		  backButtons.put("sales order", createSalesOrderBack);
	      backButtons.put("delivery note", createDeliveryNoteBack);
		  backButtons.put("purchase", createPurchaseBack);
		  backButtons.put("journal", createJournalBack);
		  backButtons.put("contra", createContraBack);
		  backButtons.put("purchase order", createPurchaseOrderBack);
		  backButtons.put("credit note", createCreditNoteBack);
		  backButtons.put("debit note", createDebitNoteBack);
		  backButtons.put("receipt note", createReceiptNoteBack);
		  backButtons.put("party", createPartyBack);
		  backButtons.put("stock item", createStockItemBack);
          return backButtons.get(buttonName.toLowerCase());
	  }catch(Exception e) {
		  pagelogger.info("Error happened in getVoucherBackButton "+ e);
		  return null;
	  }
  }
	    
	 
	 
	 //Methods ~
	 public ArrayList<By> getBackEntryBackButtonLocs() {
		 try {
			 return new ArrayList<By>(List.of(createQuotationBack,createSalesBack,createReceiptBack,
										      createPaymentBack,createSalesOrderBack,createDeliveryNoteBack,
										      createPurchaseBack,createJournalBack,createContraBack,
										      createPurchaseOrderBack,createCreditNoteBack,createDebitNoteBack,
										      createReceiptNoteBack,createPartyBack,createStockItemBack
                                      ));
		 }catch(Exception e) {
			 e.printStackTrace();
			 return null;
		 }
	 }
	 /* createQuotationBack createSalesBack createReceiptBack createPaymentBack createSalesOrderBack createDeliveryNoteBack
	  * createPurchaseBack createJournalBack createContraBack createPurchaseOrderBack createPartyBack createStockItemBack
	 */
	 
	 public void clickWebElement(WebElement object) {
		 try {
			 object.click();
		 }catch(Exception e) {
			 pagelogger.info("Error happened in clickWebElement.."+ e);
		 }
	 }
	 public void clickBy(By object) {
		 try {
			 WebElement choice = wbd.until(ExpectedConditions.presenceOfElementLocated(object));
			 choice.click();
		 }catch(Exception e) {
			 pagelogger.info("Error happened in clickBy.."+ e);
		 }
	 }
	 public void enterPhoneNumber(String phone) {
	   try {
		   phInput.click();
		   phInput.sendKeys(phone);	
	   }catch(Exception e) {
		   e.printStackTrace();
	   }	  
	 }
	 
	 public void proceed() {
	    try {
	    	LoginButton.click();
	    }catch(Exception e){
	    	e.printStackTrace();
	    } 	  
	 }
	 
	 public boolean isRefreshShown() { //
		 try {
			 Thread.sleep(1000);
			 WebElement refreshElement = lgDW.until(ExpectedConditions.presenceOfElementLocated(appRefreshBtn));
			 refreshElement.click(); pagelogger.info("Refreshed the App.."); return true;
		 }catch(Exception e) {
			 pagelogger.info("Refresh Btn not shown...");
		     return false;
		 }
	 }
	 
	 public void editPhoneNo() {
		try {
			lgDW.until(ExpectedConditions.presenceOfElementLocated(editIcon)).click();
		}catch(Exception e){
		    pagelogger.info("Phone# edit is not shown...");
		} 	  
	 }
	 
	 public void enterOTP(String otp) {
		try {
			wbd.until(ExpectedConditions.textToBePresentInElement(phInput, "")); //phInput
		    my_action.sendKeys(phInput,otp).perform();	
			//if(verifyOTP.isEnabled())verifyOTP.click(); // use with try-catch  
		}catch(Exception e) {
			e.printStackTrace();
		} 
	 }
     
	 public void resend_otp() throws InterruptedException {
	   try {
		   while(true) {
				//String value = resendOTP.getAttribute("content-desc");
				//System.out.println(value);
				if(resendOtp.isEnabled()) {
					my_action.click(resendOtp).perform(); break;
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
    }
	public boolean isSelectCompanyShowed() { 
		WebElement myElemt =null;
		try {
			myElemt = lgDW.until(ExpectedConditions.presenceOfElementLocated(selectCompanyHeader));
			if(myElemt!=null) return true;
			else return false;
		}catch(Exception e) {
			pagelogger.info("Select Company header is not shown...");
			return false;
		}
		
	}
	public void loginInto() {
		try {
			enterPhoneNumber("9999999999");
			proceed();
			enterOTP("1234");
		}catch(Exception e) {
			pagelogger.info("Error happened in loginInto..."+e);
		}
	}
	public void comNotSyncedMsgClose() {
	   try {
		   WebElement closeButton = lgDW.until(ExpectedConditions.presenceOfElementLocated(comNotSyncedClose)); //okayGotit
		   closeButton.click(); 
	   }catch(Exception e) {
		   pagelogger.info("com not synced message >> not shown...");
		   //e.printStackTrace();
	   }	
	}
	
	public boolean isSessionExpiredDisplayed() {
		try {
			Thread.sleep(1000);
			lgDW.until(ExpectedConditions.presenceOfElementLocated(loginAfterSessionExp)).click(); 
		    return true;
		}catch(Exception e) {
			pagelogger.info("isSessionExpiredDisplayed >> not shown...");
			return false;
		}
	}
	 
 public void selectfromMyCompanies(String targetCompany, boolean dot,String dotValue) throws InterruptedException {
	 try {
	   targetCompany = targetCompany.trim();
	   dotValue = dotValue.toLowerCase().trim();
	   pagelogger.info("Target_Company: "+ targetCompany);
	   pagelogger.info("Available_Companies: "+myCompaniesList.size());
	   myCompaniesList = wbd.until(ExpectedConditions.visibilityOfAllElements(myCompaniesList));
	   for(WebElement com : myCompaniesList) {
		   String comName = com.getAttribute("content-desc");
		   comName = comName.trim();
		   pagelogger.info(comName);
		   if(comName.toLowerCase().contains(targetCompany.toLowerCase())) {
			   pagelogger.info("Selected Company:"+comName);
			   if(dot){
				   companyDots.get(myCompaniesList.indexOf(com)).click();
				   		for(WebElement option : dotSection) {
					        String value = option.getAttribute("content-desc");
					        if(value.toLowerCase().trim().equals(dotValue)){ 
					        	option.click(); pagelogger.info("Selected option (⋮) -> "+value); break;
					        }
				        }
			   }
			   if(!dot){
				   com.click(); break;
			   }
		   }
	   }
  
	 }catch(Exception e) {
		 e.printStackTrace();
	 }
  }
 
 public void selectfromSharedCompanies(String targetCompany, boolean info) throws InterruptedException {
	 try {
		 targetCompany = targetCompany.trim();
		   pagelogger.info("Target_Company: "+ targetCompany);
		   pagelogger.info("Available_Companies: "+sharedCompaniesList.size());
		   sharedCompaniesList = wbd.until(ExpectedConditions.visibilityOfAllElements(sharedCompaniesList));
		   for(WebElement com : sharedCompaniesList) {
			   String comName = com.getAttribute("content-desc");
			   comName = comName.trim();
			   comName = comName.replaceAll("\n", " ");
			   pagelogger.info(comName);
			   if(comName.toLowerCase().contains(targetCompany.toLowerCase())) {
				   pagelogger.info("Selected Company:"+comName);
				   if(info){
					   sharedCompaniesInfos.get(sharedCompaniesList.indexOf(com)).click();
				   }
				   if(!info){
					   com.click(); break;
				   }
			  }
		  }
	 }catch(Exception e) {
		  e.printStackTrace();
	 }  
 }
 
 public void selectfromNewCompanies(String targetCompany) throws InterruptedException {
	 try {
		   targetCompany = targetCompany.trim();
		   pagelogger.info("Target_Company: "+ targetCompany);
		   pagelogger.info("Available_Companies: "+newCompaniesList.size());
		   newCompaniesList = wbd.until(ExpectedConditions.visibilityOfAllElements(newCompaniesList));
		   for(WebElement com : newCompaniesList) {
			   String comName = com.getAttribute("content-desc");
			   comName = comName.trim();
			   comName = comName.replaceAll("\n", " ");
			   pagelogger.info(comName);
			   if(comName.toLowerCase().contains(targetCompany.toLowerCase())) {
				   pagelogger.info("Selected Company:"+comName);
				   Dimension element = com.getSize();
				   Point emt_axis = com.getLocation();
				   int emt_width = element.getWidth();int emt_height = element.getHeight();
				   my_action.moveToLocation((int)(emt_axis.getX() + emt_width*0.9), (emt_axis.getY()+emt_height/2)).click().perform();
			  }
		  }
	 }catch(Exception e) {
		 e.printStackTrace();
	 }
	   
}
  public void selectCompanyBySearch(String targetCompany) throws InterruptedException {
	   try {
		   searchIcon.click();
		   targetCompany = targetCompany.trim();
		   pagelogger.info("Target_Company: "+ targetCompany);
		   searchBox.sendKeys(targetCompany);
		   myCompaniesList = driver.findElements(comList); // getting available sorted companies for the search
		   pagelogger.info("Available_Companies: "+myCompaniesList.size());
		   myCompaniesList = wbd.until(ExpectedConditions.visibilityOfAllElements(myCompaniesList));
		   for(WebElement com : myCompaniesList) {
			   String comName = com.getAttribute("content-desc");
			   comName = comName.trim();
			   if(comName.toLowerCase().contains(targetCompany.toLowerCase())) {com.click(); break;}
		   }
	   }catch(Exception e) {
		   e.printStackTrace();
	   }  
   }
   
   public void clickMoreOptions() {
	   try {
		   moreOption = wbd.until(ExpectedConditions.visibilityOf(moreOption));
		   moreOption.click();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   
   }
 
   public void clickProfileIcon() {
	 try {
		 profileIcon = wbd.until(ExpectedConditions.visibilityOf(profileIcon));
		 profileIcon.click();
	 }catch(Exception e) {
		 e.printStackTrace();
	 }
	   
   }
   public void clickLogOutButton() {
	   try {
		   logOutButton = wbd.until(ExpectedConditions.visibilityOf(logOutButton));
		   logOutButton.click();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   
   }
   public void clicklogOutYes() {
	   try {
		   logOutYes = wbd.until(ExpectedConditions.visibilityOf(logOutYes));
		   logOutYes.click();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   
   }
   public void clicklogOutNo() {
	   try {
		   logOutNo = wbd.until(ExpectedConditions.visibilityOf(logOutNo));
		   logOutNo.click();
	   }catch(Exception e) {
		   e.printStackTrace();
	   }
	   
   }
   public void justSearch(String input) throws InterruptedException {
	 try {
	   searchIcon.click();
	   searchBox.click();
	   searchBox.sendKeys(input);
	   searchBarClose.click();
	   
	   Thread.sleep(2000);  // To skip how to setup page ~
	   if(howToSetup.isDisplayed()) { wbd.until(ExpectedConditions.presenceOfElementLocated(ViewTallyData)).click(); } 
	  }catch(Exception inner) {
		  pagelogger.info("How to setup page is not displayed..");
	  }
	   //searchBackButton.click();
   }
   public void selectVoucher() {
	  try {
		  for(WebElement voucher : displayedVoucherList) {
			   String name = voucher.getAttribute("content-desc");
			   name = name.replaceAll("\n", "");
			   name = name.substring(0,name.indexOf("₹")-1)+"  "+name.substring(name.indexOf("₹"));
			   System.out.println(name);
		   }
		  
		  // ...
	  }catch(Exception e) {
		  e.printStackTrace();
	  }
	   
  }
   
	public boolean swipeElementHorizontal(WebElement myElement, String side){
	  boolean result = false;
	       try {
	    	   HashMap<String, Object> params = new HashMap<>();
	    	   params.put("elementId", ((RemoteWebElement) myElement).getId());
	    	   params.put("direction", side);
	    	   params.put("percent", 0.90); // Swipe from 90% across the element
	
	    	   driver.executeScript("mobile: swipeGesture", params);
	           result = true;
	       } catch (Exception e) {
	           e.printStackTrace();
	           return result;
	       }
	     return result;
	}
	
	public boolean swipeElementVertical(WebElement myElement, String direction) {
	    boolean result = false;
	    try {
	        HashMap<String, Object> params = new HashMap<>();
	        params.put("elementId", ((RemoteWebElement) myElement).getId());
	        params.put("direction", direction.toLowerCase()); //"up" | "down"
	        params.put("percent", 0.70); // Swipe across 90% of the element's height
	        
	        driver.executeScript("mobile: swipeGesture", params);
	        result = true;
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return result;
	}
	
	 public void verticalSwipe(float From, float To) throws InterruptedException {
		try {
			// Get device window size
		    Thread.sleep(2000);
		    int height = driver.manage().window().getSize().height;
	        int width = driver.manage().window().getSize().width;

	        int startX = width / 2;
	        int startY = (int)(height * From);  // near top //eg 0.3
	        int endY = (int)(height * To);    // near bottom //eg 0.7

	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	        Sequence swipe = new Sequence(finger, 1);

	        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
	        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	        swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), startX, endY));
	        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Collections.singletonList(swipe));
	        Thread.sleep(1000);
		}catch(Exception e){
		    e.printStackTrace();
		}
	 }
	
	// horizontal, vertical ~
	public void swipeUsingW3C(int startX, int startY, int endX, int endY, long durationMillis) {
		 try {
			 // Create a “finger” pointer for touch
			 PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			 Sequence swipe = new Sequence(finger, 1);
	
			 // Move to start point (no delay)
			 swipe.addAction(finger.createPointerMove(Duration.ZERO, Origin.viewport(), startX, startY));
			 // Touch down (finger down)
			 swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			 // Move to end point over given duration
			 swipe.addAction(finger.createPointerMove(Duration.ofMillis(durationMillis), Origin.viewport(), endX, endY));
			 // Lift up finger
			 swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
	
			 // Perform the action ~
			 driver.perform(Arrays.asList(swipe));
		 }catch(Exception e) {
			 e.printStackTrace();
		 }
	}
	 
	 public void myTap(int xPoint, int yPoint) {
		 try {
			 PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		     Sequence tap = new Sequence(finger, 1);
		     tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), xPoint, yPoint));
		     tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		     tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		     driver.perform(Arrays.asList(tap));
		 }catch(Exception e) {
			 e.printStackTrace();
		 }
	 }
	 
	public WebElement oddSwipeImage() {
		return driver.findElement(swipeImgs_odd);
		
	}
	
	public WebElement evenSwipeImage() {
		return driver.findElement(swipeImgs_even);
	}
    
	public WebElement getPhInput() {
		return phInput;
	}
	
	public void selectBackEntry(String targetVoucher) throws InterruptedException {
		try {
			try {
				createEntries.click();// Voucher Create_button (+)
				Thread.sleep(1000);
			}catch(Exception e) {
				pagelogger.info("Create Entries Button is already Selected...");
			}
			
			targetVoucher = targetVoucher.toLowerCase().trim();
			if( targetVoucher.equals("credit note") || targetVoucher.equals("debit note") || targetVoucher.equals("receipt note") || 
				targetVoucher.equals("party") || targetVoucher.equals("stock item")
			   ) verticalSwipe(0.8f, 0.4f);
			List<WebElement> allVouchers = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(createVoucherList));
			boolean check = false;
			for(WebElement voucher : allVouchers) {
				String voucherName = voucher.getAttribute("content-desc");
				       voucherName = voucherName.toLowerCase().trim();
				       if(voucherName.equals(targetVoucher)) {
				    	   voucher.click();
				    	   pagelogger.info(targetVoucher + " is clicked successfully..");
				    	   check = true; break;
				       }
			 }
			if(!check) {
				createTransactionCloseButton.click();
				pagelogger.info("required voucher: "+targetVoucher +" not found...");	
			} 
		}catch(Exception e) {
			createTransactionCloseButton.click();
			e.printStackTrace();
		}
		
	}
	
	public void financialYearSelector(String myFinaceYear, boolean future) { // // financialYear prevfinancialYear nextfinancialYear
	  try {
		  boolean check = true;
			myFinaceYear = myFinaceYear.trim();
			pagelogger.info("Target_Duration "+ myFinaceYear);
			while(check){
				WebElement currentDuration = driver.findElement(financialYear);
				String finDuration = currentDuration.getAttribute("content-desc");
				       finDuration = finDuration.trim();
				pagelogger.info("App's "+ finDuration);
				myFinaceYear = myFinaceYear.replaceAll("-", "to");
			    finDuration = finDuration.replaceAll("-", "to");
			    String [] targetDuration = myFinaceYear.split(" ");
			  
			    if(Integer.parseInt(targetDuration[6]) > 0 && // bcos '00' also year
			       (Integer.parseInt(targetDuration[2]) - Integer.parseInt(targetDuration[6]) == 0 || // not to be same year=0
			       Integer.parseInt(targetDuration[6]) - Integer.parseInt(targetDuration[2]) < 0))   // years difference not more than 1 || cur_yr not greater than nxt_yr 
			     {
				    pagelogger.info("Provided Duration cannot be same year ||\n\t\t\t"
				    		        +"Provided Duration cannot be more than a year ||\n\t\\t\t"
				    		        + "Current year cannot be greater than next year "+myFinaceYear); return;
			     }
			    
				if(finDuration.equals(myFinaceYear)) {
					pagelogger.info("Requested financial year:"+finDuration+" is selected..."); return;
			     }
				 String [] appDuration = finDuration.split(" ");
		         if(Integer.parseInt(appDuration[2]) >= Integer.parseInt(targetDuration[2]) | !future) { 
					 driver.findElement(prevfinancialYear).click(); continue;
				  }
			     if(Integer.parseInt(appDuration[2]) < Integer.parseInt(targetDuration[2]) | future) { 
					 driver.findElement(nextfinancialYear).click(); continue;
				}
	      }
	  }catch(Exception e) {
		   e.printStackTrace();
	  }
  }
	
  public void countryCodeSelector(String countryOrCode) throws InterruptedException {
	  try {
		if(countryOrCode == "" || countryOrCode == null) {
			pagelogger.info("Your countryCode is "+ countryOrCode + "empty/null, provide a valid String..." );
			return;
	     }
		countryCodeButton.click();
		int fixedView;
		int viewCounter = 0; 
		boolean check = true;
		String finalCountry = "";
		while(check) {
			List<WebElement> allCountries = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(countries));
			fixedView = allCountries.size(); // dynamically getting size
			WebElement listLast = allCountries.get(allCountries.size()-1);
			String lstCtyName = listLast.getAttribute("content-desc");
			
	        // if target not found when reach last element -exit dynamically
	    	if(finalCountry.equals(lstCtyName)) { //contains
	    		 pagelogger.info("Reached final-country_code: "+finalCountry +" > Not found target-country: "+countryOrCode);
	             return;
	        }
	    	WebElement CNTY = allCountries.get(viewCounter++);
	        String ctyName = CNTY.getAttribute("content-desc");
	        pagelogger.info(ctyName);
	        
	        // if target found 
	        if(ctyName.contains(countryOrCode)) {CNTY.click(); pagelogger.info("targed -country_code found: "+ctyName); break;}
	        
	        // swipe it for search
			if(viewCounter == fixedView) {
				WebElement firstCnty = allCountries.get(0);
			    int ElementLoc_1 = firstCnty.getLocation().getY() + firstCnty.getSize().getHeight(); // current list 1st element 
			    int ElementLoc_2 = CNTY.getLocation().getY() + CNTY.getSize().getHeight();           // current list last element
			    finalCountry = ctyName; // capturing current list last country
			    
			    // location calc ~
			    int deviceHeight = driver.manage().window().getSize().height;
		        float from = (float) ElementLoc_2 / deviceHeight;
		        float to = (float) ElementLoc_1 / deviceHeight;
				verticalSwipe(from, to); //0.9f 0.4f //swipe up
				viewCounter = 0;
		   }
	   }
	  }catch(Exception e) {
		   e.printStackTrace();
	  }
   }
	
    public void createVoucherFillingAllFields( String myVoucher, String myParty, String myLedger, List<List<String>> itemList, List<String> refData,
    		    Map.Entry<List<Map.Entry<String, String>>, String> itemData, List<List<String>> gstData,
    		    List<String>consigneeData,List<String>buyerData,List<String>dispatchData,
    		    List<String>orderData,List<String>ewayData, List<String> myNarrationData, 
    		    Map<String,String>myAddBillDatas, List<String> myAddBillType,
    		    Map<String,String>myUpdBillDatas, List<String> myUpdBillType, List<String> vocDetails) throws InterruptedException {
       boolean found = false;
       myReport = new ReportsLocator(driver);
    	try {
    	 Thread.sleep(1000);
    	 //voucher Type ~
    	 selectVoucherType(myVoucher);
    	 // party ~
    	 Thread.sleep(1000);
    	 selectParty(myParty);
    	 // ledger ~
    	 Thread.sleep(1000);
    	 selectLedger(myLedger);
    	 Thread.sleep(1000);
         // select reference type ~
    	 selectReferenceType(refData.get(0),refData.get(1),refData.get(2), refData.get(3)); //"NEW REFERENCE","181","5 September 2025", "CANCEL"
         Thread.sleep(1500);
         selectItems(itemList);
         Thread.sleep(1500);
         // updating selected items ~ //
         List<Map.Entry<String, String>> updList = itemData.getKey();
         String targetID = itemData.getValue();
		 if(updList.size() > 0 && itemData!= null && !targetID.isEmpty() && targetID!=null) updatingItems(updList,targetID);
		   
         // scrollInto View ~
         Thread.sleep(1000);
         verticalSwipe(0.8f, 0.2f);
         Thread.sleep(2000);
	     // Gst and Other Ledgers ~  
	     if(gstData.size() > 0 || gstData!= null) selectGstAndOtherLedgers(gstData);
	     
         //Swipe to view more option ~
         Thread.sleep(1000);
         verticalSwipe(0.8f, 0.2f);
         Thread.sleep(2000);
         if(!myVoucher.equalsIgnoreCase("Sales Order") && !myVoucher.equalsIgnoreCase("SalesOrder") && !myVoucher.equalsIgnoreCase("PurchaseOrder") && !myVoucher.equalsIgnoreCase("Purchase Order")) {
        	 //Add Bill Wise Details ~ ADVANCE,AGST REF,NEW REF,ON ACCOUNT - duedate name amount  
             fillBillWiseDetails(myAddBillType.get(0), myAddBillType.get(1), myAddBillDatas, myAddBillType.get(2));
             // Edit Bill Wise Details ~
             Thread.sleep(2000);
             fillBillWiseDetails(myUpdBillType.get(0), myUpdBillType.get(1), myUpdBillDatas, myUpdBillType.get(2));
         }
         Thread.sleep(1500);
         fillMore(consigneeData,buyerData,dispatchData,orderData,ewayData,myNarrationData);
         //scroll up to edit voucher#
	     Thread.sleep(1000);
	     verticalSwipe(0.4f, 0.7f);
	     Thread.sleep(2000);
	     verticalSwipe(0.2f, 0.8f);
	     Thread.sleep(2000);
	     // Voucher # edit ~
	     try {
		     WebElement editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherEditPencilIcon)); 
		     editVoucher.click();
		     Thread.sleep(1000);
		     editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDateInput)); 
		     editVoucher.click();
		     Thread.sleep(1000);
		     datePicker(vocDetails.get(0), vocDetails.get(1));
		     Thread.sleep(1000);
		     editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherSelectPriceLevelInput)); 
		     editVoucher.click();
		     Thread.sleep(1000);
		     
		     if(vocDetails.get(2).equalsIgnoreCase("NOT APPLICABLE")) {
		    	 editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherSelectNotApplicable));
		     }
		     else if(vocDetails.get(2).equalsIgnoreCase("CONSUMER")) {
		    	 editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherSelectConsumer)); 
		     }else if(vocDetails.get(2).equalsIgnoreCase("WHOLESALES")) {
		    	 editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherSelectWholeSales)); 
		     }
		     editVoucher.click();
		     Thread.sleep(1000);
		     if(!myVoucher.equalsIgnoreCase("Sales Order")) { 
		    	 try {
				      editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDetailsRefNo)); 
				      editVoucher.click(); editVoucher.clear(); editVoucher.sendKeys(vocDetails.get(3));
				      editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDetailsRefDate)); 
				      editVoucher.click();
				      Thread.sleep(1000);
				      datePicker(vocDetails.get(4), vocDetails.get(5)); // for now only able to select previous date
				  }catch(Exception e) {
				      System.out.println("VoucherDetails Ref# and Ref Date Not Shown...");
				  }
		     }
		     // voc details save ~
		     Thread.sleep(1500); 
		     wbd.until(ExpectedConditions.elementToBeClickable(voucherDetailsSave)).click(); 
	     }catch(Exception vocDetailsExp) {
	    	 wbd.until(ExpectedConditions.elementToBeClickable(voucherDetailsClose)).click(); 
	     }
	     // save And Create Voucher ~ saveAndCreateVoucher
	     WebElement createVoucher = wbd.until(ExpectedConditions.elementToBeClickable(saveAndCreateVoucher)); 
	     createVoucher.click();
	     // skip button ~
	     try {
	    	  Thread.sleep(2000);
	    	  wbd.until(ExpectedConditions.presenceOfElementLocated(skipButton)).click();
	    	  System.out.println("SKIP BUTTON SHOWN; AND IGNORED IT...");
	    	  Thread.sleep(1000);
	     }catch(Exception skipButtonShown) {
	    	  System.out.println("SKIP BUTTON NOT SHOWN :)");
	     }
	     
	     //Go backs ~ //  - becos voucher is not creating when filled all fields ~
	     WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfViewBack)); 
	     backButton.click();
	     Thread.sleep(2000);
	     backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack")));  // my voucher back 
	     backButton.click();
	   
     }catch(Exception e) {
    	 pagelogger.info("Error happened in createVoucher reason: " + e);
    	 int height = driver.manage().window().getSize().height;
	     int width = driver.manage().window().getSize().width;
	     int xPoint = width / 2;
	     int yPoint = (int)(height * 0.1);  // near top //eg 0.3
	     myTap(xPoint, yPoint);
    	 Thread.sleep(1000);
    	 driver.findElement(getVoucherBackButton(myVoucher)).click();
    	 WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(myVoucher))); 
	     backButton.click();
     }
  }
    
    public void proto(String myVoucher, String myParty, String myLedger) throws InterruptedException {
    	
     boolean found = false; 
   	 //voucher Type ~
   	 if(!myVoucher.toLowerCase().equals("quotation")) { // except quotation ~
	    	  WebElement voucherField = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherTypeInput));
	    	  //voucherField.findElement(By.xpath("//android.view.View")).click(); // voucherType section clear button
	          voucherField.click();
	          voucherField.clear();
	          voucherField.sendKeys(myVoucher);
	          Thread.sleep(1000);  
	          List<WebElement> vouchers = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(voucherTypeList));  	 
	          for(WebElement voucher : vouchers) {
	        	  String vName = voucher.getAttribute("content-desc");
	              System.out.println(vName);
	        	  if(vName.equals(myVoucher)) { voucher.click(); found = true; break;}
	          }
	          if(!found) pagelogger.info("Your Voucher "+myVoucher+ " is not found in the dropdown...");
   	 }
   	 // party ~
   	 Thread.sleep(2000);
   	 found = false;
   	 WebElement partyField = wbd.until(ExpectedConditions.presenceOfElementLocated(partyNameInput));
   	 partyField.click();
   	 partyField.sendKeys(myParty);
   	 Thread.sleep(1000);  
   	 List<WebElement> parties = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(partyList));  	 
        for(WebElement party : parties) {
   		 String pName = party.getAttribute("content-desc");
   		 String [] pContents = pName.split("\n");
   		 System.out.println(pContents[0]);
   		 if(pContents[0].equals(myParty)) { party.click(); found = true; }
   	 }
   	 if(!found) pagelogger.info("Your Party "+myParty+ " is not found in the dropdown...");
   	 
   	 // ledger ~
   	 found = false;
   	 WebElement ledgerField = wbd.until(ExpectedConditions.presenceOfElementLocated(ledgerNameInput));
   	 ledgerField.click();
   	 ledgerField.sendKeys(myLedger);
   	 Thread.sleep(1000); 
   	 List<WebElement> ledgers = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ledgerList));
   	 found = false;
   	 for(WebElement led : ledgers) {
   		 String ledName = led.getAttribute("content-desc");
   		 String [] ledContents = ledName.split("\n");
   		 System.out.println(ledContents[0]);
   		 if(ledContents[0].equals(myLedger)) { led.click(); found = true; }
   	 }
   	 if(!found) pagelogger.info("Your Ledger "+myLedger+ " is not found in the dropdown...");
   	   
     // Voucher # edit ~
     WebElement editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherEditPencilIcon)); 
     editVoucher.click();
     Thread.sleep(1000);
     editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDateInput)); 
     editVoucher.click();
     Thread.sleep(1000);
     datePicker("15 November 2025", "OK");
     Thread.sleep(1000);
     editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherSelectPriceLevelInput)); 
     editVoucher.click();
     Thread.sleep(1000);
     editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherSelectWholeSales)); 
     editVoucher.click();
     Thread.sleep(1000);
     editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDetailsRefNo)); 
     editVoucher.click(); editVoucher.clear(); editVoucher.sendKeys("Ref#150");
     editVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDetailsRefDate)); 
     editVoucher.click();
     Thread.sleep(1000);
     datePicker("24 August 2025", "OK"); // for now only able to select previous date
     Thread.sleep(2000);
     
   	 
    }
    
    public Month monthConventer(String myMonth) {
    	Map<String, Month> months = new HashMap<String, Month>();
    	
    	months.put("January", Month.JANUARY);  months.put("July", Month.JULY);
    	months.put("February", Month.FEBRUARY);  months.put("August", Month.AUGUST);
    	months.put("March", Month.MARCH);  months.put("September", Month.SEPTEMBER);
    	months.put("April", Month.APRIL);  months.put("October", Month.OCTOBER);
    	months.put("May", Month.MAY);  months.put("November", Month.NOVEMBER);
    	months.put("June", Month.JUNE);  months.put("December", Month.DECEMBER);
    	if(myMonth == "" || myMonth == null) { pagelogger.info("month provided is null || empty string...");}
    	return months.get(myMonth);
    }
    
    public void datePicker(String requiredDtMonthyear, String myAction) {
    	try {
    		boolean found = false;
    		boolean isYear = false;
    	    String [] reqMonYrContent = requiredDtMonthyear.split(" ");
    	    System.out.println(Arrays.toString(reqMonYrContent)); //
    	    String reqDate = reqMonYrContent[0];
    	    Month reqMonth = monthConventer(reqMonYrContent[1]);
    	    int reqYr = Integer.parseInt(reqMonYrContent[2]);
    	    while(!found) {
    	    	WebElement calMonth = wbd.until(ExpectedConditions.presenceOfElementLocated(calMonthYear));
    	    	WebElement past = wbd.until(ExpectedConditions.presenceOfElementLocated(calPrev));
    	    	WebElement future = wbd.until(ExpectedConditions.presenceOfElementLocated(calNext));
    		   	String currentMonYr = calMonth.getAttribute("content-desc");
    		   	String [] currentMonYrContent = currentMonYr.split("\n");
    		   	currentMonYrContent = currentMonYrContent[1].split(" ");
    		   	System.out.println(Arrays.toString(currentMonYrContent)); //
    		   	Month curMonth = monthConventer(currentMonYrContent[0]);
    		   	int curYr = Integer.parseInt(currentMonYrContent[1]);
    		   	// Year ~
    		    if(!isYear) {
    		    	if(reqYr < curYr) past.click();
    			   	else if(reqYr > curYr) future.click();
    			   	else isYear = true;	
    		    } 
    		    // Month ~
    		    if(isYear) {
    		    	if(reqMonth.compareTo(curMonth) < 0) past.click();
    			   	else if(reqMonth.compareTo(curMonth) > 0) future.click();
    			   	else { isYear = false; found= true; }
    		    }
    		    // Date ~
    		    if(!isYear && found) {
    		    	List<WebElement> curMonthDates = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(calDates));
    		    	for(WebElement dateFormate : curMonthDates) {
    		    		String [] date = (dateFormate.getAttribute("content-desc")).split(",");
    		    		if(date[0].equals(reqDate)) {
    		    		   dateFormate.click(); pagelogger.info("Selected Date: "+date[0]);
    		    		   if(myAction.toLowerCase().equals("ok")) wbd.until(ExpectedConditions.presenceOfElementLocated(calOk)).click();
    		    		   else if(myAction.toLowerCase().equals("cancel")) wbd.until(ExpectedConditions.presenceOfElementLocated(calCancel)).click();
    		    		   else pagelogger.info("incorrect_DateAction, your Action is: "+ myAction);
    		    		   break;
    		    		}
    		    	}
    		    }
    	    }	    
    	}catch(Exception e) {
    		pagelogger.info("Error happened in datePicker..."+ e);
    	}
    }
    
    // common validating methods ~
    public boolean checkVoucherPartyLedger(String voucherName, String voucherTypeName, String partyName, String LedgerName) {
    	boolean found = false;
    	List <String> receivedDatas = new ArrayList<>();
		try {
			selectBackEntry(voucherName.toLowerCase());
			Thread.sleep(1200);
			boolean isVoucherType = true;
			List< Map.Entry<By,By> > myBackEntry = new ArrayList<>();
			// checking first input is voucherType or ledger ~
	        WebElement firstInput = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherTypeInput)); // here, voucherType Loc acts as first input field in voucher creation ~
	        firstInput.click(); firstInput.clear();
		    Thread.sleep(1000);
			String firstOption = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(voucherTypeList)).get(0).getAttribute("content-desc"); // if voucherList might be party list or not so checkin...
			if(firstOption.toLowerCase().trim().equals("create new party")) {
				isVoucherType = false;
				receivedDatas.add(partyName);
				receivedDatas.add(LedgerName);
		    	myBackEntry.add(new SimpleEntry<By,By>(voucherTypeInput, voucherTypeList)); // locs acts as party, partylist respectively
		    	myBackEntry.add(new SimpleEntry<By,By>(partyNameInput, partyList));         // locs acts as ledger, ledgerlist respectively
				System.out.println("The Company you have selected doesn't have voucher_types for BackEntry: "+voucherName);
			}else {
				receivedDatas.add(voucherTypeName);
				receivedDatas.add(partyName);
				receivedDatas.add(LedgerName);
				myBackEntry.add(new SimpleEntry<By,By>(voucherTypeInput, voucherTypeList));
				myBackEntry.add(new SimpleEntry<By,By>(partyNameInput, partyList));
		    	myBackEntry.add(new SimpleEntry<By,By>(ledgerNameInput, ledgerList));
			}
	    	// Validating when voucherType is not selected checking party, ledger input is enabled or not...
	    	AtomicInteger index = new AtomicInteger(0); // track iteration inside lamda
	    	AtomicBoolean vouTypeAvailable = new AtomicBoolean(isVoucherType); // use global boolean inside lamda using iteration 
	    	myBackEntry.stream().forEach( option-> {
	    		int i = index.getAndIncrement();
	    		boolean seen = false;
	    		try {
	    			Thread.sleep(2000);
	    			if(i==0 && vouTypeAvailable.get()){
	    				//clearing default voucherType ~
	    				driver.findElement(By.xpath("//android.widget.EditText[@text]//android.view.View[1]")).click(); // voucherType section clear button
	    				WebElement voucherField = wbd.until(ExpectedConditions.presenceOfElementLocated(option.getKey()));
	    				voucherField.click();
	    				Thread.sleep(1200);
	    				seen = (voucherField.isEnabled() && voucherField.isDisplayed()); // both should
	    				sa_Validator.assertEquals(seen, true); // assertion
	    				return; // skip this iteration
	    			}
	    			WebElement field = driver.findElement(option.getKey());
	    			seen = (!field.isEnabled() && !field.isDisplayed()); // both shouldn't
	    			sa_Validator.assertEquals(seen, true); // assertion
	    		}catch(Exception e) {
	    			pagelogger.info("party / ledger Not shown as expected...");
	    			sa_Validator.assertFalse(seen);
	    		}
	    		
	    	});
	     // reading all the options from all inputs ~  
	     for(int i=0; i < myBackEntry.size(); i++) {
	    	   Map.Entry<By,By> fieldLoc = myBackEntry.get(i);
	    	   String inputData = receivedDatas.get(i);
	    	   WebElement inputField = wbd.until(ExpectedConditions.presenceOfElementLocated(fieldLoc.getKey()));  
	    	   inputField.click(); inputField.clear(); inputField.sendKeys(receivedDatas.get(i).charAt(0)+""); inputField.clear();
	    	   Thread.sleep(2000);
	    	   List<WebElement> fieldOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(fieldLoc.getValue())); 
	    	   String fieldName = "";
	    	   if(isVoucherType) {
	    		   if(i==0) fieldName = "voucher_type"; else if(i==1) fieldName = "party";  else if(i==2) fieldName = "ledger";
	    	   }else {
	    		   if(i==0) fieldName = "party"; else if(i==1) fieldName = "ledger";
	    	   }
	    	   System.out.println("Options available for input field: "+ fieldName);
	    	   String prevLast = "";
	    	   while(true) {
	    		   Thread.sleep(1500);
	    		   if(prevLast.equals(fieldOptions.get(fieldOptions.size()-1).getAttribute("content-desc"))) break;
	    		   fieldOptions.stream().forEach(option ->{
		    		   String vName = option.getAttribute("content-desc");
			           System.out.println(vName);
		    	   });
	    		   
	    		   prevLast = fieldOptions.get(fieldOptions.size()-1).getAttribute("content-desc");
	    		   if(fieldOptions.size() > 10) {
	    			   //swipeElementVertical(fieldOptions.get(9), "up");
	    			   WebElement CurrentfirstOption = fieldOptions.get(0);
	    			   WebElement CurrentlastOption = fieldOptions.get(fieldOptions.size()-1);
	   			       int ElementLoc_1 = CurrentfirstOption.getLocation().getY() + CurrentfirstOption.getSize().getHeight(); // current list 1st element 
	   			       int ElementLoc_2 = CurrentlastOption.getLocation().getY() + CurrentlastOption.getSize().getHeight();   // current list last element
	   			     
	   			       // location calc ~
	   			       int deviceHeight = driver.manage().window().getSize().height;
	   		           float from = (float) ElementLoc_2 / deviceHeight;
	   		           float to = (float) ElementLoc_1 / deviceHeight;
	   				   verticalSwipe(from, to); //0.9f 0.4f //swipe up
	    			   Thread.sleep(2000);
	    			   fieldOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(fieldLoc.getValue())); 
	    		   }
	    	   }
	    	   // selecting current input field with option, to enable further inputs ~
	    	   inputField.sendKeys(inputData); 
	    	   Thread.sleep(1500);
	    	   fieldOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(fieldLoc.getValue())); 
	    	   List<WebElement> receivedList = fieldOptions.stream().filter(option -> {
	    		                                         String text = option.getAttribute("content-desc");
	    		                                         String[] optionContent = text.split("\n");
	    		                                         return optionContent[0].toLowerCase().equals(inputData.toLowerCase());
	    		                                      }
	    	                                ).collect(Collectors.toList());
	    	   
	    	  if(receivedList.size() < 1) System.out.println("no matching drop_down option found for your inputData: "+inputData+" for input_field: "+fieldName);
	    	  else receivedList.get(0).click();
	      }
	     // asserting ~
	     sa_Validator.assertAll("STATUS OF VoucherType,Party,Ledger");
	     // VOUCHER BACK BUTTON ~						    
	     WebElement voucherBackButton = wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(voucherName)));  
	     voucherBackButton.click();
	     found = true;
	     return found;
	   
		}catch(Exception e) {
			pagelogger.info("Error happened in checkVoucherPartyLedger: "+ e);
			wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(voucherName))).click();
	    	return found;
		} 
    } 
    
    public boolean createVoucherWithMandatoryAndUpdateIt(String myVoucher, String myParty, String myLedger, List<List<String>> myItems, Map.Entry<List<Map.Entry<String, String>>, String> updItems) {
    	boolean found = false;
    	myReport = new ReportsLocator(driver);
    	try {
		  //selecting voucher 
		  selectBackEntry(myVoucher.toLowerCase());
		  Thread.sleep(1200);
          //voucher Type ~
		  selectVoucherType(myVoucher);
       	  Thread.sleep(1500);
       	  // party ~
       	  selectParty(myParty);
       	  Thread.sleep(1000);
       	  // ledger ~
       	  selectLedger(myLedger);
       	  Thread.sleep(1000);
       	  // item ~
       	  selectItems(myItems);
		  // save And Create Voucher ~ saveAndCreateVoucher ~
		  WebElement createVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(saveAndCreateVoucher)); 
		  createVoucher.click();
		  	   
		  Thread.sleep(2000);
		  try {
	    	  wbd.until(ExpectedConditions.presenceOfElementLocated(skipButton)).click();
	    	  System.out.println("SKIP BUTTON SHOWN; AND IGNORED IT...");
	    	  Thread.sleep(1000);
	      }catch(Exception skipButtonShown) {
	    	  System.out.println("SKIP BUTTON NOT SHOWN :)");
	      }
		  // clicking voucher pdf edit button to update voucher immediately after creation ~	   
		  WebElement updateVoucher	= wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfEditButton)); 
		  updateVoucher.click();
		  Thread.sleep(2000);
		  	   
		  // updating selected items ~
		  updatingItems(updItems.getKey(), updItems.getValue());
          WebElement saveAndUpdate = wbd.until(ExpectedConditions.presenceOfElementLocated(saveAndCreateVoucher));
          saveAndUpdate.click();
       
          // VOUCHER BACK BUTTON ~	
          Thread.sleep(1500);
	      WebElement voucherBackButton = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfViewBack));  //pdf back
	      voucherBackButton.click();
	      Thread.sleep(1500);
	      voucherBackButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack")));  // my voucher back 
	      voucherBackButton.click();
	      Thread.sleep(1000);
  	      return found = true; 
    }catch(Exception e) {
    	 pagelogger.info("Error happened in createVoucherWithMandatory... "+ e);
    	 wbd.until(ExpectedConditions.presenceOfElementLocated(updateVoucherBack)).click();
    	 return found = false; 
    }
 }
    
 public boolean readAndDoVoucher(String vName, String vStatus, String vDate, String vAmount, String vType, String vNo, String myStatusOption, boolean isEdit, boolean isRead) {
	boolean found = false;
	myReport = new ReportsLocator(driver);
	  try {
		  clickWebElement(reportsOption);
		  Thread.sleep(1000); 
		  clickBy(myReport.getReportPageLocs("myEntries")); 
		  Thread.sleep(1000);
		  clickBy(myReport.getReportPageLocs("myVouchers")); 
		  Thread.sleep(2000);
		  
		// status selection slider ~
		if(myStatusOption !="" && myStatusOption !=null) {
			// selection slider ~
			  if(myStatusOption.toLowerCase().equals("deleted") || myStatusOption.toLowerCase().equals("rejected")) {
				  WebElement section = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("cancelled")));
				  WebElement pendingOption = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("pending")));
				  Point pendLoc = pendingOption.getLocation();
				  my_action.dragAndDropBy(section, - pendLoc.getX(), pendLoc.getY()).perform(); // move ny section to where pending option resides~
			  }
			  WebElement myOption = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getStatus(myStatusOption)));
			  myOption.click();
		}
		// checking no voucher msg displayed or not ~
		 try {
			 WebElement noVoucherMsg = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("noVoucherFoundMsg")));
			 if(noVoucherMsg.isDisplayed()) {
				 String message = noVoucherMsg.getAttribute("content-desc");
				 pagelogger.info("Message: "+ message);
				 pagelogger.info("No Vouchers Found...");
				 
				 // closing My Vouchers page ~
				 WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
				 backButton.click();
				 Thread.sleep(1000);
				 backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("reportsBack"))); 
				 backButton.click();
				 return found;
			 }
		 }catch(Exception noVoucherFound) {
			 pagelogger.info("Vouchers available in status_section: "+ myStatusOption);
		 }
		  // reading vouchers ~
		  Set<String> printVouchers = new HashSet<String>();  // used only for print when isRead , storing in HashSet to remove duplicates 
		  List<WebElement> createdVouchers = new ArrayList<WebElement>();
		  WebElement prevListLast = null;
		  int viewCount = 0;
		  while(!found) {
			      // swiping if more vouchers ~
			      if(viewCount++ > createdVouchers.size()) {
			  
			    	   WebElement CurrentfirstOption = createdVouchers.get(0);
	    			   WebElement CurrentlastOption = createdVouchers.get(createdVouchers.size()-1);
	    			   
	   			       int ElementLoc_1 = CurrentfirstOption.getLocation().getY() + CurrentfirstOption.getSize().getHeight(); // current list 1st element 
	   			       int ElementLoc_2 = CurrentlastOption.getLocation().getY() + CurrentlastOption.getSize().getHeight();   // current list last element
	   			     
	   			       // location calc ~
	   			       int deviceHeight = driver.manage().window().getSize().height;
	   		           float from = (float) ElementLoc_2 / deviceHeight;
	   		           float to = (float) ElementLoc_1 / deviceHeight;
	   				   verticalSwipe(from, to); //0.9f 0.4f //swipe up
	   				   viewCount = 1;
	    			   Thread.sleep(2000);
	    		  }
			   // exit after reading all vouchers ~
			   try {
   				   createdVouchers = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myReport.getReportPageLocs("createdVouchersList"))); 
   				   WebElement currListLast= createdVouchers.get(createdVouchers.size()-1);
   				   if( prevListLast !=null  &&  prevListLast.getAttribute("content-desc").equals(currListLast.getAttribute("content-desc"))) {
   					  System.out.println("Total available Voucher: "+printVouchers.size());
   					  if(isRead) {
 				    	  System.out.println("READ ALL VOUCHERS CREATED UNDER: "+vType);
 				    	  printVouchers.stream().forEach(System.out :: println);
 				    	  found = true;
 				      }
   					  // hittin backs~
   					  WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
   				      backButton.click();
   				      Thread.sleep(1000);
   				      backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("reportsBack"))); 
   				      backButton.click();
					  break; // if not found...
				   }
   			   }catch(Exception e) {
   				   pagelogger.info("No Elements were found within timeOut...; availabel created Vouchers List: "+ createdVouchers);
   				   //e.printStackTrace();
   			   }
			  // reading vouchers from current viewList    		
			  for(WebElement voucher : createdVouchers) {
				  String vContent = voucher.getAttribute("content-desc");
				  String [] splitedVocContent  = vContent.split("\n");
				  String VOC_NAME = splitedVocContent[0].trim();
				  String VOC_STATUS = splitedVocContent[1].trim();
				  String VOC_DATE = splitedVocContent[3].trim();
				  String VOC_AMT = splitedVocContent[5].replaceAll(",", "").trim();
				  String VOC_TYPE = splitedVocContent[6].trim();
				  String VOC_NO = splitedVocContent[7].trim();
				  
				  printVouchers.add(Arrays.toString(splitedVocContent));
				  if(isRead) {viewCount++; continue;} // IF READ THEN SKIP THE FOLLOWING ACTIONS ~
				  System.out.println("receivedData: "+ VOC_NAME +" "+ VOC_STATUS + " "+  VOC_DATE + " "+ VOC_AMT + " "+ VOC_TYPE + " "+ VOC_NO);				  
				  // else checkin ~
				  if( VOC_NAME.equals(vName) && VOC_STATUS.equals(vStatus) && 
				      VOC_DATE.equals(vDate) && VOC_AMT.equals(vAmount)    &&
				      VOC_TYPE.equals(vType) && VOC_NO.equals(vNo)  
				  ){
					 if(isEdit) {
						 voucher.click(); 
						 pagelogger.info(VOC_NAME +" has been clicked successfully to edit...");
						 found = true;
						 break;
					 }
					 if(!isEdit) {
						 voucher.findElement(myReport.getReportPageLocs("voucherListDelete")).click(); 
						 Thread.sleep(1200);
						 WebElement vocDelete =  wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("voucherDeleteMsg")));
						 System.out.println("DELETE_MSG: "+ vocDelete.getAttribute("content-desc"));
						 vocDelete =  wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("voucherDeleteYes"))); 
						 vocDelete.click();
						 found = true;
						 pagelogger.info(VOC_NAME +" has been clicked deleted Successfully...");
						 Thread.sleep(1200);
						 break;
					 }
				  }
				  viewCount++;
			  }
			  // getin prevList last voc element ~
			  prevListLast = createdVouchers.get(createdVouchers.size()-1);
			  
			  // if voc deleted successfully hittin backs ~
			  if(found && !isEdit) {
				  Thread.sleep(1000);
				  WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
				  backButton.click();
				  Thread.sleep(1000);
				  backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("reportsBack")));
				  backButton.click();
			  }
		  } 
		  
	  }catch(Exception e) {
		 try {
			  Thread.sleep(500);
			  pagelogger.info("Error happened in readVoucher...");
			  WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
			  backButton.click();
			  Thread.sleep(1000);
			  backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("reportsBack")));
			  backButton.click();
			  e.printStackTrace();
		 }catch(Exception inner) {
			 pagelogger.info("Error happened in readVoucher of catch block...");
			 inner.printStackTrace();
		 }
	  }
	  return found;
   }
   
   public ArrayList< ArrayList<String> > createVoucherMandatory(String myVoucher, String myParty, String myLedger, List<List<String>> myItems) {
	   myReport = new ReportsLocator(driver);
	   	try {
	   	  
	   	  //selecting voucher 
		  selectBackEntry(myVoucher.toLowerCase());
	      Thread.sleep(1200);
	      //voucher Type ~
		  selectVoucherType(myVoucher);
	      Thread.sleep(2000);
	      // party ~
	      selectParty(myParty);
	      Thread.sleep(1000);
	      // ledger ~
	      selectLedger(myLedger);
	      Thread.sleep(1000);
	      // items ~
	      selectItems(myItems);	 
	      //getting voucher details ~ 
	      ArrayList< ArrayList<String> > VOC_INFORMATION = getFilledVoucherDetails(currentPartyName, currentVoucherNo, currentVoucherDate, voucherGrossAmt, currentVoucherType);
	     
	      //save And Create Voucher ~ saveAndCreateVoucher ~
	      WebElement createVoucher = wbd.until(ExpectedConditions.presenceOfElementLocated(saveAndCreateVoucher)); 
	      createVoucher.click();
	      Thread.sleep(2000);
	      try {
	    	  wbd.until(ExpectedConditions.presenceOfElementLocated(skipButton)).click();
	    	  System.out.println("SKIP BUTTON SHOWN; AND IGNORED IT...");
	    	  Thread.sleep(1000);
	      }catch(Exception skipButtonShown) {
	    	  System.out.println("SKIP BUTTON NOT SHOWN :)");
	      }
	      //Go backs ~ //  
	      WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfViewBack)); 
	      backButton.click();
	      Thread.sleep(1500);
	      backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
	      backButton.click();
	      Thread.sleep(1500);
	     
	      return VOC_INFORMATION;
	     
	  }catch(Exception e) {
		  pagelogger.info("Error happened in createVoucherMandatory..." + e);
		  wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(myVoucher))).click();
		  return null;
	  }
   }
  
   public ArrayList< ArrayList<String> > updateVoucherMandatory(Map.Entry<List<Map.Entry<String, String>>, String> itemData) {
	    
	   try {
		    Thread.sleep(1000);
	        // updating items ~
	        updatingItems(itemData.getKey(), itemData.getValue());
	        Thread.sleep(2000);
	        // getting filled voucher info ~
	        ArrayList< ArrayList<String> > VOC_INFORMATION = getFilledVoucherDetails(updateVocPartyInput,
	        		                                                                 updatedVocNo,
	        		                                                                 updatedVocDate,
	        		                                                                 voucherGrossAmt,
	        		                                                                 updateVocType);
	    
	        //saveAndCreateVoucher
	        WebElement saveButton = wbd.until(ExpectedConditions.presenceOfElementLocated(saveAndCreateVoucher)); 
	        saveButton.click();
	        Thread.sleep(3000);
	        try {
		       wbd.until(ExpectedConditions.presenceOfElementLocated(skipButton)).click();
		       System.out.println("SKIP BUTTON SHOWN; AND IGNORED IT...");
		    }catch(Exception skipButtonShown) {
		       System.out.println("SKIP BUTTON NOT SHOWN :)");
		    }
	        // backActions ~
	        WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfViewBack)); 
	        backButton.click();
	        Thread.sleep(1200);
	        backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
	        backButton.click();
	        Thread.sleep(1200);
	        backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("reportsBack"))); 
	        backButton.click();
	        
	        return VOC_INFORMATION;
	        
		}catch(Exception e) {
		    pagelogger.info("Error happened in updateVoucherMandatory..." + e);
		    return null;
	   }
   }
   
   public ArrayList< ArrayList<String> > getFilledVoucherDetails(By VNAME, By VNO, By VDATE, By VGROSSAMT, By VTYPE){
	    String voucher_number ="";
	    String voucher_date ="";
	    String voucher_name ="";
	    String voucher_amount ="";
	    String voucherType = "";
	    String voucher_Status = "";
	    ArrayList<String> voucherInfo = new ArrayList<String>();
	    ArrayList<String> itemInfo = new ArrayList<String>();  
	   try {
		    //getting voucher details ~
		    voucher_name = wbd.until(ExpectedConditions.presenceOfElementLocated(VNAME)).getAttribute("text"); 
		    voucher_number = wbd.until(ExpectedConditions.presenceOfElementLocated(VNO)).getAttribute("content-desc"); 
		    voucher_date = wbd.until(ExpectedConditions.presenceOfElementLocated(VDATE)).getAttribute("content-desc"); 
		    verticalSwipe(0.8f,0.2f);
		    Thread.sleep(1500);
		    voucher_amount = wbd.until(ExpectedConditions.presenceOfElementLocated(VGROSSAMT)).getAttribute("content-desc"); 
		       
		    voucher_Status = "Not Synced";
		    voucherType = wbd.until(ExpectedConditions.presenceOfElementLocated(VTYPE)).getAttribute("content-desc"); 
		    String [] nameContent = voucherType.split(" ");
		    if(nameContent.length > 2) voucherType = nameContent[1] + " " +nameContent[2];
		    else voucherType = nameContent[1] ;
		    // adding to collection ~
		    voucherInfo.add(voucher_name);
		    voucherInfo.add(voucher_Status);
		    voucherInfo.add(voucher_date);
		    voucherInfo.add(voucher_amount);
		    voucherInfo.add(voucherType);
		    voucherInfo.add(voucher_number);
		     
		    // getting items information ~  
		    verticalSwipe(0.2f,0.8f);
		    Thread.sleep(2000);
		    List<WebElement> addedItems = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(addedItemList));
		    addedItems.stream().forEach(item ->{
		    	 String [] itemContent = item.getAttribute("content-desc").split("\n");
		    	 itemInfo.add(itemContent[0].trim());
		    });
		    
		    return new ArrayList<ArrayList<String>>(List.of(voucherInfo,itemInfo));

	   }catch(Exception e) {
		   pagelogger.info("Error happened in getFilledVoucherDetails..."+ e);
		   return null;
	   }
   }
    public void selectVoucherType(String myVoucher) { 
    	boolean found = false;
    	try {
    		if(!myVoucher.toLowerCase().equals("quotation")) { // except quotation ~
     	    	  WebElement voucherField = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherTypeInput));
     	    	  //voucherField.findElement(By.xpath("//android.view.View")).click(); // voucherType section clear button
     	          voucherField.click();
     	          voucherField.clear();
     	          voucherField.sendKeys(myVoucher);
     	          Thread.sleep(1000);  
     	          List<WebElement> vouchers = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(voucherTypeList));  	 
     	          for(WebElement voucher : vouchers) {
     	        	  String vName = voucher.getAttribute("content-desc");
     	        	  if(vName.toLowerCase().equals(myVoucher.toLowerCase())) { voucher.click(); found = true; break;}
     	          }
     	          if(!found) pagelogger.info("Your Voucher "+myVoucher+ " is not found in the dropdown...");
         	 }
    	}catch(Exception e) {
    		pagelogger.info("Error happened in selectVoucherType..."+ e);
    	}
    }
    
    public void selectParty(String myParty) {
    	boolean found = false;
    	try {
          	 WebElement partyField = wbd.until(ExpectedConditions.presenceOfElementLocated(partyNameInput));
          	 partyField.click();
          	 partyField.sendKeys(myParty);
          	 Thread.sleep(1000);  
          	 List<WebElement> parties = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(partyList));  	 
               for(WebElement party : parties) {
          		 String pName = party.getAttribute("content-desc");
          		 String [] pContents = pName.split("\n");
          		 if(pContents[0].toLowerCase().equals(myParty.toLowerCase())) { party.click(); found = true; }
          	 }
          	 if(!found) pagelogger.info("Your Party "+myParty+ " is not found in the dropdown...");

    	}catch(Exception e) {
    		pagelogger.info("Error happened in selectParty..."+ e);
    	}
    }
    
    public void selectLedger(String myLedger) {
    	boolean found = false;
    	try {
          	 WebElement ledgerField = wbd.until(ExpectedConditions.presenceOfElementLocated(ledgerNameInput));
          	 ledgerField.click();
          	 ledgerField.sendKeys(myLedger);
          	 Thread.sleep(1000); 
          	 List<WebElement> ledgers = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(ledgerList));
          	 for(WebElement led : ledgers) {
          		 String ledName = led.getAttribute("content-desc");
          		 String [] ledContents = ledName.split("\n");
          		 if(ledContents[0].toLowerCase().equals(myLedger.toLowerCase())) { led.click(); found = true; }
          	 }
          	 if(!found) pagelogger.info("Your Ledger "+myLedger+ " is not found in the dropdown...");
    	}catch(Exception e) {
    		pagelogger.info("Error happened in selectLedger..."+ e);
    	}
    }
    
    public void selectItems(List<List<String>> myItems) {
    	boolean found = false;
    	try {
         // Single item selection ~
         List<String> fstOfList = myItems.get(0);
       	 int iCount = 0;
       	 found = false;
       	 WebElement itemSection = wbd.until(ExpectedConditions.presenceOfElementLocated(items)); // item section ~
       	 itemSection.click();
       	 Thread.sleep(2000); 
       	 itemSection = wbd.until(ExpectedConditions.presenceOfElementLocated(searchItems)); // item search box ~
       	 itemSection.click();
       	 itemSection.sendKeys(fstOfList.get(iCount));
       	 Thread.sleep(2000); 
       	 List<String> SelectedItems = new ArrayList<String>(); // to store selected items
       	 List<WebElement> availableItems =  wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemsList));
       	 for(WebElement item : availableItems) {
       		 WebElement itemName = item.findElement(By.xpath(".//android.view.View[@content-desc]/android.view.View[@content-desc]"));
       		 String itemContent = itemName.getAttribute("content-desc");
       		 System.out.println(itemContent);
       		 if(itemContent.equals(fstOfList.get(iCount))) {
       			 found = true;
       			 List<WebElement> inputs = item.findElements(By.xpath("//android.widget.EditText"));
       			 // rate
       			 inputs.get(0).click(); inputs.get(0).clear(); inputs.get(0).sendKeys(fstOfList.get(1));
       			 // quantity
       			 inputs.get(1).click(); inputs.get(1).clear(); inputs.get(1).sendKeys(fstOfList.get(2));
           		 WebElement ADDTOLIST = wbd.until(ExpectedConditions.presenceOfElementLocated(addItem));
           		 ADDTOLIST.click();
           		 SelectedItems.add(itemContent);
           		 iCount++;
       		 }
       	 }
       	 if(!found) iCount++; // searching with next input data
         Thread.sleep(2000); //****
       	 // Adding remaining items ~ 
         while(iCount < myItems.size()) {
        	    List<String> currentItm = myItems.get(iCount);
        		if(currentItm.get(0) == "" || currentItm.get(0) == null) currentItm = myItems.get(iCount++);
        		Thread.sleep(1500);
        		WebElement element = wbd.until(ExpectedConditions.presenceOfElementLocated(itemAdder)); // item Add
        		element.click();
        		Thread.sleep(1000);
        		element = wbd.until(ExpectedConditions.presenceOfElementLocated(searchItems)); // item search box 
        		element.click();
        		element.sendKeys(currentItm.get(0)); //sending inputData
        		Thread.sleep(1000);
        		// getting the matching items for the input data ~
        		availableItems =  wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemsList));
        		for(WebElement item : availableItems) {
    	       		WebElement itemName = item.findElement(By.xpath(".//android.view.View[@content-desc]/android.view.View[@content-desc]"));
    	       		String itemContent = itemName.getAttribute("content-desc");
    	       		System.out.println(itemContent);
    	       		  if(itemContent.equals(currentItm.get(0))) {
    	       			 found = true;
    	       			 List<WebElement> inputs = item.findElements(By.xpath("//android.widget.EditText"));
    	       		     // rate
    	    			 inputs.get(0).click(); inputs.get(0).clear(); inputs.get(0).sendKeys(currentItm.get(1));
    	    			 // quantity
    	    			 inputs.get(1).click(); inputs.get(1).clear(); inputs.get(1).sendKeys(currentItm.get(2));
    	           		 WebElement ADDTOLIST = wbd.until(ExpectedConditions.presenceOfElementLocated(addItem));
    	           		 ADDTOLIST.click();
    	           		 SelectedItems.add(itemContent);
    	           		 break; 
    	       		 }
           	    }
        	 iCount++;
          }
         // to show selected items ~
         pagelogger.info(SelectedItems +"/n/nTotal Selected items: "+SelectedItems.size()+"");	
         
    	}catch(Exception e) {
    		pagelogger.info("Error happened in selectItems..."+ e);
    		int height = driver.manage().window().getSize().height;
		    int width = driver.manage().window().getSize().width;
		    int xPoint = width / 2;
		    int yPoint = (int)(height * 0.1);  // near top //eg 0.3
		    myTap(xPoint, yPoint);
    		
    	}
    }
    
  public void updatingItems(List<Map.Entry<String,String>> itemData,String usedForID) {
      try {
    	// used to get prev.added items from the application ~
    	List<WebElement> addedItems = new ArrayList<>();
    	 for(Map.Entry<String,String> myItem : itemData) {
    	    Thread.sleep(2000);
    		try {
    			addedItems = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(addedItemList));
    		}catch(Exception inner) {
    			pagelogger.info("Elements not found within the timeout.");
    		}
    		if(addedItems.size() > 0 || ( myItem.getValue().trim().toLowerCase().equals("delete")  || myItem.getValue().trim().toLowerCase().equals("edit") )){ 
    			for(WebElement item : addedItems) {
    			    Thread.sleep(1000);
    			    String itemInfo = item.getAttribute("content-desc"); // voucher name 
    			    String [] itemContents = itemInfo.split("\n");
    			  	itemContents [0] = itemContents[0].trim().toLowerCase(); // added Item Name
    			  	List<WebElement> itemActions = item.findElements(multiButton); // edit, delete
    			  		 
    			    System.out.println("item content: "+ itemContents [0] +" for current my item:"+ myItem.getKey()); //...
    			    // delete 
    			    if(myItem.getValue().trim().toLowerCase().equals("delete") && myItem.getKey().trim().toLowerCase().equals(itemContents[0])) {
    			  	   System.out.println("Going to delete: "+ myItem.getKey()); //...
    			  	   itemActions.get(1).click(); break;// item delete button
    			  	 // edit 
    			  	 }else if(myItem.getValue().trim().toLowerCase().equals("edit") && myItem.getKey().trim().toLowerCase().equals(itemContents[0])){
    			  	    System.out.println("Going to edit: "+ myItem.getKey()); //...
    			  	    itemActions.get(0).click(); // item edit button 
    			        Thread.sleep(1000);
    			      	pagelogger.info("Updating item:"+ itemContents[0]);
    			        //updating item by again reading excel file... 
    			      	Integer tarItemIdx = ExcelUtils.getMatchedDataIndex("./voucherData.xlsx", "itemData", new HashSet<String>(List.of(myItem.getKey(),"EDIT",usedForID)));
    			      	List<String> xtractedData = new ArrayList<String>();
    			      	for(int i=3; i<=10; i++) {
    			      		xtractedData.add(ExcelUtils.getCellData("./voucherData.xlsx","itemData",tarItemIdx, i));
    			      	}
    			        //  adding data to collection
    			      	Map<By,String> updatingDatas = new HashMap<By,String>();
    			      	updatingDatas.put(addedItemRate, xtractedData.get(0));
    			        updatingDatas.put(addedItemQty, xtractedData.get(1));
    			      	updatingDatas.put(addedItemDisc, xtractedData.get(2));
    			      	updatingDatas.put(addedItemTax, xtractedData.get(3));
    			      	updatingDatas.put(addedItemAmount, xtractedData.get(4));
    			        updatingDatas.put(addedItemDescrip, xtractedData.get(7));
    			      		   
    			      	Set <Entry<By,String>> myPairs = updatingDatas.entrySet();
    			        Iterator<Entry<By,String>> myIterable = myPairs.iterator();
    			      		   
    			      	WebElement upField = null;
    			        while(myIterable.hasNext()) {
    			      	    Map.Entry<By,String> myEntries = (Map.Entry<By,String>)myIterable.next();
    			      		upField = wbd.until(ExpectedConditions.presenceOfElementLocated(myEntries.getKey()));
    			          	upField.click(); upField.clear(); upField.sendKeys(myEntries.getValue());
    			      	}
    			        // Tax CheckBox ~
    			        upField = wbd.until(ExpectedConditions.presenceOfElementLocated(addedItemTaxCheckBox));
    			    	if(!upField.isSelected()) {upField.click();pagelogger.info("Tax Inclusive CheckBox is Selected...");}
    			    	else {upField.click();pagelogger.info("Tax Inclusive CheckBox is unSelected..."); }
    			    		   
    			        // Godown ~
    			        upField = wbd.until(ExpectedConditions.presenceOfElementLocated(addedItemGodown));
    			    	upField.click(); Thread.sleep(1000); 
    			        upField = wbd.until(ExpectedConditions.presenceOfElementLocated(godownSearchInput));
    			    	upField.click();upField.clear(); upField.sendKeys(xtractedData.get(5));
    			    	Thread.sleep(1500); 
    			    	List<WebElement> allGodowns = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(godownList));
    			    	allGodowns.get(0).click();
    			    	// HSN ~
    			        upField = wbd.until(ExpectedConditions.presenceOfElementLocated(addedItemHsn));    //,,
    			    	upField.click(); Thread.sleep(1000); 
    			        upField = wbd.until(ExpectedConditions.presenceOfElementLocated(hsnSearchInput));
    			        upField.click();upField.clear(); upField.sendKeys(xtractedData.get(6));
    			    	Thread.sleep(1000); 
    			        List<WebElement> allHsn = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(hsnList));
    			    	allHsn.get(0).click();
    			    		   
    			    	// Update Button ~
    			    	upField = wbd.until(ExpectedConditions.presenceOfElementLocated(updateButton));
    			    	upField.click();
    			    	break;
    			  	}
    			 }
    	   }else {
    		  	pagelogger.info("No items are added till now... or current updatable item is not with action edit / delete");
    		    pagelogger.info("Size of added Items in app :"+ addedItems.size() +"; current item:"+myItem.getKey() +"current item_Action:"+myItem.getValue());
    	   }
    	   // add
    	   if(myItem.getValue().toLowerCase().trim().equals("add")){
    		    //adding item and extracting rate, qty by again reading excel file... 
		      	Integer tarItemIdx = ExcelUtils.getMatchedDataIndex("./voucherData.xlsx", "itemData", new HashSet<String>(List.of(myItem.getKey(),"ADD")));
		      	List<String> addOnItem = new ArrayList<String>();
		      	for(int i=3; i<=4; i++) {
		      		addOnItem.add(ExcelUtils.getCellData("./voucherData.xlsx","itemData",tarItemIdx, i));
		      	}
    			Thread.sleep(2000);
    			WebElement element = wbd.until(ExpectedConditions.presenceOfElementLocated(itemAdder)); // item Add
    			element.click();
    			Thread.sleep(1000);
    			element = wbd.until(ExpectedConditions.presenceOfElementLocated(searchItems)); // item search box 
    			element.click();
    			element.sendKeys(myItem.getKey());
    			Thread.sleep(1000);
    			// capturing similar data as per my input value ~
    			List<WebElement> availableItems =  wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemsList));
    			   		
    			for(WebElement item : availableItems) {
    				  WebElement itemName = item.findElement(By.xpath(".//android.view.View[@content-desc]/android.view.View[@content-desc]"));
    				  String itemContent = itemName.getAttribute("content-desc");
    				if(itemContent.equals(myItem.getKey())) {
    					 System.out.println("Going to add item: "+itemContent);
    				     List<WebElement> inputs = item.findElements(By.xpath("//android.widget.EditText"));
    				     // rate ~
    				     inputs.get(0).click();inputs.get(0).clear();inputs.get(0).sendKeys(addOnItem.get(0));
    				     // quantity ~
    				     inputs.get(1).click();inputs.get(1).clear();inputs.get(1).sendKeys(addOnItem.get(1));
    				            
    				     WebElement ADDTOLIST = wbd.until(ExpectedConditions.presenceOfElementLocated(addItem));
    				     ADDTOLIST.click();
    				     break; // after done with our first match ~
    				}
    			}
    	    }
        }
     // to show selected items after updating item list ~
     List<String> SelectedItems = new ArrayList<String>(); // re-initializing to store new contents
	 try {
	    addedItems = null;
	    addedItems = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(addedItemList));
	    for(WebElement item : addedItems) {
	    	String itemInfo = item.getAttribute("content-desc");
	    	String [] itemContents = itemInfo.split("\n");
	    	SelectedItems.add(itemContents[0]);
	    }
	  }catch(Exception inner2) {
	       pagelogger.info("No items were available after updating item list...");
	  }
     //printing ~
	 pagelogger.info("Here "+ SelectedItems +"\n\nTotal Selected items: "+SelectedItems.size()+"");

    }catch(Exception e) {
       pagelogger.info("Error happened in updatingItems..."+ e);
       int height = driver.manage().window().getSize().height;
	   int width = driver.manage().window().getSize().width;
	   int xPoint = width / 2;
	   int yPoint = (int)(height * 0.2);  // near top //eg 0.3
	   myTap(xPoint, yPoint);
    }
  }
  
  public void selectReferenceType(String refType, String billNo, String myDueDate, String myDateAction) {
	  try {
		  WebElement referTypeField = wbd.until(ExpectedConditions.presenceOfElementLocated(selectRefType));
	      referTypeField.click();
	      Thread.sleep(1000);
	      if(refType.toLowerCase().contains("new reference")) referTypeField = wbd.until(ExpectedConditions.presenceOfElementLocated(newRef));
	      if(refType.toLowerCase().contains("on account")) referTypeField = wbd.until(ExpectedConditions.presenceOfElementLocated(onAccount));
	      referTypeField.click();
	      Thread.sleep(1000);
	      if(refType.toLowerCase().equals("new reference")) {
	    	  referTypeField = wbd.until(ExpectedConditions.presenceOfElementLocated(billNumber));
		      referTypeField.click(); referTypeField.clear(); referTypeField.sendKeys(billNo);
		      referTypeField = wbd.until(ExpectedConditions.presenceOfElementLocated(dueDate));
		      referTypeField.click();
		      Thread.sleep(1500);
		      datePicker(myDueDate, myDateAction);
	      } 
	  }catch(Exception e) {
		  pagelogger.info("Error happened in selectReferenceType..."+ e);
	  }
   }
  
 // billWiseDetails billWiseDetailsClose addBillSelectType addBillsOptions billType billDueDt billName billAmt billAmtType creditAmt debitAmt addBillsTrash
  public void fillBillWiseDetails(String action, String myOption, Map<String,String> myData, String amtType) {
	  try {
		 if(action.equalsIgnoreCase("add") || action.equalsIgnoreCase("edit")) {
			  wbd.until(ExpectedConditions.presenceOfElementLocated(billWiseDetails)).click();
			  Thread.sleep(1000);
			  if(action.equalsIgnoreCase("edit")) {
				  wbd.until(ExpectedConditions.presenceOfElementLocated(addBillsTrash)).click();
				  Thread.sleep(2000);
			  } 
			  wbd.until(ExpectedConditions.presenceOfElementLocated(addBillSelectType)).click();
			  Thread.sleep(1000);
			  List<WebElement> allOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(addBillsOptions));
			  try {
				  allOptions.stream().filter(option -> option.getAttribute("content-desc").equalsIgnoreCase(myOption)).collect(Collectors.toList()).get(0).click();
				  if(myOption.equalsIgnoreCase("ADVANCE") || myOption.equalsIgnoreCase("AGST REF") || myOption.equalsIgnoreCase("NEW REF")) {
					  String optionValue = wbd.until(ExpectedConditions.presenceOfElementLocated(billType)).getAttribute("text");
					  System.out.println("Selected Bill Type: "+optionValue);
					  optionValue = wbd.until(ExpectedConditions.presenceOfElementLocated(billDueDt)).getAttribute("text");
					  System.out.println("Prev Selected Bill Due Date: "+optionValue);
					  wbd.until(ExpectedConditions.presenceOfElementLocated(billDueDt)).click();
					  Thread.sleep(1000); 
					  if(myData.containsKey("duedate") && myData.get("duedate")!=null && !myData.get("duedate").isEmpty()) {
						  datePicker(myData.get("duedate"), "OK");
						  Thread.sleep(1000);
						  optionValue = wbd.until(ExpectedConditions.presenceOfElementLocated(billDueDt)).getAttribute("text");
						  System.out.println("Your Selected Bill Due Date: "+optionValue);
					  }
					  if(myData.containsKey("name") && myData.get("name")!=null && !myData.get("name").isEmpty()) {
						  optionValue = wbd.until(ExpectedConditions.presenceOfElementLocated(billName)).getAttribute("text");
						  System.out.println("Prev Selected Bill Name: "+optionValue);
						  WebElement myField = wbd.until(ExpectedConditions.presenceOfElementLocated(billName));
						  myField.click(); myField.clear(); myField.sendKeys(myData.get("name"));
					  }
					  if(myData.containsKey("amount") && myData.get("amount")!=null && !myData.get("amount").isEmpty()) {
						  optionValue = wbd.until(ExpectedConditions.presenceOfElementLocated(billAmt)).getAttribute("text");
						  System.out.println("Prev Selected Bill Amount: "+optionValue);
						  WebElement myField = wbd.until(ExpectedConditions.presenceOfElementLocated(billAmt));
						  myField.click(); myField.clear(); myField.sendKeys(myData.get("amount"));
						  // again sending prev value ~
						  myField.clear(); myField.sendKeys(optionValue);
						  if(amtType.equalsIgnoreCase("credit") || amtType.equalsIgnoreCase("debit")) {
							  wbd.until(ExpectedConditions.presenceOfElementLocated(billAmtType)).click();
							  Thread.sleep(3000);
							  if(amtType.equalsIgnoreCase("credit")) wbd.until(ExpectedConditions.presenceOfElementLocated(creditAmt)).click();
							  else wbd.until(ExpectedConditions.presenceOfElementLocated(debitAmt)).click();
							  Thread.sleep(1000);
						  }
					  }
				  }else if(myOption.equalsIgnoreCase("ON ACCOUNT")) {
					  String optionValue = wbd.until(ExpectedConditions.presenceOfElementLocated(billType)).getAttribute("text");
					  System.out.println("Selected Bill Type: "+optionValue);
					  
					  // HERE BILL DUE DATE ACTS AS BILL AMOUNT ~
					  if(myData.containsKey("amount") && myData.get("amount")!=null && !myData.get("amount").isEmpty()) {
						  optionValue = wbd.until(ExpectedConditions.presenceOfElementLocated(billDueDt)).getAttribute("text");
						  System.out.println("Prev Selected Bill Amount: "+optionValue);
						  WebElement myField = wbd.until(ExpectedConditions.presenceOfElementLocated(billDueDt));
						  myField.click(); myField.clear(); myField.sendKeys(myData.get("amount"));
						  // again sending prev value ~
						  myField.clear(); myField.sendKeys(optionValue);
						  if(amtType.equalsIgnoreCase("credit") || amtType.equalsIgnoreCase("debit")) {
							  wbd.until(ExpectedConditions.presenceOfElementLocated(onAccBillType)).click();
							  Thread.sleep(3000);
							  if(amtType.equalsIgnoreCase("credit")) wbd.until(ExpectedConditions.presenceOfElementLocated(creditAmt)).click();
							  if(amtType.equalsIgnoreCase("debit")) wbd.until(ExpectedConditions.presenceOfElementLocated(debitAmt)).click();
							  Thread.sleep(1500);
						  }
					  }
				  }
				 // SAVE bILL wISE ~
			     wbd.until(ExpectedConditions.presenceOfElementLocated(saveButton)).click();
			  }catch(Exception noMatchFound) {
				  System.out.println("No Matching Option Available for: "+myOption);
				  wbd.until(ExpectedConditions.presenceOfElementLocated(billWiseDetailsClose)).click();
			  }
			   
		  }else System.out.println("Invalid FillBillWise Action: "+action);
		  
	  }catch(Exception e) {
		  pagelogger.info("Error happened in fillBillWiseDetails..."+ e);
		  wbd.until(ExpectedConditions.presenceOfElementLocated(billWiseDetailsClose)).click();
	  }
  }
  
  public void selectGstAndOtherLedgers(List <List<String>> myGsts) {
	  try {
		    // Gst and Other Ledgers opening and close ~
		     WebElement gstField = wbd.until(ExpectedConditions.presenceOfElementLocated(gstAndOtherLedgers)); 
			 gstField.click();
			 Thread.sleep(1000);
			 gstField = wbd.until(ExpectedConditions.presenceOfElementLocated(selectDutiesandTaxesClose));
			 gstField.click();
			 
			 // adding gsts ~
		     int gstDataSize = myGsts.size();
		 	 while(gstDataSize > 0) {	
		 		 List<String> gst = myGsts.get(myGsts.size()-gstDataSize);
		 	     gstField = wbd.until(ExpectedConditions.presenceOfElementLocated(gstAndOtherLedgers)); 
		 	     gstField.click();
		 	     Thread.sleep(1000);
		 	     gstField = wbd.until(ExpectedConditions.presenceOfElementLocated(searchDutiesandLedgers));
		 	     gstField.click(); gstField.clear(); gstField.sendKeys(gst.get(0));
		 	     Thread.sleep(1000);
		 	     List<WebElement> gstList = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(searchDutiesList));
		 	     gstList.stream().filter( option -> { 
		 			        	                      String name = option.getAttribute("content-desc"); 
		 			        	                      String [] nameContent = name.split("\n");
		 			        	                      name = nameContent[0].trim(); // gst name
		 			        	                      //String type = nameContent[1].trim(); // gst type
		 			        	                      return (!name.isEmpty()) && name.equalsIgnoreCase(gst.get(0)); //// case sensitive
		 	                                        }
		 	                             ).collect(Collectors.toList()).get(0).click();
		 	     //smallDelay ~
		 	     gstDataSize--;
		 	     Thread.sleep(1000); 
		    }
	 	    //dISPLAY Selected Gsts ~ selectedGstList  gstCr gstDr
	 	    Thread.sleep(1000);
	 	    String gstName = null;
	 	    List <WebElement> seletedGstList = null;
	 	    Map<String, Boolean> recGsts = new HashMap<String, Boolean>();
	 	    // gstType, Amt store ~
	 	    Map<String, String> gstTypeAmt = new HashMap<String, String>();
	 	    myGsts.stream().forEach(gstData -> gstTypeAmt.put(gstData.get(0),gstData.get(2)));
	 	    
		   while(true) {	
			     gstDataSize = myGsts.size();
		 		  try { // checking whether if all selectedGSTs are deleted then exit else continue rest
		 			 seletedGstList = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(selectedGstList));
		 	      }catch(Exception allGstsGone) {
		 			 System.out.println("No More Gsts Are Available...");
		 			 break;
		 		  }
		 	   String listLastElement = seletedGstList.get(seletedGstList.size()-1).findElements(By.xpath(".//android.view.View[@content-desc]")).get(0).getAttribute("content-desc").trim();
		 	   if(Boolean.TRUE.equals(recGsts.get(listLastElement))) break; // if read and done actions on all elements exit 
		 	   for(WebElement myOption : seletedGstList) {
		 		   List <WebElement> dpGstNames =  myOption.findElements(By.xpath(".//android.view.View[@content-desc]")); // contains gST name,gstType selectBox
		 		   gstName = dpGstNames.get(0).getAttribute("content-desc"); 
		 		   if(Boolean.TRUE.equals(recGsts.get(gstName))){ gstDataSize--; continue; }// if done actions on the current list then skip doing action(setting amt, type changing, delete) again 
		 		   List<String> gst = myGsts.get(myGsts.size() - gstDataSize--);
		 		   if(dpGstNames.size() > 1) {
		 			   gstName = dpGstNames.get(0).getAttribute("content-desc").trim();
		 			   pagelogger.info("Current GST_Type: "+gstName);
		 			   WebElement amtType = dpGstNames.get(1);
		 			   if(gst.get(1) !=null && gst.get(1) !="") {
		 				   amtType.click(); // opening the Type_dropdown window
		 				   Thread.sleep(3000); // delay must to render new UI changes (DOM)
		 				   if(gst.get(1).toLowerCase().equals("credit")) {
		 					   amtType = wbd.until(ExpectedConditions.presenceOfElementLocated(gstCr));
		 				   }else if(gst.get(1).toLowerCase().equals("debit")) {
		 					   amtType = wbd.until(ExpectedConditions.presenceOfElementLocated(gstDr));
		 				   }
		 				 amtType.click();
		 				 Thread.sleep(2000);
		 			   } 
		 		   }else {
		 			   gstName = dpGstNames.get(0).getAttribute("content-desc");
		 			   pagelogger.info("Current GST: "+gstName);
		 		   }
		 		   // enter amount value ~
		 		   WebElement amtInput = myOption.findElement(By.xpath(".//android.widget.EditText"));
		 		   amtInput.click(); amtInput.clear();amtInput.sendKeys(gstTypeAmt.get(gstName));
		 		   // Delete gst ~
		 		   if(gst.get(0).equalsIgnoreCase(gstName) && gst.get(3).equalsIgnoreCase("REMOVE")) { // case insensitive
		 			   amtInput = myOption.findElement(By.xpath(".//android.widget.ImageView"));
		 			   amtInput.click(); 
		 			   pagelogger.info("GST: "+ gst.get(0) +" has been deleted as per your request...");
		 			   Thread.sleep(2500);
		 			   break;
		 		   }
		 		  if(!recGsts.containsKey(gstName)) recGsts.put(gstName,true);
		 	   }
		   }
	  }catch(Exception e) {
		  pagelogger.info("Error happened in selectGstAndOtherLedgers..."+ e);
		  int height = driver.manage().window().getSize().height;
		  int width = driver.manage().window().getSize().width;
		  int xPoint = width / 2;
		  int yPoint = (int)(height * 0.4);  // near top //eg 0.3
		  myTap(xPoint, yPoint);
	  }
  }
  
  public void fillMore(List<String>consigneeData, List<String>buyerData, List<String>dispatchData, List<String>orderData,
		               List<String>ewayData, List<String> myNarrationData) {
	  boolean found = false;
	  // consignee details data ~
	  String myConsignee = consigneeData.get(0);
	  String myConsigneeAddress = consigneeData.get(1);
	  String myConsigneeCty = consigneeData.get(2);
	  String myConsigneeSt = consigneeData.get(3);
	  String myConsigneePostal = consigneeData.get(4);
	  String myConsigneeGstNo = consigneeData.get(5);
	  
	  // buyer details data ~
	  String myBuyer = buyerData.get(0);
	  String myBuyerAddress = buyerData.get(1);
	  String myBuyerCty = buyerData.get(2);
	  String myBuyerSt = buyerData.get(3);
	  String myBuyerPostal = buyerData.get(4);
	  String myBuyerPos = buyerData.get(5);
	  String myBuyerGstRegType = buyerData.get(6);
	  String myBuyerGstno = buyerData.get(7);
	  
	  
	  // dispatch details data ~
	  String myDispatchDt = dispatchData.get(0);
	  String myDispatchAction = dispatchData.get(1);
	  String myDispatchDelNote = dispatchData.get(2);
	  String myDispatchDocNo = dispatchData.get(3);
	  String myDispatchThrough = dispatchData.get(4);
	  String myDispatchDestiny = dispatchData.get(5);
	  String myDispatchBOL = dispatchData.get(6);
	  String myDispatchVecNo = dispatchData.get(7);
	  
	  // order details data ~
	  String myOrderDate = orderData.get(0); 
	  String myOrderDtAction = orderData.get(1);
	  String myOrderNo = orderData.get(2);
	  String myOrderMTOP = orderData.get(3); 
	  String myOrderOtherRef = orderData.get(4); 
	  String myOrderTOD = orderData.get(5);
	  
	  // eway bill data ~
	  boolean isEway = false;
	  String ewaySupplyType = "";
	  String myewayBillDate = "";
	  String myewayBillDtAction = "";
	  String myewaySubSupplyType ="";
	  String myewayDocumentType ="";
	  String myewayBillNo = "";
	  if(ewayData.size() > 0 && ewayData!=null) {
		  isEway = true;
		  ewaySupplyType = ewayData.get(0);
		  myewayBillDate = ewayData.get(1);
		  myewayBillDtAction = ewayData.get(2);
		  myewaySubSupplyType = ewayData.get(3); 
		  myewayDocumentType = ewayData.get(4);
		  myewayBillNo = ewayData.get(5);
	  }else System.out.println("E-Way Bill Section is not shown...");
	  
	  
	  // narration data ~ 
      String myNarration = myNarrationData.get(0);
	  String narrationAction = myNarrationData.get(1);
	 
	  
	  try {
	      // More ~
		  WebElement myField = wbd.until(ExpectedConditions.presenceOfElementLocated(more)); 
		  myField.click();
		  Thread.sleep(1000);
	      verticalSwipe(0.8f, 0.2f);
	      Thread.sleep(2000);
		  // Consignee Details ~ 
	      try {
			  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(consigneeDetails)); 
			  myField.click();
			  Thread.sleep(1000); 
			  
			  //consignee address ~
			  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(consigneeAddress)); 
			  myField.click(); myField.clear(); myField.sendKeys(myConsigneeAddress);
			  
			  //consignee country and consignee state ~
			  Thread.sleep(1000);
			  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(consigneeCountry)); 
			  myField.click();
			  Thread.sleep(1000);
			  List<Map.Entry<By, By>> commonStorage = new ArrayList<>();
		  	  commonStorage.add(new SimpleEntry<By,By>(consigneeCtyInput, consigneeCtyList));
		  	  commonStorage.add(new SimpleEntry<By,By>(consigneeStInput, consigneeStList));
		  	 
		  	  // Data ~
		  	  Queue<String> placeQueue = new ArrayDeque<>();
		  	  placeQueue.offer(myConsigneeCty);
		  	  placeQueue.offer(myConsigneeSt);
		  	  commonStorage.stream().forEach((entry)-> {
		  		  try {  
		  			  WebElement field = wbd.until(ExpectedConditions.presenceOfElementLocated(entry.getKey())); 
		  			  String myData = placeQueue.poll();
		  			  field.click(); field.clear(); field.sendKeys(myData);
		  			  List<WebElement> Avloptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(entry.getValue()));
		  			  for( WebElement option : Avloptions) {
		  				   String op_name = option.getAttribute("content-desc");
		  				   if(op_name.toLowerCase().equals(myData.toLowerCase())) { option.click(); break; }
		  			  }
		  	      Thread.sleep(1200);
		  		} catch (InterruptedException e) {
		  			e.printStackTrace();
		  		}
		  	  });
		  	  
		  	  //consignee ~ replaced from above nxt to address ~
			  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(consigneeInput)); 
			  myField.click(); myField.clear(); myField.sendKeys(myConsignee);
			  Thread.sleep(1000);
			  List<WebElement> myOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(consigneeList));
			  for(WebElement option : myOptions) {
				   String op_name = option.getAttribute("content-desc");
				   if(op_name.toLowerCase().equals(myConsignee.toLowerCase())) { option.click(); break; }
			  }
		  	  
		  	  //consignee postal ~
		  	  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(consigneePostal)); 
		  	  myField.click(); myField.clear(); myField.sendKeys(myConsigneePostal); 
		  	  // consignee gstin ~
		  	  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(consigneeGstUin)); 
		  	  myField.click(); myField.clear(); myField.sendKeys(myConsigneeGstNo);
		  	  //consignee save ~
		  	  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(consigneeSave)); 
		  	  myField.click();
		  	  Thread.sleep(1200);
	    }catch(Exception consigneeExp) {
	    	pagelogger.info("Error happened in fillMore > consigneeDetails... "+ consigneeExp);
	    	wbd.until(ExpectedConditions.presenceOfElementLocated(consigneeDetailsClose)).click();
	    } 
		// Buyer's Details ~ supplierDetails supplierDetailsClose supplierBuyerInput supplierAddress supplierCountry supplierState
	    By safeCloser = null;
	    try {
	    	String menu = "";
	    	By [] myLocs = null;
	    	try {
	    		  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(buyersDetails)); 
	    		  myField.click();
	    		  menu = "buyer";
	    		  safeCloser = buyersDetailsClose;
	    	}catch(Exception buyerSupplierConcluder) {
	    		  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(supplierDetails)); 
	    		  myField.click();
	    		  menu = "supplier";
	    		  safeCloser = supplierDetailsClose;
	    	}
	    	
	    	if(menu.equals("buyer")) {
	    		myLocs = new By[] {buyerInput, buyerAddress, buyerCountry, buyerState};
	    	}
	    	else if(menu.equals("supplier")) {
	    		myLocs = new By[] {supplierBuyerInput, supplierAddress, supplierCountry, supplierState};
	    	}else System.out.println("No Matchin Menu Found, So my locs is assigned to null...");
	    	
	  	  //buyer /supplier ~
	      Thread.sleep(1000);
	  	  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(myLocs[0])); 
		  myField.click(); myField.clear(); myField.sendKeys(myBuyer);
		  Thread.sleep(1000);
		  List<WebElement> myOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(buyerList));
		  for( WebElement option : myOptions) {
			   String op_name = option.getAttribute("content-desc");
			   if(op_name.toLowerCase().equals(myBuyer.toLowerCase())) { option.click(); break; }
		  }
		  // buyer/supplier address,postal code, gstin/uin ~
		  Map<By,String>updatingDatas = new HashMap<By,String>();
		  updatingDatas.put(myLocs[1], myBuyerAddress ); // 
		  updatingDatas.put(buyerPostal, myBuyerPostal); // 
		  updatingDatas.put(buyerGstUin, myBuyerGstno); //
		   
		  Set <Entry<By,String>> myPairs = updatingDatas.entrySet();
		  Iterator<Entry<By,String>> myIterable = myPairs.iterator();
		   
		  while(myIterable.hasNext()) {
			   Map.Entry<By,String> myEntries = (Map.Entry<By,String>) myIterable.next();
			   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(myEntries.getKey()));
			   myField.click(); myField.clear(); myField.sendKeys(myEntries.getValue());
		  }
		  //buyer country, state, place of supply ~
		  Queue<Map.Entry<By,By>> inputFields = new ArrayDeque<>();
		  inputFields.add(new SimpleEntry<By,By>(myLocs[2],buyerCtyInput));
		  inputFields.add(new SimpleEntry<By,By>(myLocs[3],buyerStInput));
		  inputFields.add(new SimpleEntry<By,By>(buyerPlaceOfSupply,buyerPlaceOfSupplyInput));
		  
		  Queue<Map.Entry<By,String>> ListDatas = new ArrayDeque<>();
		  ListDatas.add(new SimpleEntry<By,String>(buyerCtyList, myBuyerCty)); //
		  ListDatas.add(new SimpleEntry<By,String>(buyerStList, myBuyerSt)); //
		  ListDatas.add(new SimpleEntry<By,String>(buyerPlaceOfSupplyList, myBuyerPos)); //
		  
		  while(true) {
			  Thread.sleep(1200);
			  Map.Entry<By,By> fldIn = inputFields.poll();
			  Map.Entry<By,String> lstIn = ListDatas.poll();
			  if(fldIn == null && lstIn == null) { 
				  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(buyerGstRegType));
				  myField.click();
				  Thread.sleep(1200);
				  List <WebElement> allGstList = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(buyerGstRegList));
				  allGstList.stream().filter(gst -> {
					  String received = gst.getAttribute("content-desc");
					  return received != null && received.toLowerCase().equals(myBuyerGstRegType.toLowerCase()); // 
				  }).collect(Collectors.toList()).get(0).click();
				  Thread.sleep(1200);
				  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(buyerSave)); myField.click(); 
				  break;
			  }
			  //input ~
			  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(fldIn.getKey())); 	
			  myField.click();
			  Thread.sleep(1200);
			  //dpdown ~
			  myField = wbd.until(ExpectedConditions.presenceOfElementLocated(fldIn.getValue())); 
			  myField.click();myField.clear();myField.sendKeys(lstIn.getValue());
			  Thread.sleep(1200);
			  List<WebElement> shownList = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(lstIn.getKey())); 
			  for(WebElement place :shownList) {
				  String name = place.getAttribute("content-desc");
				  if(name.toLowerCase().equals(lstIn.getValue().toLowerCase())) { place.click(); break;}
			  }
			  try {
				  Thread.sleep(2000);
				  myField = driver.findElement(buyerSelectStClose); // 
				  if(myField.isDisplayed()) {
					  pagelogger.info("Buyer's Details Select State >> 'SHOWN'");
					     int height = driver.manage().window().getSize().height;
					     int width = driver.manage().window().getSize().width;
					     int xPoint = width / 2;
					     int yPoint = (int)(height * 0.4);  // near top //eg 0.3
					     myTap(xPoint, yPoint);
				  }
			  }catch(Exception innerExp) {
				  pagelogger.info("Buyer's Details Select State is not shown...");
			  }  
		  }
	    }catch(Exception buyerExp) {
	    	pagelogger.info("Error happened in fillMore > buyersDetails...");
	    	wbd.until(ExpectedConditions.presenceOfElementLocated(safeCloser)).click();
	    }
		// dispatch details ~
	    try {
		   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(dispatchDetails)); 
		   myField.click();
		   Thread.sleep(1000);
		   // dispatch details date ~
		   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(dispatchDeliveryNoteDate)); 
		   myField.click();
		   Thread.sleep(1000);
		   datePicker(myDispatchDt, myDispatchAction); //  
		   Thread.sleep(1000);
		   // dispatch details remaining fields ~
		   Map<By,String> dispatchFields = new HashMap<By,String>();
		   dispatchFields.put(dispatchDeliveryNote, myDispatchDelNote); //
		   dispatchFields.put(dispatchDocNo, myDispatchDocNo); // 
		   dispatchFields.put(dispatchThrough, myDispatchThrough ); //
		   dispatchFields.put(dispatchDestination, myDispatchDestiny); // 
		   dispatchFields.put(dispathBillofLading, myDispatchBOL); // 
		   dispatchFields.put(dispatchVehicleNo, myDispatchVecNo);  // 
		   
		   Set <Entry<By,String>> mySets = dispatchFields.entrySet();
		   Iterator<Entry<By,String>> myLooper = mySets.iterator();
		   
		   while(myLooper.hasNext()) {
			   Map.Entry<By,String> myEntries = (Map.Entry<By,String>) myLooper.next();
			   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(myEntries.getKey()));
			   myField.click(); myField.clear(); myField.sendKeys(myEntries.getValue());
		   }
		   //dispatch save ~
		   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(dispatchSave)); 
		   myField.click();
		   Thread.sleep(1000);	  
	    }catch(Exception disptExp) {
	    	pagelogger.info("Error happened in fillMore > dispatchDetails...");
	    	wbd.until(ExpectedConditions.presenceOfElementLocated(dispatchDetailsClose)).click();
	    }   
		//Order Details ~
	    try {
		   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(orderDetails)); 
		   myField.click();
		   Thread.sleep(1000);
		   // order details date ~
		   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(orderDetailsOrderDate)); 
		   myField.click();
		   Thread.sleep(1000);
		   datePicker(myOrderDate, myOrderDtAction);  // 
		   // order details remaining fields ~
		   Thread.sleep(1000);
		   Map<By,String> orderFields = new HashMap<By,String>();
		   orderFields.put(orderDetailsOrderNo, myOrderNo);  //  
		   orderFields.put(orderDetailsMTOP, myOrderMTOP);// 
		   orderFields.put(orderDetailsOtherRef, myOrderOtherRef); //
		   orderFields.put(orderDetailsTOD, myOrderTOD); //
		   
		   Set <Entry<By,String>> myFieldContents = orderFields.entrySet();
		   Iterator<Entry<By,String>> myRepeater = myFieldContents.iterator();
		   
		   while(myRepeater.hasNext()) {
			   Map.Entry<By,String> myEntries = (Map.Entry<By,String>) myRepeater.next();
			   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(myEntries.getKey()));
			   myField.click(); myField.clear(); myField.sendKeys(myEntries.getValue());
		   }
		   //order details save ~
		   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(orderDetailsSave)); 
		   myField.click();
		   Thread.sleep(1000);
	    }catch(Exception orderDtExp) {
	    	pagelogger.info("Error happened in fillMore > orderDetails...");
	    	wbd.until(ExpectedConditions.presenceOfElementLocated(orderDetailsClose)).click();
	    }
	    //eway Bill Details ~
	    try {
		   if(isEway){
			   //supplyType ~
			   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(ewayBillDetails)); 
			   myField.click();
			   if(ewaySupplyType.toLowerCase().equals("outward")) myField = wbd.until(ExpectedConditions.presenceOfElementLocated(ewayBillOutwardRadio)); 
			   else if(ewaySupplyType.toLowerCase().equals("inward")) myField = wbd.until(ExpectedConditions.presenceOfElementLocated(ewayBillInwardRadio)); 
			   myField.click();
			   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(ewayBillDate)); 
			   myField.click();
			   Thread.sleep(1000);
			   // bill date ~
			   datePicker(myewayBillDate, myewayBillDtAction); // 
			   Thread.sleep(1000);
			   // ewaybill subSupplyType, billDocType ~
			   Queue<Map.Entry<By,By>> ewayFields = new ArrayDeque<>();
			   ewayFields.add(new SimpleEntry<By,By>(ewaySubSupplyType, ewaySubSupplyTypeList));
			   ewayFields.add(new SimpleEntry<By,By>(ewayBillDocType, ewayBillDocTypeList));
			   Queue<String> ewayTypeData = new ArrayDeque<>();
			   ewayTypeData.add(myewaySubSupplyType); // 
			   ewayTypeData.add(myewayDocumentType); // 
			   found = false;
			   while(!found) {
				   Map.Entry<By,By> inputEntries = ewayFields.poll();
				   String fieldData = ewayTypeData.poll();
				   if(inputEntries!=null && fieldData!=null) {
					   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(inputEntries.getKey())); 
					   myField.click();
					   Thread.sleep(1200);
					   List<WebElement> myChoices= wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(inputEntries.getValue())); 
					   myField = myChoices.stream().filter( option -> { return option.getAttribute("content-desc").equals(fieldData);}).collect(Collectors.toList()).get(0);
					   myField.click(); 
				   }else found = true;
			   }
			   Thread.sleep(1000);
			   //ewayBill no
			   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(ewayBillNo)); 
			   myField.click();myField.clear(); myField.sendKeys(myewayBillNo); //
			   //ewaybill save
			   myField = wbd.until(ExpectedConditions.presenceOfElementLocated(ewayBillSave));  
			   myField.click();
			   Thread.sleep(1000);
			   verticalSwipe(0.8f, 0.3f);
			   Thread.sleep(1000);
		   }
	    }catch(Exception ewayExp) {
	    	pagelogger.info("Error happened in fillMore > ewayBillDetails...");
	    	wbd.until(ExpectedConditions.presenceOfElementLocated(ewayBillDetailsClose)).click();
	    }
		// Narration ~
		myField = wbd.until(ExpectedConditions.presenceOfElementLocated(narration)); 
		myField.click();
		Thread.sleep(1000);
		//narration text box 
		myField = wbd.until(ExpectedConditions.presenceOfElementLocated(narrationInput)); 
		myField.click();myField.clear();myField.sendKeys(myNarration); //
		// narration close 
		if(narrationAction.equalsIgnoreCase("Remove")) { 
			 Thread.sleep(1500);
			 myField = wbd.until(ExpectedConditions.presenceOfElementLocated(narrationClose)); 
			 myField.click();
		} 
	  }catch(Exception e) {
		  pagelogger.info("Error happened in fillMore..."+ e);
	  }
   }
  
  public boolean checkItemSection(String myBackEntry, String myVoucher, String myParty, String myLedger, Map<String, Boolean> myItems) {
	  boolean found = false;
	  try {
		  //selecting voucher 
		  selectBackEntry(myBackEntry.toLowerCase());
		  Thread.sleep(1200);
          //voucher Type ~
		  selectVoucherType(myVoucher);
       	  Thread.sleep(1500);
       	  // party ~
       	  selectParty(myParty);
       	  Thread.sleep(1000);
       	  // ledger ~
       	  selectLedger(myLedger);
       	  Thread.sleep(1000);
	      // multi-item add at one time ~
       	  WebElement itemSection = wbd.until(ExpectedConditions.presenceOfElementLocated(items)); // item section ~
	      itemSection.click();
	      Thread.sleep(2000); 
	      itemSection = wbd.until(ExpectedConditions.presenceOfElementLocated(searchItems)); // item search box ~
	      itemSection.click();
	      itemSection.sendKeys("tESTSEARCH...");
	      itemSection.clear();
	      int viewedItemCount=1; 
	      String sameItem = "";
	      int itemRow = 1; //***
	      List<String> SelectedItems = new ArrayList<String>(); // to store selected items
	      while(true) {
		      Thread.sleep(1500); 
		      List<WebElement> availableItems =  wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemsList));
		      if(availableItems.size() < 1) break;
		      String curLastItem = availableItems.get(availableItems.size()-1)
  		                           .findElement(By.xpath(".//android.view.View[@content-desc]/android.view.View[@content-desc]"))
  		                           .getAttribute("content-desc");
		  
		      // when reached last stop searching
		      System.out.println("is same ?: "+ curLastItem +"=="+ sameItem); //...
		      if(curLastItem.equals(sameItem)) break;
		        // checkin ~
		       	 for(WebElement item : availableItems) {
		       		 int itemCol = 2; //***
		       		 WebElement itemName = item.findElement(By.xpath(".//android.view.View[@content-desc]/android.view.View[@content-desc]"));
		       		 String itemContent = itemName.getAttribute("content-desc").trim();
		       		 System.out.println(itemContent);
		       		 viewedItemCount++;
		       		 if(myItems.containsKey(itemContent)) {
		       			 // gettin index of the item in xl.
		       			 System.out.println("Gone through item: "+itemContent);
		       			 itemRow = ExcelUtils.getRowIndexByCellValue(xlSheetPath, "Sheet1", itemContent, 1);
		       			 found = true;
		       			 Boolean disCoveredItem = myItems.get(itemContent);
		       			 if(!disCoveredItem) {
		       				 List<WebElement> inputs = item.findElements(By.xpath(".//android.widget.EditText"));
			       			 // GETTIN ITEM RATE, QTY ~
		       				 String iRATE = ExcelUtils.getCellData(xlSheetPath, "Sheet1", itemRow, itemCol++);
		       				 String iQTY = ExcelUtils.getCellData(xlSheetPath, "Sheet1", itemRow, itemCol++);
		       				 System.out.println("My Rate:"+ iRATE +"Qty:"+ iQTY);
		       			     // rate
			       			 inputs.get(0).click(); inputs.get(0).clear(); inputs.get(0).sendKeys(iRATE);
			       			 // quantity
			       			 inputs.get(1).click(); inputs.get(1).clear(); inputs.get(1).sendKeys(iQTY);
			           		 SelectedItems.add(itemContent);
			           		 myItems.put(itemContent, true); // once found, done changes in rate and qty mark it as true
			           		 break;
		       			 }
		       		 }
		       	 }	
		       	
		       	// SWIPE IN TO CHECK WITH MORE ITEMS ~
		       	System.out.println("myViewcount: "+ viewedItemCount); //...
		       	if(viewedItemCount > availableItems.size()) {
		       		   System.out.println("SWIPED#####"); //...
		       	       // prev.list last element ~
		   		       sameItem = availableItems.get(availableItems.size()-1)
		   	  		              .findElement(By.xpath(".//android.view.View[@content-desc]/android.view.View[@content-desc]"))
		   	  		              .getAttribute("content-desc");
		   		       
			    	   WebElement CurrentfirstOption = availableItems.get(0);
	    			   WebElement CurrentlastOption = availableItems.get(availableItems.size()-1);
	    			   
	   			       int ElementLoc_1 = CurrentfirstOption.getLocation().getY() + CurrentfirstOption.getSize().getHeight(); // current list 1st element 
	   			       int ElementLoc_2 = CurrentlastOption.getLocation().getY();   // current list last element
	   			     
	   			       // location calc ~
	   			       int deviceHeight = driver.manage().window().getSize().height;
	   		           float from = (float) ElementLoc_2 / deviceHeight;
	   		           float to = (float) ElementLoc_1 / deviceHeight;
	   				   verticalSwipe(from, to); //0.9f 0.4f //swipe up
	   				   viewedItemCount = 1;
	   				  
	    		  }
	       }
	      // dISPLAY ADDED ITEMS ~
	      pagelogger.info("ITEM'S ADDED ARE: "+SelectedItems);
	      
	      // items added view ~
	      String ItemDetails = wbd.until(ExpectedConditions.presenceOfElementLocated(itemsQtyAmt)).getAttribute("content-desc");
	      String [] detailedView  = ItemDetails.split("\n");
	      System.out.println(detailedView[0]+ " "+ detailedView[1] + " "+detailedView[2]+detailedView[3]+detailedView[4]);
	      //                    Items          +      Total Qty       +                 Total Amount
	      // save the added items ~
	      if(found) { // atleast one item have added to the list then
	    	  WebElement ADDTOLIST = wbd.until(ExpectedConditions.presenceOfElementLocated(addItem));
	    	  ADDTOLIST.click();
	      }else { 
	    	  int height = driver.manage().window().getSize().height;
	 	      int width = driver.manage().window().getSize().width;
	 	      int xPoint = width / 2;
	 	      int yPoint = (int)(height * 0.2);  // near top //eg 0.3
	 	      myTap(xPoint, yPoint);
	      }
    	  // hit Back ~
	      Thread.sleep(1000);
    	  wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(myBackEntry))).click();
    	  return found=true;
	  }catch(Exception e) {
		  pagelogger.info("Error happened in checkItemSection... "+ e);
	      int height = driver.manage().window().getSize().height;
		  int width = driver.manage().window().getSize().width;
		  int xPoint = width / 2;
		  int yPoint = (int)(height * 0.2);  // near top //eg 0.3
		  myTap(xPoint, yPoint);
		  return found;
	  }
   }
  
  //<<<<< RECEIPT,PAYMENT METHODS ~
  
   public void createReceiptPayment(String backEntry,String voucherType, String party, 
		                            Queue<Map.Entry<String,String>> billDatas, Queue<Map.Entry<String,String>> editBills, List<String>tranAct, 
		                            List<SimpleEntry<Boolean, String>> tranActUpdates, String insNum, String myDate, String myNarration) {
	   try {
		 myReport = new ReportsLocator(driver);
		 selectVoucherType(voucherType); 
		 selectParty(party);
		 
		 String overAllAmt = billDatas.stream().map(Map.Entry::getValue).mapToInt(Integer::parseInt).sum()+"";
		 Thread.sleep(1000);
		 WebElement input = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptAmtInput));
		 input.click(); input.clear(); input.sendKeys(overAllAmt);
		 Thread.sleep(1000);
		 pagelogger.info("YOUR PROVIDED AMOUNT: "+overAllAmt);
		 // setting bills
		 pendingBillsSetter("ADD", 3, addPendingBills, addPendingBillsList, addButton, billDatas);
         Thread.sleep(1000);
		 // edit bills
		 pendingBillsSetter("EDIT", 2, pendingBillsEdit, updatePendingBillsList, updateButton, editBills);
		 // show added pending Bills ~ 
		 Thread.sleep(1000);
		 List<WebElement> myAddedBills = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(addedPendingBillsList));
		 myAddedBills.stream().forEach(bill -> {String billContent = bill.getAttribute("content-desc").trim(); System.out.println(billContent);});
		 verticalSwipe(0.8f, 0.2f); //swipe up
		 Thread.sleep(1000);
		 // selecting transaction type ~
		 selectTransactionType(tranAct.get(0), tranAct.get(1), tranAct.get(2), tranAct.get(3), tranAct.get(4));
		 //selectTransactionType("CASH","CASH","", "","Ins200");
		 
		 verticalSwipe(0.8f, 0.2f); //swipe up
		 Thread.sleep(1000);
		 // edit transaction type ~
		 if(tranAct.get(0).equalsIgnoreCase("EFUNDTRANSFER")) myDate = null;
		 updateTransaction(tranActUpdates.get(0), 
				           tranActUpdates.get(1),
				           insNum,
				           myDate
				          );
		 //narration ~
		 Thread.sleep(1000);
		 WebElement narrationInput = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptNarration));
		 narrationInput.click(); narrationInput.clear(); narrationInput.sendKeys(myNarration);
		 
		 // create Voucher ~ 
		 Thread.sleep(1000);
		 wbd.until(ExpectedConditions.presenceOfElementLocated(createVoucher)).click();
		 
		 // if popup shows !
		 Thread.sleep(2000);
		 try {
			 wbd.until(ExpectedConditions.presenceOfElementLocated(receiptOnAccBal));
			 String onAccBalMessage = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptOnAccBalContent)).getAttribute("content-desc").trim();
			 System.out.println("DISPLAYED ON ACC MESSAGE: "+onAccBalMessage);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(onAccCreate)).click();
			 Thread.sleep(1000); 
		 }catch(Exception e) {
			 pagelogger.info("On Account Balance PopUp Not Shown...");
		 }
		  //myVouchersBack ......
		  Thread.sleep(2000);
		  Runtime.getRuntime().exec("adb shell monkey -p com.finlitetech.livekeeping -c android.intent.category.LAUNCHER 1");
		  //Runtime.getRuntime().exec("adb shell am start -n com.finlitetech.livekeeping/com.finlitetech.livekeeping_mvvm.MainActivity");
		  Thread.sleep(1500);
		  wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfViewBack)).click();
		  Thread.sleep(1000);
		  wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))).click(); 
	   }catch(Exception e) {
		   pagelogger.info("Error happened in createReceiptPayment... "+ e);
		   try {
			   Thread.sleep(1000);
			   wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(backEntry))).click();
		   }catch(Exception inner) { pagelogger.info(backEntry+" Back Button is not visible.."); }
	   }
   }
   
   public ArrayList<String> createReceiptPaymentMandatory(String backEntry,String voucherType, String party, String overAllAmt, String transActionType,
		                                                  String ledgerType, String myBank, String myChequeDate, String instNumber, String myNarration) {
	   myReport = new ReportsLocator(driver);
	   try {	
		     financialYearSelector("01 Apr 25 - 31 Mar 26", true); // duration_of_timeline, future
	         // proceeding to fill receipt ~
		     Thread.sleep(1500);
		     selectBackEntry(backEntry); //Quotation
		     Thread.sleep(2000);
			 selectVoucherType(voucherType); 
			 selectParty(party);
			 Thread.sleep(1000);
			 WebElement input = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptAmtInput));
			 input.click(); input.clear(); input.sendKeys(overAllAmt);
			 Thread.sleep(1000);
			 pagelogger.info("YOUR PROVIDED AMOUNT: "+overAllAmt);
			 Thread.sleep(1000);
			 selectTransactionType(transActionType, ledgerType, myBank, myChequeDate, instNumber);
			 Thread.sleep(1000);
			 WebElement narrationInput = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptNarration));
			 narrationInput.click(); narrationInput.clear(); narrationInput.sendKeys(myNarration);
			 
			 // to make the elements in view ~
			 int height = driver.manage().window().getSize().height;
			 int width = driver.manage().window().getSize().width;
			 int xPoint = width / 2;
			 int yPoint = (int)(height * 0.2);  // near top //eg 0.3
			 myTap(xPoint, yPoint);
			 Thread.sleep(500);
			 verticalSwipe(0.3f,0.8f);
			 Thread.sleep(1000);
			 // getting voucher info ~ //currentVoucherType currentPartyName voucherPdfNoAfterCreation receiptAmtInput
			 Thread.sleep(1000);
			 ArrayList<String> VOUCHER_INFO = getFilledReceiptPaymentDetails(currentPartyName,voucherPdfNoAfterCreation,receiptAmtInput,currentVoucherType);
			 // create Voucher ~ 
			 Thread.sleep(1000);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(createVoucher)).click();
			 
			 Thread.sleep(2000);
			 Runtime.getRuntime().exec("adb shell monkey -p com.finlitetech.livekeeping -c android.intent.category.LAUNCHER 1");
			 Thread.sleep(1000);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfViewBack)).click();
			 Thread.sleep(1000);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))).click(); 
			 
			 return VOUCHER_INFO;
	   }catch(Exception e) {
		   pagelogger.info("Error happened in createReceiptMandatory... "+e);
		   try {
			   Thread.sleep(1000);
			   wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(backEntry))).click();
		   }catch(Exception inner) { pagelogger.info(backEntry+" Back Button is not visible.."); }
		   
		   return null;
	   }
   }
   
  private void pendingBillsSetter(String choice, int billCount, By billButton, By myOptionList, By saveButton, Queue<Map.Entry<String,String>> billDatas) { 
	   WebElement input = null; choice = choice.toLowerCase().trim();
	   try {
		   // checking Add Pending Bills in shown ~
		   try {
			   input = wbd.until(ExpectedConditions.presenceOfElementLocated(billButton));
			   input.click();
			   if(choice.equals("add")) pagelogger.info("Add Pending bills Button is Shown...");
			   if(choice.equals("edit")) pagelogger.info("Edit Pending bills Button is Shown...");
		   }catch(Exception e) {
			   if(choice.equals("add")) pagelogger.info("ADD PENDING BILLS NOT DISPLAYED...");
			   if(choice.equals("edit")) pagelogger.info("EDIT PENDING BILLS NOT DISPLAYED...");
		   }
		   Thread.sleep(1000);
		   String pbillsAddedAmount = wbd.until(ExpectedConditions.presenceOfElementLocated(addPendingBillsAmt)).getAttribute("text").trim();
		   pagelogger.info("PENDING BILLS AMOUNT: "+pbillsAddedAmount);
		   
		   boolean scroll = false;
		   int viewBills = 1;
		   String prevContent = "";
		   List <WebElement> Bills = null;
		   while(!scroll) {
			    if(viewBills > 2) {
			    	viewBills = 1;
			    	 WebElement CurrentfirstOption = Bills.get(0);
	    			   WebElement CurrentlastOption = Bills.get(Bills.size()-1);
	    			   
	   			       int ElementLoc_1 = CurrentfirstOption.getLocation().getY() + CurrentfirstOption.getSize().getHeight() /2; // current list 1st element 
	   			       int ElementLoc_2 = CurrentlastOption.getLocation().getY() + CurrentlastOption.getSize().getHeight() /2;  // current list last element
	   			     
	   			       // location calc ~
	   			       int deviceHeight = driver.manage().window().getSize().height;
	   		           float from = (float) ElementLoc_2 / deviceHeight;
	   		           float to = (float) ElementLoc_1 / deviceHeight;
	   				   verticalSwipe(from, to); //0.9f 0.4f //swipe up
	   				   Thread.sleep(2000);
	   				   System.out.println("Swiped..."+ viewBills);
			    }
			    
			    try {
			    	Bills = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myOptionList));
	  			}catch(Exception e) {
	  				System.out.println("NO PENDING LIST OF BILLS ..."); 
	  				wbd.until(ExpectedConditions.presenceOfElementLocated(addPendingBillsClose)).click();
	  				break; //***
	  			}
	  			
	  			String curListLastOption = Bills.get(Bills.size()-1).getAttribute("content-desc");
	  			// if same then immediately break ~
	  			if(curListLastOption.equals(prevContent)) {scroll = true; break;}
	  			// get the list last item after read it ~
	  			prevContent = Bills.get(Bills.size()-1).getAttribute("content-desc");
			    for(WebElement myBill : Bills) {
			       viewBills++;
			       if(billCount == 0) {scroll = true; break;}
			       Thread.sleep(1000);
				   input = myBill.findElement(addPendingAmtInput);
			       if(!input.getAttribute("text").isEmpty()) continue;
			       Thread.sleep(1000);
			       String amtValue = "";
			       Map.Entry<String,String> dataSet = billDatas.poll();
			       if(dataSet.getKey().toLowerCase().equals("agst ref")) { 
			    	   WebElement radio = myBill.findElement(addPendingBillsAgstRef);
			    	   if(!radio.isSelected()) {
			    		   radio.click();
			    		   System.out.println("> clicked agst ref <");
			    	   }
                       amtValue = dataSet.getValue();
                   }
			       if(dataSet.getKey().toLowerCase().equals("new ref")) { 
			    	   WebElement radio = myBill.findElement(addPendingBillsNewRef);
			    	   if(!radio.isSelected()) {
			    		   radio.click();
			    		   System.out.println("> clicked new ref <");
			    	   }
			    	   amtValue = dataSet.getValue();
			       }
			       input.click(); input.clear(); input.sendKeys(amtValue);
			       billCount--;
			    }  
		    }
		   String onAccount = wbd.until(ExpectedConditions.presenceOfElementLocated(addPendingOnAcc)).getAttribute("content-desc").trim().replaceAll("\n", "");
		   String TotalAmount = wbd.until(ExpectedConditions.presenceOfElementLocated(addPendingTotalAmt)).getAttribute("content-desc").trim().replaceAll("\n", "");
		   System.out.println("Add Pending Bills >>> On Account:"+onAccount+ " TotalAmount: "+TotalAmount);
		  if(scroll) { 
			  wbd.until(ExpectedConditions.presenceOfElementLocated(saveButton)).click();
		  }
	   }catch(Exception e) {
		   try {
			   Thread.sleep(1000);
			   if(choice.equals("add")) wbd.until(ExpectedConditions.presenceOfElementLocated(addPendingBillsClose)).click();
			   if(choice.equals("edit")) wbd.until(ExpectedConditions.presenceOfElementLocated(updatePendingBillsClose)).click();
		   }catch(Exception inner) {
			   pagelogger.info("Pending Bills Close Button is not visible/enabled...");
		   }
		   pagelogger.info("Error happened in setAmtAndPendingBills... "+ e);
		   pagelogger.info("Error happened in pendingBillsSetter... "+ e);
	  }
   }
    private void selectTransactionType(String myTransaction, String ledgerType, String myBank, String myChequeDate, String instNumber) {
    	boolean ledgerError = true;
    	boolean bankError = true;
		try { 
			  switchTransactionType(myTransaction);
			  Thread.sleep(1000);
			  verticalSwipe(0.8f, 0.2f); //swipe up
			  Thread.sleep(1000);
			     /*cash chequeDD others eFundTransfer receiptLedgerType receiptSelectLedgerInput receiptSelectLedgerList receiptAddedLedgerType
				  *receiptBankDetailsAdd receiptBankDetailsClose receiptBankDetailsCheckDate receiptSelectBank receiptBankListInput 
				  *receiptBankListInputClear receiptBankListAvlBanks receiptBankDetailsInsNo receiptBankDetailsEdit 
				  *receiptAddedBankDetailsDelete saveButton receiptNarration
				  * */
			  // Bank Details ~
			  if(myTransaction.toUpperCase().equals("CHEQUEDD") || myTransaction.toUpperCase().equals("OTHERS") || myTransaction.toUpperCase().equals("EFUNDTRANSFER")) {
				  clickBy(receiptBankDetailsAdd);
				  Thread.sleep(1000);
				  By optionSwitch_1 = null;
				  By optionSwitch_2 = null;
				  if(myTransaction.toUpperCase().equals("EFUNDTRANSFER")) {
					  optionSwitch_1 = receiptBankDetailsCheckDate; // acts as selectBank
					  optionSwitch_2 = receiptSelectBank;           // acts as ins input
				  }else if(myTransaction.toUpperCase().equals("CHEQUEDD") || myTransaction.toUpperCase().equals("OTHERS")){
					  clickBy(receiptBankDetailsCheckDate);
					  datePicker(myChequeDate, "OK"); // becos efund transfer does not have date input
					  optionSwitch_1 = receiptSelectBank; 
					  optionSwitch_2 = receiptBankDetailsInsNo;
				  }else System.out.println("<<INVALID TRANSACTION_TYPE: "+myTransaction);
			      
				  // bank details ~
				  Thread.sleep(1000);
				  wbd.until(ExpectedConditions.presenceOfElementLocated(optionSwitch_1)).click();
				  Thread.sleep(1000);
				  WebElement Bankinput = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptBankListInput));
				  clickWebElement(Bankinput);Bankinput.clear(); Bankinput.sendKeys(myBank);
				  Thread.sleep(1000);
				  List<WebElement> bankOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(receiptBankListAvlBanks));
				  bankOptions.stream().filter(option -> option.getAttribute("content-desc")
						                                       .toLowerCase().equals(myBank.toLowerCase()))
				                                               .collect(Collectors.toList()).get(0).click();
				  
				  // ins no ~
				  Thread.sleep(1000);
				  WebElement insNo = wbd.until(ExpectedConditions.presenceOfElementLocated(optionSwitch_2));
				  clickWebElement(insNo); insNo.clear(); insNo.sendKeys(instNumber);
				  Thread.sleep(1000);
				  wbd.until(ExpectedConditions.presenceOfElementLocated(saveButton)).click(); // updateButton 
				  bankError= false;
			  }
			  // Ledger Type ~
			  clickBy(receiptLedgerType);
			  Thread.sleep(1000); //clickWebElement 
			  WebElement input = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptSelectLedgerInput));
			  clickWebElement(input); input.clear(); input.sendKeys(ledgerType);
			  Thread.sleep(1000);
			  List<WebElement> ledgerOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(receiptSelectLedgerList));
			  ledgerOptions.stream().filter(option -> option.getAttribute("content-desc")
					                                         .toLowerCase().equals(ledgerType.toLowerCase()))
			                                                 .collect(Collectors.toList()).get(0).click();
			  ledgerError= false; 
			  			  
	    }catch(Exception e) {
			  pagelogger.info("Error Happened in selectTransactionType... "+ e);
			  if(ledgerError) {
				  int height = driver.manage().window().getSize().height;
				  int width = driver.manage().window().getSize().width;
				  int xPoint = width / 2;
				  int yPoint = (int)(height * 0.1);  // near top //eg 0.3
				  myTap(xPoint, yPoint);
			  }
			  if(bankError) clickBy(receiptBankDetailsClose);
		}
    }
    
    private void updateTransaction(Map.Entry<Boolean, String> ledgerDetails, Map.Entry<Boolean, String> bankDetails, String insNum,String myChequeDate) {
    	boolean ledgerError = true;
    	boolean bankError = true;
    	try {
    		// bank details remover ~
    		if(!bankDetails.getKey() && bankDetails !=null) {
    			 try {
    				 lgDW.until(ExpectedConditions.presenceOfElementLocated(receiptAddedBankDetailsDelete)).click();
    			 }catch(Exception addedBankDetailsDeleteNotShown) {
    				 System.out.println("Prev added bank details delete(Cross) not shown...");
    			 }
    	    }
    		// edit bank details ~
    		if(bankDetails.getKey() && bankDetails !=null) {
    			  Thread.sleep(1000);
				  wbd.until(ExpectedConditions.presenceOfElementLocated(receiptBankDetailsEdit)).click();
				  Thread.sleep(1000);
				  By optionSwitch_1 = null;
				  By optionSwitch_2 = null;
				  if(myChequeDate !=null && !myChequeDate.isEmpty()) {
					  wbd.until(ExpectedConditions.presenceOfElementLocated(receiptBankDetailsCheckDate)).click();
					  datePicker(myChequeDate, "OK"); // becos efund transfer does not have date input
					  optionSwitch_1 = receiptSelectBank; 
					  optionSwitch_2 = receiptBankDetailsInsNo;
				  }else {
					  optionSwitch_1 = receiptBankDetailsCheckDate;
					  optionSwitch_2 = receiptSelectBank;
				  }
				  // bank details ~
				  Thread.sleep(1000);
				  wbd.until(ExpectedConditions.presenceOfElementLocated(optionSwitch_1)).click();
				  Thread.sleep(1000);
				  WebElement bankInput = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptBankListInput));
				  bankInput.click(); bankInput.clear(); bankInput.sendKeys(bankDetails.getValue());
				  Thread.sleep(1500);
				  List<WebElement> bankList  = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(receiptBankListAvlBanks));
				  bankList.stream()
				               .filter(ledger-> ledger.getAttribute("content-desc").trim().toLowerCase().contains(bankDetails.getValue().toLowerCase()))
				                                                                          .collect(Collectors.toList()).get(0).click();
				  // instrument no ~
				  Thread.sleep(1000);
				  WebElement insNo = wbd.until(ExpectedConditions.presenceOfElementLocated(optionSwitch_2));
				  clickWebElement(insNo); insNo.clear(); insNo.sendKeys(insNum);
				  Thread.sleep(1500);
				  wbd.until(ExpectedConditions.presenceOfElementLocated(updateButton)).click();
				  
				  bankError = false;
    		}
            // edit ledger ~
    		if(ledgerDetails.getKey() && ledgerDetails!=null){
				  Thread.sleep(1000);
				  WebElement addedLedger = null;
				  try {
					  addedLedger = lgDW.until(ExpectedConditions.presenceOfElementLocated(receiptAddedLedgerType));
				  }catch(Exception addedLedgerNotShown) {
					  addedLedger = lgDW.until(ExpectedConditions.presenceOfElementLocated(receiptLedgerType));
				  }
				  if(addedLedger!=null) {
					  addedLedger.click();
					  Thread.sleep(1000);
					  addedLedger = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptSelectLedgerInput));
					  addedLedger.click(); addedLedger.clear(); addedLedger.sendKeys(ledgerDetails.getValue());
					  Thread.sleep(1500);
					  List<WebElement> ledgerChoices  = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(receiptSelectLedgerList));
					  ledgerChoices.stream()
					               .filter(ledger-> ledger.getAttribute("content-desc").trim().toLowerCase().contains(ledgerDetails.getValue().toLowerCase()))
					                                                                                        .collect(Collectors.toList()).get(0).click();	
					  ledgerError = false;
				  }
			}
    	}catch(Exception e) {
    		pagelogger.info("Error Happened in updateTransaction..."+ e);
    		if(ledgerError) {
				  int height = driver.manage().window().getSize().height;
				  int width = driver.manage().window().getSize().width;
				  int xPoint = width / 2;
				  int yPoint = (int)(height * 0.1);  // near top //eg 0.3
				  myTap(xPoint, yPoint);
			  }
			  if(bankError) clickBy(receiptBankDetailsClose);
    	}
    }
    
    private void prevSelectedLedgerName() {
    	 try {
  		       // show prev.ledgerType ~ just to show prev selected ledger type ~
			   Thread.sleep(1000);
			   WebElement addedLedger = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptAddedLedgerType));
			   String prevAddedLedgerType = addedLedger.getAttribute("content-desc").trim();
			   System.out.println("Previously Added LedgerType: "+prevAddedLedgerType);
  		 }catch(Exception noLedgerAdded) {
  			 System.out.println("No Ledger was added Earlier...");
  		 }
    }
    
    //currentVoucherType currentPartyName voucherPdfNoAfterCreation receiptAmtInput
    public ArrayList<String> getFilledReceiptPaymentDetails(By VNAME, By VNODATE, By VGROSSAMT, By VTYPE){
	    String voucher_number ="";
	    String voucher_date ="";
	    String voucher_name ="";
	    String voucher_amount ="";
	    String voucherType = "";
	    String voucher_Status = "";
	    ArrayList<String> voucherInfo = new ArrayList<String>();  
	   try {
		    //getting voucher details ~
		   try {
			   voucher_name = wbd.until(ExpectedConditions.presenceOfElementLocated(VNAME)).getAttribute("text"); 
		   }catch(Exception inter) {
			   System.out.println("unable to get the party name...");
		   }
		    
		    String vocNoDate = wbd.until(ExpectedConditions.presenceOfElementLocated(VNODATE)).getAttribute("content-desc"); 
		    String [] vocNoContent = vocNoDate.split("\n");
		    voucher_number = vocNoContent[0];
		    voucher_date = vocNoContent[1];
		    //verticalSwipe(0.8f,0.2f);
		    //Thread.sleep(1500);
		    voucher_amount = wbd.until(ExpectedConditions.presenceOfElementLocated(VGROSSAMT)).getAttribute("text"); 
		       
		    voucher_Status = "Not Synced";
		    voucherType = wbd.until(ExpectedConditions.presenceOfElementLocated(VTYPE)).getAttribute("content-desc"); 
		    String [] nameContent = voucherType.split(" ");
		    voucherType = nameContent[1];
		    // adding to collection ~
		    voucherInfo.add(voucher_name);
		    voucherInfo.add(voucher_Status);
		    voucherInfo.add(voucher_date);
		    voucherInfo.add(voucher_amount);
		    voucherInfo.add(voucherType);
		    voucherInfo.add(voucher_number);
		     
		    return voucherInfo;

	   }catch(Exception e) {
		   pagelogger.info("Error happened in getFilledVoucherDetails..."+ e);
		   return null;
	   }
   }
    
    public ArrayList<String> updateReceiptPayment(String overAllAmt, Queue<Map.Entry<String,String>> AddbillDatas, 
    	                                          String pBillsAction, String myTransaction, List<SimpleEntry<Boolean, String>> tranActUpdates, String myNarration, String insNum, String myDate){
    	myReport = new ReportsLocator(driver);
    	try {
    		 String vocDate = myDate;
    		 Thread.sleep(1000);
    		 // Amount ~
			 WebElement input = wbd.until(ExpectedConditions.presenceOfElementLocated(updateReceiptAmt));
			 input.click(); input.clear(); input.sendKeys(overAllAmt);
			 Thread.sleep(1000);
			 pagelogger.info("YOUR PROVIDED AMOUNT: "+overAllAmt);
			 Thread.sleep(1000);
			 int xPoint = wbd.until(ExpectedConditions.presenceOfElementLocated(addPendingBills)).getLocation().getX()-250;
	         int yPoint = wbd.until(ExpectedConditions.presenceOfElementLocated(addPendingBills)).getLocation().getY();
	    	 myTap(xPoint, yPoint);
			 Thread.sleep(1000);
			 prevSelectedLedgerName();
			 Thread.sleep(1000);
			 switchTransactionType(myTransaction);
			 Thread.sleep(1000);
			 verticalSwipe(0.7f, 0.3f); //swipe up
			 Thread.sleep(1000);
			 // edit transaction type ~ 
			 if(myTransaction.toLowerCase().equals("efundtransfer") || myTransaction.toLowerCase().equals("cash")) myDate = null; // becos efund transfer does not have date input
			 updateTransaction(tranActUpdates.get(0), 
					           tranActUpdates.get(1),
					           insNum,
					           myDate
					          );
			 Thread.sleep(1000); 
			 WebElement narrationInput = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptNarration));
			 narrationInput.click(); narrationInput.clear(); narrationInput.sendKeys(myNarration);
			 Thread.sleep(1000);
			 // Add pending bills ~
			 if(AddbillDatas!=null && AddbillDatas.size() > 0) {
				 if(pBillsAction.toLowerCase().equals("add")) pendingBillsSetter("ADD", AddbillDatas.size(), addPendingBills, addPendingBillsList, addButton, AddbillDatas);
				 if(pBillsAction.toLowerCase().equals("edit")) pendingBillsSetter("EDIT", AddbillDatas.size(), pendingBillsEdit, updatePendingBillsList, updateButton, AddbillDatas);
				 // displaying added / edited bills ~
				 List<WebElement> myAddedBills = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(addedPendingBillsList));
				 myAddedBills.stream().forEach(bill -> {String billContent = bill.getAttribute("content-desc").trim(); System.out.println(billContent);});
				 verticalSwipe(0.7f, 0.3f); //swipe up
			 }else System.out.println("SKIPPING TO ADD PENDING BILLS");
			 
			 Thread.sleep(1000);
			 verticalSwipe(0.3f, 0.7f);
			 Thread.sleep(1000);
			 verticalSwipe(0.3f, 0.7f);
			 Thread.sleep(1500);
			 
			 // voucher details pencil icon ~ // voucherDetailsClose voucherDateInput updRepPencilIcone saveButton
			 boolean pencilIconClicked = false; 
			 try {
				 Thread.sleep(1000);
				 wbd.until(ExpectedConditions.presenceOfElementLocated(updRepPencilIcone)).click();
				 pencilIconClicked = true;
				 Thread.sleep(1000);
				 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDateInput)).click();
				 Thread.sleep(1000);
				 datePicker(vocDate, "OK");
				 Thread.sleep(1000);
				 wbd.until(ExpectedConditions.presenceOfElementLocated(saveButton)).click();
			 }catch(Exception exVocDetails) {
				 if(pencilIconClicked) wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDetailsClose)).click();
				 pagelogger.info("Error happened in when updating voucherDetails...");
			 }
			 
			 // getting voucher details ~ updateReceiptAmt updRepVoucherType updRepPartyName voucherPdfNoAfterCreation  updateVocType
			 Thread.sleep(1000);
			 ArrayList<String> VOUCHER_INFO = getFilledReceiptPaymentDetails(updRepPartyName,voucherPdfNoAfterCreation,updateReceiptAmt,updateVocType);
			 
			 // update Button ~
			 Thread.sleep(1500);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(updateButton)).click();
			 
			 Thread.sleep(1000);
			 try {
				 String Header = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptOnAccBal)).getAttribute("content-desc");
				 String mainMessage = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptOnAccBalContent)).getAttribute("content-desc");
				 System.out.println("HEADER: "+ Header);
				 System.out.println("MSG DESCRIP: "+ mainMessage);
				 wbd.until(ExpectedConditions.presenceOfElementLocated(onAccUpdate)).click();
				 
			 }catch(Exception inner) {
				 System.out.println("On Account Balance Popup in not shown...");
			 }
			 
			 Thread.sleep(2000);
			 Runtime.getRuntime().exec("adb shell monkey -p com.finlitetech.livekeeping -c android.intent.category.LAUNCHER 1");
			 Thread.sleep(1000);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherPdfViewBack)).click();
			 Thread.sleep(1000);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))).click();
			 
			 return VOUCHER_INFO;
			 
    	}catch(Exception e) {
    		 pagelogger.info("Error happened in updateReceiptPayment..."+ e);
    		 try {
    			 Thread.sleep(1000);
    			 wbd.until(ExpectedConditions.presenceOfElementLocated(updateVoucherBack)).click(); 
    			 Thread.sleep(1000);
    			 wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))).click();
    		 }catch(Exception inner) {
    			 pagelogger.info("Update Receipt/Payment Back Button is not found...");
    		 }
    		return null;
    	}
    }
    
    private void switchTransactionType(String myTransaction) {
    	By myOption = null;
		try {
			  switch(myTransaction.toLowerCase()) { // cash chequeDD others eFundTransfer
			    case "cash" :  {myOption=cash; break;}
			    case "chequedd" : {myOption=chequeDD; break;}
			    case "others" : {myOption=others; break;}
			    case "efundtransfer" : {myOption=eFundTransfer; break;}
			    default : pagelogger.info("Incorrect Transaction type: "+myTransaction);
			  }
			  Thread.sleep(1000);
			  clickBy(myOption);
		}catch(Exception e) {
			 pagelogger.info("Error happened in switchTransactionType..."+e);
		}
    }  
    
   public boolean checkVoucherTypePartyAmount(String voucherName, String voucherTypeName, String partyName, String amount) {
    	boolean found = false;
    	try {
        	 List <String> receivedDatas = new ArrayList<>();
    			selectBackEntry(voucherName.toLowerCase());
    			Thread.sleep(1200);
    			boolean isVoucherType = true;
    			List< Map.Entry<By,By> > myBackEntry = new ArrayList<>();
    			// checking first input is voucherType or ledger ~
    	        WebElement firstInput = wbd.until(ExpectedConditions.presenceOfElementLocated(voucherTypeInput)); // here, voucherType Loc acts as first input field in voucher creation ~
    	        firstInput.click(); firstInput.clear();
    		    Thread.sleep(1000);
    			String firstOption = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(voucherTypeList)).get(0).getAttribute("content-desc"); // if voucherList might be party list or not so checkin...
    			if(firstOption.toLowerCase().trim().equals("create new party")) {
    				isVoucherType = false;
    				receivedDatas.add(partyName);
    				receivedDatas.add(amount);
    		    	myBackEntry.add(new SimpleEntry<By,By>(voucherTypeInput, voucherTypeList)); // locs acts as party, partylist respectively
    		    	myBackEntry.add(new SimpleEntry<By,By>(partyNameInput, partyList));         // locs acts as ledger, ledgerlist respectively
    				System.out.println("The Company you have selected doesn't have voucher_types for BackEntry: "+voucherName);
    			}else {
    				receivedDatas.add(voucherTypeName);
    				receivedDatas.add(partyName);
    				receivedDatas.add(amount);
    				myBackEntry.add(new SimpleEntry<By,By>(voucherTypeInput, voucherTypeList));
    				myBackEntry.add(new SimpleEntry<By,By>(partyNameInput, partyList));
    		    	myBackEntry.add(new SimpleEntry<By,By>(ledgerNameInput, ledgerList));
    			}
    	    	// Validating when voucherType is not selected checking party, ledger input is enabled or not...
    	    	AtomicInteger index = new AtomicInteger(0); // track iteration inside lamda
    	    	AtomicBoolean vouTypeAvailable = new AtomicBoolean(isVoucherType); // use global boolean inside lamda using iteration 
    	    	myBackEntry.stream().forEach( option-> {
    	    		int i = index.getAndIncrement();
    	    		boolean seen = false;
    	    		try {
    	    			Thread.sleep(2000);
    	    			if(i==0 && vouTypeAvailable.get()){
    	    				//clearing default voucherType ~
    	    				driver.findElement(By.xpath("//android.widget.EditText[@text]//android.view.View[1]")).click(); // voucherType section clear button
    	    				WebElement voucherField = wbd.until(ExpectedConditions.presenceOfElementLocated(option.getKey()));
    	    				voucherField.click();
    	    				Thread.sleep(1200);
    	    				seen = (voucherField.isEnabled() && voucherField.isDisplayed()); // both should
    	    				sa_Validator.assertEquals(seen, true); // assertion
    	    				return; // skip this iteration
    	    			}
    	    			WebElement field = driver.findElement(option.getKey());
    	    			seen = (!field.isEnabled() && !field.isDisplayed()); // both shouldn't
    	    			sa_Validator.assertEquals(seen, true); // assertion
    	    		}catch(Exception e) {
    	    			pagelogger.info("party / ledger Not shown as expected...");
    	    			sa_Validator.assertFalse(seen);
    	    		}
    	    		
    	    	});
    	     // reading all the options from all inputs ~  
    	     boolean isAmountField = false;
    	     for(int i=0; i < myBackEntry.size(); i++) {
    	    	 String fieldName = "";
    	    	 if(isVoucherType) {
  	    		      if(i==0) fieldName = "voucher_type"; else if(i==1) fieldName = "party";  else if(i==2) isAmountField = true;
  	    	      }else {
  	    		      if(i==0) fieldName = "party"; else if(i==1) isAmountField = true;
  	    	      }
    	    	   Map.Entry<By,By> fieldLoc = myBackEntry.get(i);
    	    	   String inputData = receivedDatas.get(i);
    	    	   WebElement inputField = wbd.until(ExpectedConditions.presenceOfElementLocated(fieldLoc.getKey()));  
    	    	   inputField.click(); inputField.clear();
    	    	   if(isAmountField) { // if amount field reached ~
    	    		   inputField.sendKeys(receivedDatas.get(i));
    	    		   if(inputField.getAttribute("text").trim().equals(receivedDatas.get(i))) System.out.println("Provided Data to Amt field is same as received from Amt input...");
    	    		   else System.out.println("Provided Data to Amt field is not same as received from Amt input...");
    	    		   break;
    	    	   }
    	    	   inputField.sendKeys(receivedDatas.get(i).charAt(0)+""); inputField.clear();
    	    	   Thread.sleep(2000);
    	    	   List<WebElement> fieldOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(fieldLoc.getValue())); 
    	    	   
    	    	   System.out.println("Options available for input field: "+ fieldName);
    	    	   String prevLast = "";
    	    	   while(true) {
    	    		   Thread.sleep(1500);
    	    		   if(prevLast.equals(fieldOptions.get(fieldOptions.size()-1).getAttribute("content-desc"))) break;
    	    		   fieldOptions.stream().forEach(option ->{
    		    		   String vName = option.getAttribute("content-desc");
    			           System.out.println(vName);
    		    	   });
    	    		   
    	    		   prevLast = fieldOptions.get(fieldOptions.size()-1).getAttribute("content-desc");
    	    		   if(fieldOptions.size() > 10) {
    	    			   //swipeElementVertical(fieldOptions.get(9), "up");
    	    			   WebElement CurrentfirstOption = fieldOptions.get(0);
    	    			   WebElement CurrentlastOption = fieldOptions.get(fieldOptions.size()-1);
    	   			       int ElementLoc_1 = CurrentfirstOption.getLocation().getY() + CurrentfirstOption.getSize().getHeight(); // current list 1st element 
    	   			       int ElementLoc_2 = CurrentlastOption.getLocation().getY() + CurrentlastOption.getSize().getHeight();   // current list last element
    	   			     
    	   			       // location calc ~
    	   			       int deviceHeight = driver.manage().window().getSize().height;
    	   		           float from = (float) ElementLoc_2 / deviceHeight;
    	   		           float to = (float) ElementLoc_1 / deviceHeight;
    	   				   verticalSwipe(from, to); //0.9f 0.4f //swipe up
    	    			   Thread.sleep(2000);
    	    			   fieldOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(fieldLoc.getValue())); 
    	    		   }
    	    	   }
    	    	   // selecting current input field with option, to enable further inputs ~
    	    	   inputField.sendKeys(inputData); 
    	    	   Thread.sleep(1500);
    	    	   fieldOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(fieldLoc.getValue())); 
    	    	   List<WebElement> receivedList = fieldOptions.stream().filter(option -> {
    	    		                                         String text = option.getAttribute("content-desc");
    	    		                                         String[] optionContent = text.split("\n");
    	    		                                         return optionContent[0].toLowerCase().equals(inputData.toLowerCase());
    	    		                                      }
    	    	                                ).collect(Collectors.toList());
    	    	   
    	    	  if(receivedList.size() < 1) System.out.println("no matching drop_down option found for your inputData: "+inputData+" for input_field: "+fieldName);
    	    	  else receivedList.get(0).click();
    	      }
    	     // asserting ~
    	     sa_Validator.assertAll("STATUS OF VoucherType,Party,Ledger");
    	     // VOUCHER BACK BUTTON ~						    
    	     WebElement voucherBackButton = wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(voucherName)));  
    	     voucherBackButton.click();
    	     found = true;
    	     return found;
    	   
    	}catch(Exception e) {
    		pagelogger.info("Error happened in checkVoucherTypePartyAmount..."+e);
    		wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(voucherName))).click();
	    	return found;
    	}
    }
   
   public boolean checkTransactionType(String voucherName, String voucherType, String party, String overAllAmt, List<String> transOptions, String ledgerType, String myChequeDate, String bankName, String bankInsNo, String myNarration) {
	   boolean bankError = true;
	   boolean ledgerError = true;
	   boolean validated = false;
	   try {
		    myItemLocs = new ItemsLocator(driver);
			selectBackEntry(voucherName.toLowerCase());
			Thread.sleep(1200);
			
		    //select voucher, party, amt
			selectVoucherType(voucherType); 
			Thread.sleep(1000);
			selectParty(party);
			Thread.sleep(1000);
			WebElement input = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptAmtInput));
			input.click(); input.clear(); input.sendKeys(overAllAmt);
			Thread.sleep(1000);
			pagelogger.info("YOUR PROVIDED AMOUNT: "+overAllAmt);
			Thread.sleep(1000);
			//
			for(String myTransAct : transOptions) {
				Thread.sleep(1000);
				switchTransactionType(myTransAct);
				bankError = true;
				ledgerError = true;
				
			    if(myTransAct.toUpperCase().equals("CHEQUEDD") || myTransAct.toUpperCase().equals("OTHERS") || myTransAct.toUpperCase().equals("EFUNDTRANSFER")) {
					// edit bank details ~
		    		Thread.sleep(1000);
					wbd.until(ExpectedConditions.presenceOfElementLocated(receiptBankDetailsAdd)).click();
				    Thread.sleep(1000);
				    By optionSwitch_1 = null;
				    By optionSwitch_2 = null;
					if(myTransAct.toUpperCase().equals("EFUNDTRANSFER")) {
						 optionSwitch_1 = receiptBankDetailsCheckDate; // acts as selectBank
					     optionSwitch_2 = receiptSelectBank;           // acts as ins input
					}else if(myTransAct.toUpperCase().equals("CHEQUEDD") || myTransAct.toUpperCase().equals("OTHERS")){
						 wbd.until(ExpectedConditions.presenceOfElementLocated(receiptBankDetailsCheckDate)).click();
						 datePicker(myChequeDate, "OK"); // becos efund transfer does not have date input
					     optionSwitch_1 = receiptSelectBank; optionSwitch_2 = receiptBankDetailsInsNo;
					}else System.out.println("<<INVALID TRANSACTION_TYPE: "+myTransAct);
					
				    // BECOS THIS FUNC IS NOT AVAIL FOR PAYEMNT > CHEQUEDD~
					if(voucherName.equalsIgnoreCase("PAYMENT") && myTransAct.equalsIgnoreCase("CHEQUEDD")) optionSwitch_2 = receiptSelectBank;
					else{
						// show banks ~
						Thread.sleep(1000);
						WebElement bankOption = wbd.until(ExpectedConditions.presenceOfElementLocated(optionSwitch_1));
						bankOption.click();
						Thread.sleep(1000);
						List<String> shownBanks = myItemLocs.ListScroller(10, receiptBankListAvlBanks, "");
						shownBanks.stream().forEach(System.out :: println);
					  
						WebElement bankInput = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptBankListInput));
						bankInput.click(); bankInput.clear(); bankInput.sendKeys(bankName);
						Thread.sleep(1000);
						List<WebElement> bankList  = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(receiptBankListAvlBanks));
						bankList.stream().filter(ledger-> ledger.getAttribute("content-desc").trim().toLowerCase().contains(bankName.toLowerCase()))
							                                                                        .collect(Collectors.toList()).get(0).click();
						Thread.sleep(1500);
					}
					
				    // instrument no ~
					WebElement insNo = wbd.until(ExpectedConditions.presenceOfElementLocated(optionSwitch_2));
				    clickWebElement(insNo); insNo.clear(); my_action.sendKeys(insNo, bankInsNo).perform();
				    Thread.sleep(1000);
				    wbd.until(ExpectedConditions.presenceOfElementLocated(saveButton)).click();
						  
					bankError = false;
			    }
			    
				// Show Ledger Type ~
				Thread.sleep(1000);
				clickBy(receiptLedgerType);
				Thread.sleep(1000);
				List<String> shownLedgers = myItemLocs.ListScroller(5, receiptSelectLedgerList, "");
				shownLedgers.stream().forEach(System.out :: println);
				  
				// Select Ledger Type ~
				Thread.sleep(1000);
				AtomicReference<String> profileName = new AtomicReference<>(ledgerType); // LEDGER TYPE IS CHANGING FOR CASH ~
				if(myTransAct.toLowerCase().equals("cash")) profileName.set("CASH");; // is selecting cash ledger ~
				
				input = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptSelectLedgerInput));
				clickWebElement(input); input.clear(); input.sendKeys(profileName.get());
				Thread.sleep(1000);
				List<WebElement> ledgerOptions = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(receiptSelectLedgerList));
				ledgerOptions.stream().filter(option -> option.getAttribute("content-desc")
						                                         .toLowerCase().equals(profileName.get().toLowerCase()))
				                                                 .collect(Collectors.toList()).get(0).click();
				ledgerError= false; 
				
				if(myTransAct.toLowerCase().equals("cash")) continue; // if ledger type is cash, then bank edit button will not be available;
				// removing selected bank ~ 
				Thread.sleep(1000);
				wbd.until(ExpectedConditions.presenceOfElementLocated(receiptAddedBankDetailsDelete)).click();

			}
			
		    // Voucher Details ~
			 boolean pencilIconClicked = false; 
			 try {
				 Thread.sleep(1000);
				 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherEditPencilIcon)).click();
				 pencilIconClicked = true;
				 Thread.sleep(1000);
				 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDateInput)).click();
				 Thread.sleep(1000);
				 datePicker(myChequeDate, "OK");
				 Thread.sleep(1000);
				 wbd.until(ExpectedConditions.presenceOfElementLocated(saveButton)).click();
			 }catch(Exception exVocDetails) {
				 if(pencilIconClicked) wbd.until(ExpectedConditions.presenceOfElementLocated(voucherDetailsClose)).click();
				 pagelogger.info("Error happened in when updating voucherDetails...");
			 }
			 
			// Narration ~ 
			Thread.sleep(1000);
			input = wbd.until(ExpectedConditions.presenceOfElementLocated(receiptNarration));
			input.click(); input.clear(); input.sendKeys(myNarration);
			
			// Hitting Backs ~
			Thread.sleep(1000);
			wbd.until(ExpectedConditions.presenceOfElementLocated(getVoucherBackButton(voucherName))).click();
			validated  = true; // make validated tag
	   }catch(Exception e) {
		   pagelogger.info("Error happened in checkTransactionType..."+e);
		   if(ledgerError) {
				  int height = driver.manage().window().getSize().height;
				  int width = driver.manage().window().getSize().width;
				  int xPoint = width / 2;
				  int yPoint = (int)(height * 0.1);  // near top //eg 0.3
				  myTap(xPoint, yPoint);
		   }
		  if(bankError) clickBy(receiptBankDetailsClose);
	   }
	  return validated;
   }
   
   
   public Map<String,Integer> readAndCountVocStatus(String myStatusOption) {
		boolean found = false;
		myReport = new ReportsLocator(driver);
		// voucher status ~ 
		Map<String,Integer> syncStatus = new HashMap<String,Integer>();
		                    syncStatus.put("sync completed", 0);
		                    syncStatus.put("not synced", 0);
		                    syncStatus.put("deleted", 0);
		                    syncStatus.put("rejected", 0);
		 try {
		    Thread.sleep(1000);
			// status selection slider ~
			if(myStatusOption !="" && myStatusOption !=null) {
				// selection slider ~
				  if(myStatusOption.toLowerCase().equals("deleted") || myStatusOption.toLowerCase().equals("rejected")) {
					  WebElement section = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("cancelled")));
					  WebElement pendingOption = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("pending")));
					  Point pendLoc = pendingOption.getLocation();
					  my_action.dragAndDropBy(section, - pendLoc.getX(), pendLoc.getY()).perform(); // move ny section to where pending option resides~
				  }
				  WebElement myOption = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getStatus(myStatusOption)));
				  myOption.click();
			}
			// checking no voucher msg displayed or not ~
			 try {
				 WebElement noVoucherMsg = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("noVoucherFoundMsg")));
				 if(noVoucherMsg.isDisplayed()) {
					 String message = noVoucherMsg.getAttribute("content-desc");
					 pagelogger.info("Message: "+ message);
					 pagelogger.info("No Vouchers Found...");
					 
					 // closing My Vouchers page ~
					 WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
					 backButton.click();
					 Thread.sleep(1000);
					 return syncStatus;
				 }
			 }catch(Exception noVoucherFound) {
				 pagelogger.info("Vouchers available in status_section: "+ myStatusOption);
			 }
			  // reading vouchers ~
			  Set<String> printVouchers = new HashSet<String>();  // used only for print when isRead , storing in HashSet to remove duplicates 
			  List<WebElement> createdVouchers = new ArrayList<WebElement>();
			  WebElement prevListLast = null;
			  int viewCount = 0;
			  while(!found) {
				      // swiping if more vouchers ~
				      if(viewCount++ > createdVouchers.size()) {
				  
				    	   WebElement CurrentfirstOption = createdVouchers.get(0);
		    			   WebElement CurrentlastOption = createdVouchers.get(createdVouchers.size()-1);
		    			   
		   			       int ElementLoc_1 = CurrentfirstOption.getLocation().getY() + CurrentfirstOption.getSize().getHeight(); // current list 1st element 
		   			       int ElementLoc_2 = CurrentlastOption.getLocation().getY() + CurrentlastOption.getSize().getHeight();   // current list last element
		   			     
		   			       // location calc ~
		   			       int deviceHeight = driver.manage().window().getSize().height;
		   		           float from = (float) ElementLoc_2 / deviceHeight;
		   		           float to = (float) ElementLoc_1 / deviceHeight;
		   				   verticalSwipe(from, to); //0.9f 0.4f //swipe up
		   				   viewCount = 1;
		    			   Thread.sleep(2000);
		    		  }
				   // exit after reading all vouchers ~
				   try {
	   				   createdVouchers = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myReport.getReportPageLocs("createdVouchersList"))); 
	   				   WebElement currListLast= createdVouchers.get(createdVouchers.size()-1);
	   				   if( prevListLast !=null  &&  prevListLast.getAttribute("content-desc").equals(currListLast.getAttribute("content-desc"))) {
	   					  System.out.println("Total available Voucher: "+printVouchers.size());
	   			          
	   					  // printing vouchers ~
                          System.out.println("TOTAL VOUCHERS UNDER: "+myStatusOption);
	 				      printVouchers.stream().forEach(System.out :: println);
	 				      found = true;
	 				    
	   					  // hittin backs~
	   					  WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
	   				      backButton.click();
	   				      Thread.sleep(1000);
						  break; // if not found...
					   }
	   			   }catch(Exception e) {
	   				   pagelogger.info("No Elements were found within timeOut...; availabel created Vouchers List: "+ createdVouchers);
	   				   //e.printStackTrace();
	   			   }
			    // reading vouchers from current viewList    		
		        for(WebElement voucher : createdVouchers) {
					  String vContent = voucher.getAttribute("content-desc");
					  String [] splitedVocContent  = vContent.split("\n");
					  String VOC_NAME = splitedVocContent[0].trim();
					  String VOC_STATUS = splitedVocContent[1].trim();
					  String VOC_DATE = splitedVocContent[3].trim();
					  String VOC_AMT = splitedVocContent[5].replaceAll(",", "").trim();
					  String VOC_TYPE = splitedVocContent[6].trim();
					  String VOC_NO = splitedVocContent[7].trim();
					  
					  printVouchers.add(Arrays.toString(splitedVocContent));	
					  
					  //counting n.of vouchers bearing with respective status...     
					  switch(VOC_STATUS.toLowerCase()) { //
					     case "sync completed" : { syncStatus.put("sync completed", syncStatus.get("sync completed")+1); break; }
					     case "not synced" : { syncStatus.put("not synced", syncStatus.get("not synced")+1); break; }
					     case "deleted" : { syncStatus.put("deleted", syncStatus.get("deleted")+1); break; }
					     case "rejected" : { syncStatus.put("rejected", syncStatus.get("rejected")+1); break; }
					     
					     default : System.out.println("Mismatched sync status found: "+VOC_STATUS);
					  }
				   viewCount++;
				}
				// getin prevList last voc element ~
				prevListLast = createdVouchers.get(createdVouchers.size()-1);  
		    } 
		    
	   }catch(Exception e) {
			try {
				  Thread.sleep(500);
				  pagelogger.info("Error happened in readVoucher...");
				  WebElement backButton = wbd.until(ExpectedConditions.presenceOfElementLocated(myReport.getReportPageLocs("myVouchersBack"))); 
				  backButton.click();
				  e.printStackTrace();
			}catch(Exception inner) {
				 pagelogger.info("Error happened in readVoucher of catch block...");
				 inner.printStackTrace();
			}
	   }
		return syncStatus;
    }
   
   // finYearDuration prevFinYearBtn nxtFinYearBtn selectDateClose durationList startDate endDate confirmBtn
   public void changeFinYearDuration(String myDuration, String mySDate, String myEDate) {
	   boolean isCustomDate = false;
	   try {
		   wbd.until(ExpectedConditions.presenceOfElementLocated(finYearDuration)).click(); 
		   Thread.sleep(1000);
		   List<WebElement> allDurations = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(durationList)); 
		   try {
			   WebElement RAD_OPTION = allDurations.stream().filter(duration -> duration.getAttribute("content-desc").toLowerCase()
                                       .contains(myDuration.toLowerCase())).collect(Collectors.toList()).get(0);
			   
			   System.out.println("SELECTED TYPE OF DURATION: "+RAD_OPTION.getAttribute("content-desc"));
			   RAD_OPTION.click();
			   if(myDuration.equalsIgnoreCase("custom range")) {
				   isCustomDate = true;
				   if(!mySDate.isEmpty() || mySDate!=null) {
					   WebElement sdate = wbd.until(ExpectedConditions.presenceOfElementLocated(startDate));
					   System.out.println("Previous Selected Date: "+sdate.getAttribute("text"));
					   sdate.click();
					   Thread.sleep(1000);
					   datePicker(mySDate, "OK"); //"15 November 2025"
					   System.out.println("After Selected Date: "+sdate.getAttribute("text"));
				   }
				   if(!myEDate.isEmpty() || myEDate!=null) {
					   WebElement edate = wbd.until(ExpectedConditions.presenceOfElementLocated(endDate));
					   System.out.println("Previous Selected Date: "+edate.getAttribute("text"));
					   edate.click();
					   Thread.sleep(1000);
					   datePicker(myEDate, "OK");
					   System.out.println("After Selected Date: "+edate.getAttribute("text"));
				   }
				   Thread.sleep(1500);
				   wbd.until(ExpectedConditions.presenceOfElementLocated(confirmBtn)).click(); 
			   }
		   }catch(Exception noMatchDuration) {
			   System.out.println("No Matching Duration Found For: "+myDuration);
			   if(isCustomDate) {
				   int height = driver.manage().window().getSize().height;
				   int width = driver.manage().window().getSize().width;
				   int xPoint = width / 2;
				   int yPoint = (int)(height * 0.3);
				   myTap(xPoint, yPoint);
			   }
			   wbd.until(ExpectedConditions.presenceOfElementLocated(selectDateClose)).click();
		   }
	   }catch(Exception e) {
		   pagelogger.info("Error happened in changeFinYearDuration...");
		   e.printStackTrace();
	   }
   }
   
   public void chooseCompany(String myCompany) {
	   try {
		    Thread.sleep(1000);
			verticalSwipe(0.8f,0.2f);
			selectfromMyCompanies(myCompany,false,"");
			comNotSyncedMsgClose();
			Thread.sleep(1500);
	   }catch(Exception e) {
		   pagelogger.info("Error happened in chooseCompany...");
		   e.printStackTrace();
	   }
   }
}    


    