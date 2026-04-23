package tests;

import java.util.AbstractMap;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.stream.Collectors;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utilities.ExcelUtils;
import utilities.ExtentReportListener;
import utilities.Transformer;

@Listeners({ExtentReportListener.class, Transformer.class})
public class ReceiptTest extends BaseTest{
	
	static String VOC_NO ="";
    static String VOC_NAME ="";
    static String VOC_DATE ="";
    static String VOC_AMOUNT ="";
    static String VOC_STATUS ="";
    static String VOC_TYPE = "";
    static List<String> VOC_ITEMS = null;
    
	@Test(priority=0, groups="functional")
	public void createReceiptVoucherAllFields() {
		
		   //voc Type setting ~
		   List<String> vocType = ExcelUtils.getDataList(xlfile,"createVoc","TC_07",0,3);
		   String myBackEntry = vocType.get(0);
		   String myVocType = vocType.get(1);
		   String myParty = vocType.get(2);
		
		   // adding amt and adding bills ~
		   Queue<Map.Entry<String,String>> billDatas = new ArrayDeque<>();
		   List< List<String> > receivedData = ExcelUtils.getSimilarDataList(xlfile,"addBill","receipt",0,4);
		   receivedData.stream().forEach(myList -> { 
			                                 List<String> tempList = myList.stream().filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
				                             if(tempList.size()==2) billDatas.add(new AbstractMap.SimpleEntry<String,String>(tempList.get(0),tempList.get(1)));
				                             else System.out.println("InSufficient Data To Feed in: "+tempList+ " from sheet: addBill");
			                             });
		   
		   // editing bills ~
		   Queue<Map.Entry<String,String>> editBillDatas = new ArrayDeque<>();
		   receivedData = ExcelUtils.getSimilarDataList(xlfile,"updateBill","receipt",0,4);
		   receivedData.stream().forEach(myList -> { 
                                            List<String> tempList = myList.stream().filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
                                            if(tempList.size()==2) editBillDatas.add(new AbstractMap.SimpleEntry<String,String>(tempList.get(0),tempList.get(1)));
                                            else System.out.println("InSufficient Data To Feed in: "+tempList+" from sheet: updateBill");
                                         });
		   
		   //Set Transaction Type ~
		   List<String> recData = ExcelUtils.getDataList(xlfile,"addtransType","receipt",0,8);
		   List<String> transActionType = new ArrayList<String>();
		   for(int i=0; i<=4; i++) {
			   transActionType.add(recData.get(i));
		   }
		   //ins,date,narration data set ~
		   String myUpdIns = recData.get(5);
		   String myUpdDate = recData.get(6);
		   String myNarration = recData.get(7);
		   
		   //Update Transaction Type ~
		   recData = ExcelUtils.getDataList(xlfile,"updtransType","receipt",0,2);
		   List<SimpleEntry<Boolean, String>> transActionUpdates = new ArrayList<SimpleEntry<Boolean, String>>();
		   if(recData.size() > 0) recData.stream().forEach(value -> transActionUpdates.add(new SimpleEntry<Boolean, String>(true, value)));
         
	   try {
		   testlogger.info("verify company test..");
		   myPage.justSearch("vishnu");
		   Thread.sleep(2000);
		   myPage.verticalSwipe(0.8f,0.2f);
		   myPage.selectfromMyCompanies(my_prop_Reader.myCompanyName(),false,"");
		   myPage.comNotSyncedMsgClose();
		   myPage.financialYearSelector("01 Apr 25 - 31 Mar 26", true); // duration_of_timeline, future
		   Thread.sleep(2000);
		   myPage.selectBackEntry("Receipt"); //Quotation
		   Thread.sleep(2000);
		   myPage.createReceiptPayment(myBackEntry,myVocType,myParty, billDatas, editBillDatas, transActionType, transActionUpdates, myUpdIns, myUpdDate, myNarration);
		}catch(Exception e) {
		   testlogger.info("Error happened in createReceiptVoucherAllFields:...");
		}
	}
	
	
	 //CRUD
	
	@Test(priority=1,groups="functional") // CREATE ~
	public void validationOfCreateReceiptMandatoryOnly(){
		boolean result= false;
		try {
			List<String> repData = ExcelUtils.getDataList(xlfile,"receiptData","TC_01",0,10);
			
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			List<String> voucherData = myPage.createReceiptPaymentMandatory(repData.get(0),repData.get(1),repData.get(2),repData.get(3),repData.get(4), 
					                                                        repData.get(5),repData.get(6),repData.get(7), 
					                                                        repData.get(8),repData.get(9));
			if(voucherData!=null) {
				 // getin voc details
				 VOC_NAME = voucherData.get(0);
				 VOC_STATUS = voucherData.get(1);
				 String[] dtParts = voucherData.get(2).split(" ");
				 dtParts[2] = "20"+dtParts[2]; // i.e 1 jan 25 to 1 jan 2025
				 VOC_DATE = dtParts[0]+" "+dtParts[1]+" "+dtParts[2];
				 VOC_AMOUNT = voucherData.get(3).replaceAll("\n","").replaceAll("₹", "").replaceAll(",", "");
				 double fmtAmt = Double.parseDouble(VOC_AMOUNT); 
				 VOC_AMOUNT = String.format("%.2f", fmtAmt);

				 VOC_TYPE = voucherData.get(4);
				 VOC_NO = voucherData.get(5);
				 
				 result = true;
			 }
			 System.out.println("Voucher created with...");
			 System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
			 Assert.assertTrue(result);
		}catch(Exception e){
			testlogger.info("Error happened in validationOfcreateReceiptMandatoryOnly..."+ e);
		}
	}
	
    @Test(priority=2, groups="functional") // READ ~
  	public void validationOfReadReceiptVoucher() {
  		boolean result = false;
  		try {
  			myPage.chooseCompany(my_prop_Reader.myCompanyName());
  			// String vName, String vStatus, String vDate, String vAmount, String vType, String vNo, String myStatusOption, boolean isEdit, boolean isRead
  			result = myPage.readAndDoVoucher("","","","","Receipt","","ALL",true,true); // IsEdit can be t/f; but when READ MUST BE true
  			Assert.assertTrue(result);
  		}catch(Exception e) {
  			testlogger.info("Error happened in validationOfReadReceiptVoucher:...");
  			Assert.fail(e.getMessage());
  		}
  	}
	
	@Test(priority=3, groups="functional",dependsOnMethods = { "validationOfCreateReceiptMandatoryOnly" }) // UPDATE ~
	public void validationOfUpdateReceipt() {
		boolean result = false;
		List<String> updRecData = ExcelUtils.getDataList(xlfile,"updRecp","TC_01",0,6);
		String overAllAmt = updRecData.get(0);
		String pBillsAction = updRecData.get(1);
		String myTransaction = updRecData.get(2); //efundtransfer
		String instNum = updRecData.get(3);
		String narrationContent = updRecData.get(4);
        String myDate = updRecData.get(5);
        
        Queue<Map.Entry<String,String>> billDatas = new ArrayDeque<>();
		List< List<String> > receivedData = ExcelUtils.getSimilarDataList(xlfile,"updateBill","updatereceipt",0,4);
		receivedData.stream().forEach(myList -> { 
			                                 List<String> tempList = myList.stream().filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
				                             if(tempList.size()==2) billDatas.add(new AbstractMap.SimpleEntry<String,String>(tempList.get(0),tempList.get(1)));
				                             else System.out.println("InSufficient Data To Feed in: "+tempList+ " from sheet: addBill");
			                             });
		
		//Update Transaction Type ~ ledger, bank
		updRecData = ExcelUtils.getDataList(xlfile,"updtransType","receipt",0,2);
		List<SimpleEntry<Boolean, String>> transActionUpdates = new ArrayList<SimpleEntry<Boolean, String>>();
		if(updRecData.size() > 0) updRecData.stream().forEach(value -> {
                                                                if(value.isEmpty() || value.equalsIgnoreCase("None")) transActionUpdates.add(new SimpleEntry<Boolean, String>(false, null));
                                                                else transActionUpdates.add(new SimpleEntry<Boolean, String>(true, value));
                                                            });
		   
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			//String vName, String vStatus, String vDate, String vAmount, String vType, String vNo, String myStatusOption, boolean isEdit, boolean isRead
			result = myPage.readAndDoVoucher(VOC_NAME,VOC_STATUS,VOC_DATE,VOC_AMOUNT,VOC_TYPE,VOC_NO,"ALL",true,false);
			List<String> updatedVoucherData = myPage.updateReceiptPayment(overAllAmt, billDatas, pBillsAction, myTransaction, transActionUpdates, instNum, narrationContent,myDate);
			if(updatedVoucherData!=null) {
				 // getin voc details
				 VOC_NAME = updatedVoucherData.get(0);
				 VOC_STATUS = updatedVoucherData.get(1);
				 String[] dtParts = updatedVoucherData.get(2).split(" ");
				 dtParts[2] = "20"+dtParts[2]; // i.e 1 jan 25 to 1 jan 2025
				 VOC_DATE = dtParts[0]+" "+dtParts[1]+" "+dtParts[2];
				 VOC_AMOUNT = updatedVoucherData.get(3).replaceAll("\n","").replaceAll("₹", "").replaceAll(",", "");
				 double fmtAmt = Double.parseDouble(VOC_AMOUNT); 
				 VOC_AMOUNT = String.format("%.2f", fmtAmt);

				 VOC_TYPE = updatedVoucherData.get(4);
				 VOC_NO = updatedVoucherData.get(5);
				 
				 result = true;
			 }
			 System.out.println("Voucher updated with...");
			 System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
			 Assert.assertTrue(result);
			 
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfUpdateReceipt..."+ e);
		}
	}
	
	@Test(priority=4, groups="functional",dependsOnMethods = { "validationOfUpdateReceipt" }) // DELETE ~
	public void validationOfDeleteReceipt() {
	   boolean result = false;
		try {
				System.out.println("Searching Voucher to delete...");
				System.out.println(">"+VOC_NAME + ">"+VOC_STATUS + ">"+VOC_DATE + ">"+VOC_AMOUNT+ ">"+VOC_TYPE +">"+VOC_NO);
				myPage.chooseCompany(my_prop_Reader.myCompanyName());
				result = myPage.readAndDoVoucher(VOC_NAME, VOC_STATUS ,VOC_DATE,VOC_AMOUNT,VOC_TYPE,VOC_NO,"ALL",false,false); //true-edit, false-delete ; true = read, false = not read
				Assert.assertTrue(result);
		}catch(Exception e) {
				testlogger.info("Error happened in validationOfDeleteReceipt...");
				Assert.fail(e.getMessage());
		}
	}
	
	@Test(priority=5, groups="functional")
	public void validationOfFilterVoucherType() {
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			myReportPg.filterVoucherType("JOURNAL", true);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfFilterVoucherType..."+e);
		}
	}
	
	@Test(priority=6, groups="functional")
	public void validationOfSelectVoucherTypePartyAmount() {
		boolean result = false;
		try {
			List<String> vocPtyData = ExcelUtils.getDataList(xlfile,"vocpartyledger","TC_07",0,4);
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			result = myPage.checkVoucherTypePartyAmount(vocPtyData.get(0),vocPtyData.get(1),vocPtyData.get(2),vocPtyData.get(3));
			Assert.assertTrue(result);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfSelectVoucherTypePartyAmount..."+e);
			Assert.fail(e.getMessage());
		}
	}
   
   @Test(priority=7, groups="functional")
   public void validationOfReceiptTransactionType() {
	   boolean result = false;
	   List<String> transActions = new ArrayList<>(List.of("cash", "chequeDD", "others", "eFundTransfer"));
	   List<String> vocData = ExcelUtils.getDataList(xlfile,"receiptData","TC_02",0,10);
	   vocData = vocData.stream().filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
	   String vocName = vocData.get(0);
	   String vocType = vocData.get(1);
	   String party = vocData.get(2);
	   String amount = vocData.get(3);
	   String ledgerType = vocData.get(4);
	   String chequeDate = vocData.get(6);
	   String bankName = vocData.get(5);
	   String bankInsNo = vocData.get(7);
	   String myNarration = vocData.get(8);
	   
	   try {
		   myPage.chooseCompany(my_prop_Reader.myCompanyName());
		   result = myPage.checkTransactionType(vocName, vocType, party, 
				                                amount, transActions, ledgerType, 
				                                chequeDate, bankName, bankInsNo,
				                                myNarration);
		   Assert.assertTrue(result);
	   }catch(Exception e) {
		   testlogger.info("Error happened in validationOfReceiptTransactionType..."+e);
		   Assert.fail(e.getMessage());
	   }  
   }
}
