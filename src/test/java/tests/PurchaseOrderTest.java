package tests;

import java.awt.AWTException;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utilities.ExcelUtils;
import utilities.ExtentReportListener;
import utilities.Transformer;

@Listeners({ExtentReportListener.class, Transformer.class})
public class PurchaseOrderTest extends BaseTest{
     static String VOC_NO ="";
     static String VOC_NAME ="";
     static String VOC_DATE ="";
     static String VOC_AMOUNT ="";
     static String VOC_STATUS ="";
     static String VOC_TYPE = "";
     static List<String> VOC_ITEMS = null;
     
	   @Test(priority=0, groups="functional")
	   public void createPurchaseOrderVoucherFillingAllFields () throws InterruptedException, AWTException {
		  try {
			   testlogger.info("verify company test..");
			   myPage.justSearch("vishnu");
			   Thread.sleep(2000);
			   myPage.verticalSwipe(0.8f,0.2f);
			   myPage.selectfromMyCompanies(my_prop_Reader.myCompanyName(),false,"");
			   myPage.comNotSyncedMsgClose();
			   myPage.financialYearSelector("01 Apr 25 - 31 Mar 26", true); // duration_of_timeline, future
			   Thread.sleep(2000);
			   myPage.selectBackEntry("Purchase Order"); //Quotation
			   Thread.sleep(2000);
			   //myPage.proto("Sales","Sunrise Clinic", "Sales Item Wise");
			   // more >> subfields >> data ~
			   int targetVoucherIdx = ExcelUtils.getRowIndexByCellValue(xlfile,"voucherInfo","Purchase Order", 0); // searching the sales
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
	           List<List<String>> itemList = ExcelUtils.getSimilarDataList(xlfile,"myItems","purchaseorder",0,3);
	           
	           // itemData >
	           List<List<String>> updItms = ExcelUtils.getSimilarDataList(xlfile,"itemData","purchaseorder",0,2);
	           List<Map.Entry<String,String>> itemData = new ArrayList< Map.Entry<String,String> >();
	           
	           // storing the updating item as map collection w.r.t updatingItems method ~
	           updItms.stream().forEach(x-> {
	        	   itemData.add(new SimpleEntry<String,String>(x.get(0), x.get(1)));
	           });
	           
	           Map.Entry<List<Map.Entry<String, String>>, String> itemPkg = new SimpleEntry<>(itemData, "purchaseorder");
	           
	           // gstData >
	           List<List<String>> gstDetails = ExcelUtils.getSimilarDataList(xlfile,"gstData","PurchaseOrder",0,4);
	           
	           // consigneeData >
	           List<String> consigneeData = ExcelUtils.getDataList(xlfile,"consignee","PurchaseOrder",0,6);
	           
	           // buyerData >
	           List<String> buyerData = ExcelUtils.getDataList(xlfile,"buyer","PurchaseOrder",0,8);
	           
	           // dispatchData >
	           List<String> dispatchData = ExcelUtils.getDataList(xlfile,"dispatch","PurchaseOrder",0,8);
	           
	           // orderData >
	           List<String> orderData = ExcelUtils.getDataList(xlfile,"order","PurchaseOrder",0,6);
	           
	           // ewayData >
	           List<String>ewayData = new ArrayList<String>(); // just empty ~
	           
	           // narrationData >
	           List<String> myNarrationData = ExcelUtils.getDataList(xlfile,"narration","PurchaseOrder",0,2);
	           
	           // voucherDetails > 
	           List<String> vocDetails = ExcelUtils.getDataList(xlfile,"voucherDetails","PurchaseOrder",0,6);
	           // removing empty fields ~
	           vocDetails = vocDetails.stream().filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
	           
	           // Add Bill ~
	           List<Object> billCollection = ExcelUtils.makeBillData(xlfile,"addBill","purchaseorder",0,5);
	           
	           // actually we need to remove this ~
	           @SuppressWarnings("unchecked") 
			   Map<String, String> addBillDatas = (Map<String, String>) billCollection.get(0);
	           @SuppressWarnings("unchecked")
			   List<String> addBillType = (List<String>) billCollection.get(1);
	           System.out.println(addBillDatas+ " a d d s"+ addBillType );
	           // Update Bill ~
	           billCollection = ExcelUtils.makeBillData(xlfile,"updateBill","purchaseorder",0,5);
		        
	           @SuppressWarnings("unchecked")
			   Map<String, String> updBillDatas = (Map<String, String>) billCollection.get(0);
	           @SuppressWarnings("unchecked")
			   List<String> updBillType = (List<String>) billCollection.get(1);
	           System.out.println(updBillDatas+ "u p d s"+ updBillType );
	           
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
					                                addBillDatas, //
					                                addBillType,
					                                updBillDatas,
					                                updBillType,
					                                vocDetails
					                               );
			                                   
		  }catch(Exception e) {
			  testlogger.info("Error happened in createPurchaseOrderVoucherFillingAllFields:...");
			  Assert.fail(e.getMessage());
		  }
	   }
	   	 
	@Test(priority=1, groups="functional")
	public void validationOfVoucherTypePartyLedger() {  //createVoucherWithMandatory
		boolean result = false;
	   try {
		   // Get in voc info ~
	       List<String> myData = ExcelUtils.getDataList(xlfile,"vocpartyledger","TC_08",0,4);
	       
	       myPage.chooseCompany(my_prop_Reader.myCompanyName());
	       result = myPage.checkVoucherPartyLedger(myData.get(0),myData.get(1),myData.get(2),myData.get(3));
		   Assert.assertTrue(result);
	   }catch(Exception e) {
		  System.out.println("Error happened in validationOfVoucherTypePartyLedger...");
		  Assert.fail(e.getMessage());
	   }
		
	}
	@Test(priority=2,groups="functional")
	public void validationOfPurchaseOrderWithMandatoryFieldAndUpdateFromPdfPg() {
		boolean result = false;
		try {
			// voc details ~
			List<String> vocData = ExcelUtils.getDataList(xlfile,"createVoc","TC_08",0,3);
			//items ~
			List<List<String>> addOnItems = ExcelUtils.getSimilarDataList(xlfile,"itemDetails","TC_07", 0, 3);
						
			// upditemData >
			List<List<String>> updItms = ExcelUtils.getSimilarDataList(xlfile,"itemData","purchaseorderupdate",0,2);
		    List<Map.Entry<String,String>> modItemData = new ArrayList< Map.Entry<String,String> >();
				           
		    // storing the updating item as map collection w.r.t updatingItems method ~
		    updItms.stream().forEach(x-> {
				 modItemData.add(new SimpleEntry<String,String>(x.get(0), x.get(1)));
		    });
		    Map.Entry<List<Map.Entry<String, String>>, String> itemPkg = new SimpleEntry<>(modItemData, "purchaseorderupdate");
		    
		    myPage.chooseCompany(my_prop_Reader.myCompanyName());
			result = myPage.createVoucherWithMandatoryAndUpdateIt(vocData.get(0),
					                                              vocData.get(1), 
					                                              vocData.get(2),
					                                              addOnItems,
					                                              itemPkg
			                                                     );
			
			Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfCreatePurchaseOrderWithMandatoryFieldAndUpdateFromPdfPg:...");
			Assert.fail(e.getMessage());
		}
	}
	
    @Test(priority=3,groups="functional")
	public void validationOfItemSection() {
		boolean result = false;
		try {  
			
			// voc details ~
			List<String> vocData = ExcelUtils.getDataList(xlfile,"vocpartyledger","TC_09",0,4);
			// searchingItems ~
			List<List<String>> filteredItem = ExcelUtils.getSimilarDataList(itemSheet,"Sheet1","TC_02",0,1);
			Map<String, Boolean> searchItems = new HashMap<String, Boolean>();
			filteredItem.stream().forEach( item -> searchItems.put(item.get(0), false));
			System.out.println(searchItems);
			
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
	
 // CRUD ~
	//Create 
    @Test(priority=4, groups="functional")
	public void validationOfCreatePurchaseOrder() {
		boolean result = false;
		try {
			// voc details ~
			List<String> vocData = ExcelUtils.getDataList(xlfile,"createVoc","TC_09",0,3);
			// item Data ~
			List<List<String>> addOnItems = ExcelUtils.getSimilarDataList(xlfile,"itemDetails","TC_08", 0, 3);
			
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
			testlogger.info("Error happened in validationOfCreatePurchaseOrder:...");
			Assert.fail(e.getMessage());
		}
	}
    
	//Read
    @Test(priority=5, groups="functional")
  	public void validationOfReadPurchaseOrderVoucher() {
  		boolean result = false;
  		try {
  			myPage.chooseCompany(my_prop_Reader.myCompanyName());
  			// String vName, String vStatus, String vDate, String vAmount, String vType, String vNo, String myStatusOption, boolean isEdit, boolean isRead
  			result = myPage.readAndDoVoucher("","","","","","","ALL",true,true); // IsEdit can be t/f; but when READ MUST BE true
  			Assert.assertTrue(result);
  		}catch(Exception e) {
  			testlogger.info("Error happened in readPurchaseOrderVoucher:...");
  			Assert.fail(e.getMessage());
  		}
  	}
    
    //Update
    @Test(priority=6, groups="functional")
	public void validationOfUpdatePurchaseOrder() {
		boolean result = false;
		// updating items data ~
		 List<String> insertItem = ExcelUtils.getDataList(xlfile,"itemData","updatePO",0,2);
		
		 List< Map.Entry<String,String> > itemData = new ArrayList< Map.Entry<String,String> >();
		   itemData.add(new SimpleEntry<String,String>(insertItem.get(0), "ADD"));
		   itemData.add(new SimpleEntry<String,String>(VOC_ITEMS.get(0), "EDIT")); // from the list of addeditems in voucher creation just only takin 2 items 
		   itemData.add(new SimpleEntry<String,String>(VOC_ITEMS.get(1), "DELETE"));
		   
		 Map.Entry<List<Map.Entry<String, String>>, String> itemPkg = new SimpleEntry<>(itemData, "updatepurchaseorder"); 
		 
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
			testlogger.info("Error happened in validationOfUpdatePurchaseOrder:..");
			Assert.fail(e.getMessage());
		}
	}
	
	//Delete
    @Test(priority=7, groups="functional")
	public void validationOfDeletePurchaseOrder() {
		boolean result = false;
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			System.out.println("Searching Voucher to delete...");
			System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
			result = myPage.readAndDoVoucher(VOC_NAME, VOC_STATUS ,VOC_DATE,VOC_AMOUNT,VOC_TYPE,VOC_NO,"ALL",false,false); //true-edit, false-delete ; true = read, false = not read
			Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfDeletePurchaseOrder...");
			Assert.fail(e.getMessage());
		}
	}
}
