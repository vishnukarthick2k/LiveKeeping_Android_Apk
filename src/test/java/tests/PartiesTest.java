package tests;

import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import pages.PartiesLocator;
import utilities.ExcelUtils;
import utilities.ExtentReportListener;
import utilities.MyDataProvider;

@Listeners(ExtentReportListener.class)
public class PartiesTest extends BaseTest {
	
	@Test(priority=1, groups="functional")
	public void validationOfReadParties() { 
		boolean  result = false;
		try {
			List<List<String>> getSimilarTcs = ExcelUtils.getSimilarDataList(xlfile,"readParty","TC_01", 0, 1);
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			for(List<String> myTc : getSimilarTcs) {
				myPartiesPg.myPartyReaderSelector(myTc.get(0), ""); //sundry debitors
			}
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfReadParties:..."+e);
			Assert.fail(e.getMessage());
		}
	}
	
	@Test(priority=2, groups="functional")
	public void validationOfPartyInfoLocationPdf() {
		boolean  result = false;
		List<List<String>> allTcs = ExcelUtils.getSimilarDataList(xlfile, "readParty","TC_02", 0, 3);
		myPage.chooseCompany(my_prop_Reader.myCompanyName());
		for(List<String> myTc : allTcs) {
			Queue<Map.Entry<Boolean,String>> ListDatas = new ArrayDeque<>();
	               ListDatas.add(new SimpleEntry<Boolean,String>(true, "YES")); //
	               ListDatas.add(new SimpleEntry<Boolean,String>(true, "YES")); //
	        String targetAddress = myTc.get(2);
			try {
				myPartiesPg.myPartyReaderSelector(myTc.get(0), myTc.get(1)); //sundry debitors
				result = myPartiesPg.checkPartyInfoLocPdf(ListDatas, targetAddress);
			}catch(Exception e) {
				testlogger.info("Error happened in validationOfPartyInfoLocationPdf:..."+e);
				Assert.fail(e.getMessage());
			}
	   }
	}
	
	@Test(priority=3, groups="functional",dataProvider="checkPartyCCES", dataProviderClass= MyDataProvider.class)
	public void validationOfCallCreateEntrySetReminder(Map< List<String>,List<String> > partyAction) {		      
        // validation begins ~
		try {
			 myPage.chooseCompany(my_prop_Reader.myCompanyName());
			 for(Map.Entry<List<String>, List<String>> entry : partyAction.entrySet()) {
			     List<String> party = entry.getKey();     // This is the party data
			     List<String> actionList = entry.getValue(); // This is the action data
			    
			     myPartiesPg.myPartyReaderSelector(party.get(0), party.get(1));
				 myPartiesPg.checkCallCreateEntrySetReminder(party.get(2), actionList);
			 }
		  //PartiesLocator.firsTime = true;
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfCallCreateEntrySetReminder:..."+e);
		}
	}
	
	@Test(priority=4, groups="functional",dataProvider="lsnOptionChecker", dataProviderClass= MyDataProvider.class)
	public void validationOfSummaryLedgerVoucherItemsNotes(Map< List<String>,List<String> > myDataSet) {
		try {
			myPage.chooseCompany(my_prop_Reader.myCompanyName());
			for(Map.Entry<List<String>, List<String>> entry : myDataSet.entrySet()) {
				 List<String> partyGrp = entry.getKey();     // This is the party data
			     List<String> vocGrp = entry.getValue(); // This is the voc data
			     myPartiesPg.myPartyReaderSelector(partyGrp.get(0), partyGrp.get(1));
				 myPartiesPg.lsnChecker(partyGrp.get(2), vocGrp);
			}
			
		}catch(Exception e) {
			testlogger.info("Error happened in validationOfSummaryLedgerVoucherItemsNotes:..."+e);
		}
	}
	
    @Test(priority=5, groups="functional",dataProvider="searchParties", dataProviderClass= MyDataProvider.class)
	public void validationOfSearchingParties(String myHeader, String myParty) {
		 try {
			 myPage.chooseCompany(my_prop_Reader.myCompanyName());
			 myPartiesPg.switchAndSearch(myHeader,myParty);
		 }catch(Exception e) {
			 testlogger.info("Error happened in validationOfSearchingParties:..."+e);
		 }
	}
	
	@Test(priority=6, groups="functional",dataProvider="partyNameAmtSort", dataProviderClass= MyDataProvider.class)
    public void validationOfNameAmountSort(String myHeader) {    
    	try {
    		myPage.chooseCompany(my_prop_Reader.myCompanyName());
            myPartiesPg.verifySortAmtBalance(myHeader);
    	}catch(Exception e) {
    		testlogger.info("Error happened in validationOfNameAmountSort:..."+e);
    	}
    }

	@Test(priority=7, groups="functional", dataProvider="partyQtyDateSort", dataProviderClass= MyDataProvider.class)
    public void validationOfQtyLastDateSort(Map< List<String>,List<String> > myData) {	        
        try {
        	myPage.chooseCompany(my_prop_Reader.myCompanyName());
    		for(Map.Entry<List<String>, List<String>> myEntry : myData.entrySet()) {
    			 List<String> partyGrp = myEntry.getKey();     // This is the party data
			     List<String> vocGrp = myEntry.getValue();     // This is the voc data
    			 myPartiesPg.verifySortQtyDate(partyGrp.get(0),partyGrp.get(1),partyGrp.get(2),vocGrp);
    		}
    	}catch(Exception e) {
    		testlogger.info("Error happened in validationOfQtyLastDateSort:..."+e);
    	}
    }
	
	@Test(priority=8, groups="functional",dataProvider="partyFinYear", dataProviderClass= MyDataProvider.class)
	public void validationOfFinancialYearDurationChanger(String myParty, String myHeader, String mySection, String myDurationType, String mySDate, String myEDate, String group, String type, String typeOption) {     
		try {
			 myPage.chooseCompany(my_prop_Reader.myCompanyName());
			 myPartiesPg.selectRandomPartyAndChangeItsFinYear(myParty,myHeader,mySection,myDurationType,mySDate,myEDate,group,type,typeOption.replaceAll("-", " "));
		}catch(Exception e) {
			 testlogger.info("Error happened in validationOfFinancialYearDurationChanger:..."+e);
		}
	}
}
    // DP class ~ currently not in use
	class Dataprovider{
		private String d1;
		private String d2;
		private Boolean d3;
		private String d4;
		private List<String> dataSet;
		
		Dataprovider(String d1, String d2, Boolean d3){
			this.d1 = d1;
			this.d2 = d2;
			this.d3 = d3;
		}
		
		Dataprovider(String d1, String d2, String d3, List<String> dataSet){
			this.d1 = d1;
			this.d2 = d2;
			this.d4 = d3;
			this.dataSet = dataSet;
		}
		
		public Object[] getMyData() {
			return new Object[] {d1,d2,d3};
		}
		public Object[] getMyData(boolean key) {
			if(key) return new Object[] {d1,d2,d4,dataSet};
			else {System.out.println("PROVIDED KEY MUST BE true not: "+key); return null;}
		}
   }
