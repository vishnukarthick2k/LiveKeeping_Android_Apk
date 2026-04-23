package tests;

import java.awt.AWTException;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utilities.ExcelUtils;
import utilities.ExtentReportListener;
import utilities.Transformer;

@Listeners({ExtentReportListener.class, Transformer.class})
public class SalesTest extends BaseTest{
     static String VOC_NO ="";
     static String VOC_NAME ="";
     static String VOC_DATE ="";
     static String VOC_AMOUNT ="";
     static String VOC_STATUS ="";
     static String VOC_TYPE = "";
     static List<String> VOC_ITEMS = null;
     
	   @Test(priority=0, groups="functional")
	   public void createSalesVoucherFillingAllFields () throws InterruptedException, AWTException {
		  try {
			   testlogger.info("verify company test..");
			   myPage.justSearch("vishnu");
			   Thread.sleep(2000);
			   myPage.verticalSwipe(0.8f,0.2f);
			   myPage.selectfromMyCompanies(my_prop_Reader.myCompanyName(),false,"");
			   myPage.comNotSyncedMsgClose();
			   myPage.financialYearSelector("01 Apr 25 - 31 Mar 26", true); // duration_of_timeline, future-true; past-false;	
			   Thread.sleep(2000);
			   myPage.selectBackEntry("Sales"); //Quotation
			   Thread.sleep(2000);
			   //myPage.proto("Sales","Sunrise Clinic", "Sales Item Wise");
			   //more >> subfields >> data ~
	           int targetVoucherIdx = ExcelUtils.getRowIndexByCellValue(xlfile,"voucherInfo","Sales", 0); // searching the sales
	           // Get in voc info ~
	           String voucher = ExcelUtils.getCellData(xlfile, "voucherInfo", targetVoucherIdx, 0);
	           String party = ExcelUtils.getCellData(xlfile, "voucherInfo", targetVoucherIdx, 1);
	           String ledger = ExcelUtils.getCellData(xlfile, "voucherInfo", targetVoucherIdx, 2);
	           String refType = ExcelUtils.getCellData(xlfile, "voucherInfo", targetVoucherIdx, 3);
	           String refNo = ExcelUtils.getCellData(xlfile, "voucherInfo", targetVoucherIdx, 4);
	           String refDate = ExcelUtils.getCellData(xlfile, "voucherInfo", targetVoucherIdx, 5);
	           String refDateAction = ExcelUtils.getCellData(xlfile, "voucherInfo", targetVoucherIdx, 6);
	           
	           List<String> refData = new ArrayList<String>(List.of(refType,refNo,refDate,refDateAction));
	           
	           // items >
	           List<List<String>> itemList = ExcelUtils.getSimilarDataList(xlfile,"myItems","Sales",0,3);
	           
	           // itemData >
	           List<List<String>> updItms = ExcelUtils.getSimilarDataList(xlfile,"myItems","Sales",0,2);
	           List<Map.Entry<String,String>> itemData = new ArrayList< Map.Entry<String,String> >();
	           
	           // storing the updating item as map collection w.r.t updatingItems method ~
	           updItms.stream().forEach(x-> {
	        	   itemData.add(new SimpleEntry<String,String>(x.get(0), x.get(1)));
	           });
	           Map.Entry<List<Map.Entry<String, String>>, String> itemPkg = new SimpleEntry<>(itemData, "Sales");
	           
	           // gstData >
	           List<List<String>> gstDetails = ExcelUtils.getSimilarDataList(xlfile,"gstData","Sales",0,4);
	           
	           // consigneeData >
	           List<String> consigneeData = ExcelUtils.getDataList(xlfile,"consignee","Sales",0,6);
	           
	           // buyerData >
	           List<String> buyerData = ExcelUtils.getDataList(xlfile,"buyer","Sales",0,8);
	           
	           // dispatchData >
	           List<String> dispatchData = ExcelUtils.getDataList(xlfile,"dispatch","Sales",0,8);
	           
	           // orderData >
	           List<String> orderData = ExcelUtils.getDataList(xlfile,"order","Sales",0,6);
	           
	           // ewayData >
	           List<String> ewayData = ExcelUtils.getDataList(xlfile,"eway","Sales",0,6);
	           
	           // narrationData >
	           List<String> myNarrationData = ExcelUtils.getDataList(xlfile,"narration","Sales",0,2);
	           
	           // voucherDetails > 
	           List<String> vocDetails = ExcelUtils.getDataList(xlfile,"voucherDetails","Sales",0,6);
	           // removing empty fields ~
	           vocDetails = vocDetails.stream().filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
	           
	           // Add Bill ~
	           List<Object> billCollection = ExcelUtils.makeBillData(xlfile,"addBill","Sales",0,5);
	        
	           @SuppressWarnings("unchecked")
			   Map<String, String> addBillDatas = (Map<String, String>) billCollection.get(0);
	           @SuppressWarnings("unchecked")
			   List<String> addBillType = (List<String>) billCollection.get(1);
	          
	           // Update Bill ~
	           billCollection = ExcelUtils.makeBillData(xlfile,"updateBill","Sales",0,5);
		        
	           @SuppressWarnings("unchecked")
			   Map<String, String> updBillDatas = (Map<String, String>) billCollection.get(0);
	           @SuppressWarnings("unchecked")
			   List<String> updBillType = (List<String>) billCollection.get(1);
	           
			   myPage.createVoucherFillingAllFields(voucher,
					                                party, 
						                            ledger,
						                            itemList,
						                            refData,
						                            itemPkg,
						                            gstDetails,
						                            consigneeData,
						                            buyerData,
						                            dispatchData,
						                            orderData,
						                            ewayData,
						                            myNarrationData,
						                            addBillDatas,
						                            addBillType,
						                            updBillDatas,
						                            updBillType,
						                            vocDetails
					                               );
			                        
		  }catch(Exception e) {
			  testlogger.info("Error happened in createSalesVoucherFillingAllFields:...");
			  Assert.fail(e.getMessage());
		  }
	   }
	   
	 @Test(priority=1, groups="functional")
	 public void selectVoucherTest() {
	    try {
	    	testlogger.info("verify select Voucher Test..");
	    	// After removing queue by poll it will become empty
	    	Queue< Map.Entry<String,By> > myBackEntry = new ArrayDeque<>();
	    	List<By> voucher = myPage.getBackEntryBackButtonLocs();
	    	
	    	myBackEntry.add(new SimpleEntry<String,By>("quotation",voucher.get(0)));
	    	myBackEntry.add(new SimpleEntry<String,By>("sales",voucher.get(1)));
	    	myBackEntry.add(new SimpleEntry<String,By>("receipt",voucher.get(2)));
	    	myBackEntry.add(new SimpleEntry<String,By>("payment",voucher.get(3)));
	    	myBackEntry.add(new SimpleEntry<String,By>("sales order",voucher.get(4)));
	    	myBackEntry.add(new SimpleEntry<String,By>("delivery note",voucher.get(5)));
	    	myBackEntry.add(new SimpleEntry<String,By>("purchase",voucher.get(6)));
	    	myBackEntry.add(new SimpleEntry<String,By>("journal",voucher.get(7)));
	    	myBackEntry.add(new SimpleEntry<String,By>("contra",voucher.get(8)));
	    	myBackEntry.add(new SimpleEntry<String,By>("purchase order",voucher.get(9)));
	    	myBackEntry.add(new SimpleEntry<String,By>("credit note",voucher.get(10)));
	    	myBackEntry.add(new SimpleEntry<String,By>("debit note",voucher.get(11)));
	    	myBackEntry.add(new SimpleEntry<String,By>("receipt note",voucher.get(12)));
	    	myBackEntry.add(new SimpleEntry<String,By>("party",voucher.get(13))); 
	    	myBackEntry.add(new SimpleEntry<String,By>("stock item",voucher.get(14)));
	    	 
			myPage.justSearch("vishnu");
			Thread.sleep(2000);
			myPage.verticalSwipe(0.8f,0.2f);
			myPage.selectfromMyCompanies(my_prop_Reader.myCompanyName(),false,"");
			myPage.comNotSyncedMsgClose();
			while(myBackEntry.size() > 0) {
				Thread.sleep(1500);
				Map.Entry<String,By> setData = myBackEntry.poll();
				myPage.selectBackEntry(setData.getKey());
				testlogger.info("BackEntry: "+setData.getKey()+ " Opened Successfully..");
				Thread.sleep(1200);
				xpWait.until(ExpectedConditions.presenceOfElementLocated(setData.getValue())).click();
				testlogger.info("BackEntry: "+setData.getKey()+ " Back Clicked Successfully..");
			}
			 
	    }catch(Exception e) {
	    	testlogger.info("Error happened in selectVoucher:...");
	    	Assert.fail(e.getMessage());
	    }
	}
	 
	@Test(priority=2, groups="functional")
	public void validationOfVoucherTypePartyLedger() {  //createVoucherWithMandatory
		boolean result = false;
	   try {
	       // Get in voc info ~
	       List<String> myData = ExcelUtils.getDataList(xlfile,"vocpartyledger","TC_01",0,4);
	       
	       myPage.chooseCompany(my_prop_Reader.myCompanyName());
		   result = myPage.checkVoucherPartyLedger(myData.get(0),myData.get(1),myData.get(2),myData.get(3));
		   //result = myPage.checkVoucherPartyLedger("PURCHASE ORDER","sale_arov","LifeCare Pharma", "NatashaSales");
		   Assert.assertTrue(result);
	   }catch(Exception e) {
		  System.out.println("Error happened in validationOfVoucherTypePartyLedger...");
		  Assert.fail(e.getMessage());
	   }
		
	}
	@Test(priority=3,groups="functional")
	public void validationOfCreateSalesWithMandatoryFieldAndUpdateFromPdfPg() {
		boolean result = false;
		try {
			// voc details ~
			List<String> vocData = ExcelUtils.getDataList(xlfile,"createVoc","TC_01",0,3);
			//items ~
			List<List<String>> addOnItems = ExcelUtils.getSimilarDataList(xlfile,"itemDetails","TC_01", 0, 3);
			
			// upditemData >
	        List<List<String>> updItms = ExcelUtils.getSimilarDataList(xlfile,"itemData","salesupdate",0,2);
	        List<Map.Entry<String,String>> modItemData = new ArrayList< Map.Entry<String,String> >();
	           
	        // storing the updating item as map collection w.r.t updatingItems method ~
	        updItms.stream().forEach(x-> {
	        	modItemData.add(new SimpleEntry<String,String>(x.get(0), x.get(1)));
	        });
	        Map.Entry<List<Map.Entry<String, String>>, String> itemPkg = new SimpleEntry<>(modItemData, "salesupdate");
	        
	        myPage.chooseCompany(my_prop_Reader.myCompanyName());
			result = myPage.createVoucherWithMandatoryAndUpdateIt(vocData.get(0),
					                                              vocData.get(1), 
					                                              vocData.get(2),
					                                              addOnItems,
					                                              itemPkg
			                                                     );
			Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfCreateSalesWithMandatoryFieldAndUpdateFromPdfPg:...");
			Assert.fail(e.getMessage());
		}
	}
	
    @Test(priority=4,groups="functional")
	public void validationOfItemSection() {
		boolean result = false;
		try {  
			// voc details ~
			List<String> vocData = ExcelUtils.getDataList(xlfile,"vocpartyledger","TC_02",0,4);
			// searchingItems ~
			List<List<String>> filteredItem = ExcelUtils.getSimilarDataList(itemSheet,"Sheet1","TC_01",0,1);
			Map<String, Boolean> searchItems = new HashMap<String, Boolean>();
			filteredItem.stream().forEach( item -> searchItems.put(item.get(0), false));
	        
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			result = myPage.checkItemSection(vocData.get(0),
					                         vocData.get(1),
					                         vocData.get(2),
					                         vocData.get(3),
					                         searchItems
					                        );
			Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfItemSection:...");
			Assert.fail(e.getMessage());
		}
	}
	
//CRUD ~
	//Create 
    @Test(priority=5, groups="functional")
	public void validationOfCreateSales() {
		boolean result = false;
		try {
			// voc details ~
			List<String> vocData = ExcelUtils.getDataList(xlfile,"createVoc","TC_02",0,3);
			// item Data ~
			List<List<String>> addOnItems = ExcelUtils.getSimilarDataList(xlfile,"itemDetails","TC_02", 0, 3);
			
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			List< ArrayList<String> > voucherData = myPage.createVoucherMandatory(vocData.get(0),vocData.get(1),vocData.get(2),addOnItems); //true-edit, false-delete
			 if(voucherData!=null && voucherData.size() > 0) {
				 // getin voc details
				 VOC_NAME = voucherData.get(0).get(0);
				 VOC_STATUS = voucherData.get(0).get(1);
				 String[] dtParts = voucherData.get(0).get(2).split(" ");
				 dtParts[2] = "20"+dtParts[2]; // i.e 1 jan 25 to 1 jan 2025
				 VOC_DATE = dtParts[0]+" "+dtParts[1]+" "+dtParts[2];
				 VOC_AMOUNT = voucherData.get(0).get(3).replaceAll("\n","").replaceAll("₹", "").replaceAll(",", ""); //
				 VOC_TYPE = voucherData.get(0).get(4);
				 VOC_NO = voucherData.get(0).get(5);
				 
				 // getin voc items 
				 VOC_ITEMS = voucherData.get(1);
				 result = true;
			 }
			 System.out.println("Voucher created with...");
			 System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
			 Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfCreateSales:...");
			Assert.fail(e.getMessage());
		}
	}
    
	//Read
    @Test(priority=6, groups="functional")
  	public void validationOfReadSalesVoucher() {
  		boolean result = false;
  		try {
  			myPage.chooseCompany(my_prop_Reader.myCompanyName());
  			// String vName, String vStatus, String vDate, String vAmount, String vType, String vNo, String myStatusOption, boolean isEdit, boolean isRead
  			result = myPage.readAndDoVoucher("","","","","","","ALL",true,true); // IsEdit can be t/f; but when READ MUST BE true
  			Assert.assertTrue(result);
  		}catch(Exception e) {
  			testlogger.info("Error happened in readSalesVoucher:...");
  			Assert.fail(e.getMessage());
  		}
  	}
    
    //Update
    @Test(priority=7, groups="functional")
	public void validationOfUpdateSales() {
		 boolean result = false;
		 // updating items data ~
		 List<String> insertItem = ExcelUtils.getDataList(xlfile,"itemData","updateSAL",0,2);
		 //List<String> editItem = ExcelUtils.getDataList(xlfile,"itemData",VOC_ITEMS.get(0),1,2);
		 
		 List< Map.Entry<String,String> > itemData = new ArrayList< Map.Entry<String,String> >();
		   itemData.add(new SimpleEntry<String,String>(insertItem.get(0), "ADD"));
		   itemData.add(new SimpleEntry<String,String>(VOC_ITEMS.get(0), "EDIT")); // from the list of addeditems in voucher creation just only takin 2 items.
		   itemData.add(new SimpleEntry<String,String>(VOC_ITEMS.get(1), "DELETE"));
		 Map.Entry<List<Map.Entry<String, String>>, String> itemPkg = new SimpleEntry<>(itemData, "updatesales");
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			System.out.println("Searching Voucher to update...");
			System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
			result = myPage.readAndDoVoucher(VOC_NAME, VOC_STATUS ,VOC_DATE,VOC_AMOUNT,VOC_TYPE,VOC_NO,"ALL",true, false); //true-edit, false-delete ; true = read, false = not read
			// update voucher and receiving filled info ~
			List< ArrayList<String> > voucherData = myPage.updateVoucherMandatory(itemPkg);
			if(voucherData!=null && voucherData.size() > 0) {
				 // getin voc details
				 VOC_NAME = voucherData.get(0).get(0);
				 VOC_STATUS = voucherData.get(0).get(1);
				 String[] dtParts = voucherData.get(0).get(2).split(" ");
				 dtParts[2] = "20"+dtParts[2]; // i.e 1 jan 25 to 1 jan 2025
				 VOC_DATE = dtParts[0]+" "+dtParts[1]+" "+dtParts[2];
				 VOC_AMOUNT = voucherData.get(0).get(3).replaceAll("\n","").replaceAll("₹", "").replaceAll(",", ""); //
				 VOC_TYPE = voucherData.get(0).get(4);
				 VOC_NO = voucherData.get(0).get(5);
				 
				 // getin voc items 
				 VOC_ITEMS = voucherData.get(1);
				 result = true;
			 }
			System.out.println("Voucher updated with...");
			System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
			Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfUpdateSales:..");
			Assert.fail(e.getMessage());
		}
	}
	
	//Delete
	@Test(priority=8, groups="functional")
	public void validationOfDeleteSales() {
		boolean result = false;
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			System.out.println("Searching Voucher to delete...");
			System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
			result = myPage.readAndDoVoucher(VOC_NAME, VOC_STATUS ,VOC_DATE,VOC_AMOUNT,VOC_TYPE,VOC_NO,"ALL",false,false); //true-edit, false-delete ; true = read, false = not read
			Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfDeleteSales...");
			Assert.fail(e.getMessage());
		}
	}
}
