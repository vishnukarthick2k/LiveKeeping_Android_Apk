package tests;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utilities.ExtentReportListener;
import utilities.MyDataProvider;
import utilities.Transformer;

@Listeners({ExtentReportListener.class, Transformer.class})
public class ItemTest extends BaseTest{
    
	@Test(priority=0, groups="functional", dataProvider="viewData", dataProviderClass= MyDataProvider.class)
	public void validationOfViewingItemMajorAndSubGroups(String category, String summaryCategory, String item, String myItemMenu, String myItemGroup, String myItemGroupOption, String myParty, String division) {
		boolean found = false;
		 try {
			 myPage.chooseCompany(my_prop_Reader.myCompanyName());
			 List<Collection<String>> IMPORTED_DATA =  myItem.readAndDoItem(category,summaryCategory,item,myItemMenu,
					                                                        myItemGroup,myItemGroupOption,myParty,division
			                                                               );
			 String myItemOption = myItemMenu;
			 
			 if(IMPORTED_DATA == null || IMPORTED_DATA.size() < 1 ) {
				 testlogger.info("No Data Received from readAndDoItem...");
		     	 return; 
			 }
			 else if(IMPORTED_DATA.size() == 3) {
				 found = true;
				 List<String> data_1 = (List<String>) IMPORTED_DATA.get(0);
				 List<String> data_2 = (List<String>) IMPORTED_DATA.get(1);
				 Set<String> data_3 = (Set<String>)  IMPORTED_DATA.get(2);
				 
				 // splitting data_1
				 System.out.println("DATA 1 SPLIT >>>>");
				 String myItemContent = data_1.get(0); //preferred item content
				 String mygroupTotal = data_1.get(1); //total preview
				 String myItemTotalValue = data_1.get(2).replaceAll("\n","").replaceAll("₹", "").replaceAll(",", ""); //item total at top
				 
				 String [] PREVW_TOTALCONTENT = mygroupTotal.split("\n");
				            String PREVAMT = PREVW_TOTALCONTENT[2].replaceAll(",", "");
				            String PREVQTY = PREVW_TOTALCONTENT[3];
				 // splitting data_2
				 System.out.println("DATA 2 SPLIT >>>>");
				 AtomicReference<Double> allMonthSum = new AtomicReference<>(0.0);
				 AtomicReference<Integer> allMonthQty = new AtomicReference<>(0);
				 AtomicReference<String> qtyUnit = new AtomicReference<>(null);
				 data_2.stream().forEach(month ->{
					 String [] mContent = month.split("\n");
					 String [] qtyContent =  mContent[3].split(" ");
					 allMonthSum.updateAndGet(v -> v + Double.parseDouble(mContent[2].replaceAll(",", "")));
					 allMonthQty.updateAndGet(v -> v + Integer.parseInt(qtyContent[0]));
					 qtyUnit.compareAndSet(null, qtyContent[1]);
				 });
			     System.out.println("ITEM TOTAL_PREVIEW AMT: "+ PREVAMT +" SUM OF MONTH_PREVIEW AMT: "+allMonthSum.toString());
			     System.out.println("ITEM TOTAL_PREVIEW QTY: "+ PREVQTY +" SUM OF MONTH_PREVIEW QTY: "+ allMonthQty.toString() + " "+qtyUnit.toString());	
			     System.out.println("ITEM TOTAL AMOUNT ON TOP: "+ myItemTotalValue);
			     
				 System.out.println("DATA 3 SPLIT >>>>");
				 AtomicReference<Double> allPartySum = new AtomicReference<>(0.0);
				 AtomicReference<Integer> allPartyQtySum = new AtomicReference<>(0);
				 AtomicReference<String> allPartyQtyUnit = new AtomicReference<>(null);
				 data_3.stream().forEach(party ->{
					 String [] pContent = party.split("\n");
					 allPartySum.updateAndGet(v -> v + Double.parseDouble(pContent[4].replaceAll(",", "")));
					 String [] qContent = pContent[2].split(" ");
					 allPartyQtySum.updateAndGet(v -> v + Integer.parseInt(qContent[1]));
					 allPartyQtyUnit.compareAndSet(null, qContent[2]);
				 });
				 System.out.println("ALL PARTY TOTAL AMT: "+ allPartySum.toString());
				 System.out.println("ALL PARTY TOTAL QTY: "+ allPartyQtySum.toString() +" "+allPartyQtyUnit);
			 }
			 else if(IMPORTED_DATA.size() == 2) {
				 found = true;
				 List<String> data_1 = (List<String>) IMPORTED_DATA.get(0);
				 Set<String> data_2 = (Set<String>)  IMPORTED_DATA.get(1);
				 
				 // splitting data_1
				 System.out.println("DATA 1 SPLIT >>>>");
				 data_1.get(0); //preferred item content
				 String myGroupTargetMnthTotal  = data_1.get(1); //month total preview
				 String myItemTotalValue        = data_1.get(2).replaceFirst("₹", "").replaceAll(",", "").trim(); //item total at top
				 // MONTH PREVIEW SPLIT ~
				 String [] mContent             = myGroupTargetMnthTotal.split("\n");
				 String MONTH                   = mContent[0];
				 String MONTH_TOTAL             = mContent[2].replaceAll(",", "");
				 String MONTH_QTY               = mContent[3];
				 
				 System.out.println("ITEM TOTAL AMT PREVIEW: "+ MONTH_TOTAL+" FOR MONTH: "+MONTH);
				 System.out.println("ITEM MONTH_TOTAL QTY PREVIEW: "+ MONTH_QTY);
				 System.out.println("ITEM MONTH_TOTAL ON TOP: "+ myItemTotalValue);
				 
				 System.out.println("DATA 2 SPLIT >>>>");
				 AtomicReference<Double> allPartySum = new AtomicReference<>(0.0);
				 AtomicReference<Integer> allPartyQtySum = new AtomicReference<>(0);
				 AtomicReference<String> qtyUnit = new AtomicReference<>("");
				 data_2.stream().forEach(party ->{
					 String [] pContent = party.split("\n");
					 allPartySum.updateAndGet(v -> v + Double.parseDouble(pContent[4].replaceAll(",", "")));
					 String [] qContent = pContent[2].split(" ");
					 allPartyQtySum.updateAndGet(v -> v + Integer.parseInt(qContent[1]));
					 qtyUnit.compareAndSet(null, qContent[2]);
				 });
				 System.out.println("ALL PARTY TOTAL AMT: "+ allPartySum.toString());
				 System.out.println("ALL PARTY TOTAL QTY: "+ allPartyQtySum.toString() + qtyUnit); 
				 	
			 }
			 else if(IMPORTED_DATA.size() == 1) {
				 found = true;
				 List<String> data_1 = (List<String>) IMPORTED_DATA.get(0);
				 String partyAmtOnItem =  data_1.remove(0).replaceAll("\n", "").replaceAll("₹", "").replaceAll(",", "");
				 
				 AtomicReference<String> selectedParty = new AtomicReference<>(null);
				 AtomicReference<String> qtyUnit = new AtomicReference<>(null);
				 AtomicReference<Integer> partyAllQtySum = new AtomicReference<>(0);
				 AtomicReference<Double> allTransSumUp = new AtomicReference<>(0.0);
				 data_1.stream().forEach(party -> {
					                              String [] partyContent = party.split("\n");
					                              selectedParty.compareAndSet(null, partyContent[0]);
					                              allTransSumUp.updateAndGet(amt -> amt + Double.parseDouble(partyContent[4].replaceAll("\n","").replaceAll(",", "")));
					                              String [] qtyContent = partyContent[2].replaceAll("\n", "").replaceAll("Qty: ", "").split(" ");
					                              partyAllQtySum.updateAndGet( q -> q + Integer.parseInt(qtyContent[0]));
					                              qtyUnit.compareAndSet(null, qtyContent[1]);
				                         });
				 System.out.println(selectedParty + " FOUND UNDER:"+ myItemOption);
				 System.out.println(selectedParty +" TOP VIEW TOTAL AMOUNT:"+ partyAmtOnItem);
				 
				 System.out.println(selectedParty + " OVERALL,SUM UP TRANSACTION DETAILS, AMOUNT: "+ allTransSumUp + " QTY: "+ partyAllQtySum +" "+qtyUnit);
			 }
		    
		 }catch(Exception e) {
			 testlogger.info("Error happened in validationOfItemSummary:.."+ e);
		 }
		Assert.assertTrue(found, "validationOfViewingItemMajorAndSubGroups Test Passed");
	}
	
	@Test(priority=1, groups="functional",dataProvider="itemSection", dataProviderClass= MyDataProvider.class)
	public void validationOfReadingInsideItem(String category, String summaryCategory) {
		try {
			 myPage.chooseCompany(my_prop_Reader.myCompanyName());
			 myItem.itemsReader(category, summaryCategory);  // "SUMMARY", "SHOW ALL
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfReadingInsideItem:.."+ e);
		}
	}
	
	@Test(priority=2, groups="functional", dataProvider="itemSearch", dataProviderClass= MyDataProvider.class)
	public void validationOfSearchItem(String category, String summaryCategory, String groupCategoryDivison, String myProfile, String myGroup, String myGroupOption, String myTargetItem, String myTargetParty) {
	
		//String category, String smryCategory, String grpCgryDivision ,String myProfile, String myGroup, String myGroupOption, String myTarItem, String myTarPart
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			myItem.itemSearch(category,summaryCategory,groupCategoryDivison,myProfile,myGroup,myGroupOption,myTargetItem,myTargetParty);
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfSearchItem:.."+ e);
		}
	}
	
	@Test(priority=3, groups="functional", dataProvider="checkItemSort", dataProviderClass= MyDataProvider.class)
	public void sortValidation(String category, String smryCategory, String grpCgryDivison, String grpCgryStockOption,String myProfile, String myGrp, String myGrpOption, String myTarItem, String 	myTarParty) {
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
            //String category, String smryCategory, String grpCgryDivision , String grpCgryStockOption, String myProfile, String myGroup, String myGroupOption, String myTarItem, String myTarParty
			myItem.sortChecker(category,smryCategory,grpCgryDivison,grpCgryStockOption,myProfile,myGrp,myGrpOption,myTarItem,myTarParty);
		}catch(Exception e) {
			testlogger.info("Error happened in sortValidation..."+ e);
		}
	}
}
