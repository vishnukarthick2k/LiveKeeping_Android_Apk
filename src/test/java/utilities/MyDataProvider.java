package utilities;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.testng.annotations.DataProvider;

public class MyDataProvider {
   
	public String [][] extractData(String xlfile, String xlSheet) {
		String [][] obtainedData = new String[0][0];
		try {
			int rowCount = ExcelUtils.getRowCount(xlfile, xlSheet);
			int colmCount = ExcelUtils.getCellCount(xlfile, xlSheet, 0);
			obtainedData = new String [rowCount][colmCount];
			for(int i=1;i<=rowCount;i++) {
				for(int j=0;j<colmCount;j++) {
					obtainedData[i-1][j] = ExcelUtils.getCellData(xlfile, xlSheet, i, j);
				}
			}
		}catch(Exception e) {
			System.out.println("Error Happened in extractData..."+e);
		}
	   return obtainedData;
	}
	
	@DataProvider(name="viewData")
	public String [][] viewItemData() {
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "viewItemGroups";
			return extractData(myXL, mySheet);
		}catch(Exception e) {
			System.out.println("Error Happened in viewItemData... "+e);
		}
	   return new String[0][0];
	}
	
	@DataProvider(name="itemSection")
	public String [][] viewItemSection() {
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "readItemSection";
			return extractData(myXL, mySheet);
		}catch(Exception e) {
			System.out.println("Error Happened in viewItemSection... "+e);
		}
	   return new String[0][0];
	}
	
	@DataProvider(name="itemSearch")
	public String [][] searchItemSection() {
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "searchItem";
			return extractData(myXL, mySheet);
		}catch(Exception e) {
			System.out.println("Error Happened in searchItemSection... "+e);
		}
	   return new String[0][0];
	}
	
	@DataProvider(name="checkItemSort")
	public String [][] sortItemSection() {
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "itemSort";
			return extractData(myXL, mySheet);
		}catch(Exception e) {
			System.out.println("Error Happened in sortItemSection... "+e);
		}
	   return new String[0][0];
	}
	
	@DataProvider(name="checkPartyCCES")
	public Object[][] partyCCESDataGiver() {
		Object[][] modData = new Object[0][0];
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "partyCCES";
		    String[][] tempData = extractData(myXL, mySheet);
		    modData = new Object[tempData.length][];
		    for(int i=0; i<tempData.length;i++) {
		    	 String [] rowData = tempData[i];
		    	 System.out.println(Arrays.toString(rowData));
		    	 List<String>partyData = new ArrayList<>(List.of(rowData[0],rowData[1],rowData[2]));
		    	 List<String>actionData = new ArrayList<>();
		    	 for(int j=3;j<rowData.length;j++) {
		    		 actionData.add(rowData[j]);
		    	 }
		    	 Map<List<String>, List<String>> dataMap = new HashMap<>();
		         dataMap.put(partyData, actionData);
		         modData[i] = new Object[] {dataMap};
		    }
		}catch(Exception e) {
			System.out.println("Error Happened in partyCCESDataGiver... "+e);
		}
	   return modData;
	}
	
	@DataProvider(name="lsnOptionChecker")
	public Object[][] lsnData() {
		Object[][] modData = new Object[0][0];
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "lsnChecker";
		    String[][] tempData = extractData(myXL, mySheet);
		    modData = new Object[tempData.length][];
		    for(int i=0; i<tempData.length;i++) {
		    	 String [] rowData = tempData[i];
		    	 List<String> partyGroup = new ArrayList<>(List.of(rowData[0],rowData[1],rowData[2]));
		    	 List<String> vocGroup = new ArrayList<>();
		    	 for(int j=3;j<rowData.length;j++) vocGroup.add(rowData[j]);
		    	 Map<List<String>, List<String>> dataMap = new HashMap<>();
		         dataMap.put(partyGroup, vocGroup);
		         modData[i] = new Object[] {dataMap};
		    }
		}catch(Exception e) {
			System.out.println("Error Happened in lsnData... "+e);
		}
	   return modData;
	}
	
	@DataProvider(name="searchParties")
	public String [][] partySearcher() {
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "searchParties";
			return extractData(myXL, mySheet);
		}catch(Exception e) {
			System.out.println("Error Happened in partySearcher... "+e);
		}
	   return new String[0][0];
	}
	
	@DataProvider(name="partyNameAmtSort")
	public String [][] pnasSortData() {
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "partyNameAmtSort";
			return extractData(myXL, mySheet);
		}catch(Exception e) {
			System.out.println("Error Happened in pnasSortData... "+e);
		}
	   return new String[0][0];
	}
	
	@DataProvider(name="partyQtyDateSort")
	public Object[][] ptyQtyDateData() {
		Object[][] modData = new Object[0][0];
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "partyQtyDateSort";
		    String[][] tempData = extractData(myXL, mySheet);
		    modData = new Object[tempData.length][];
		    for(int i=0; i<tempData.length;i++) {
		    	 String [] rowData = tempData[i];
		    	 List<String> partyGroup = new ArrayList<>(List.of(rowData[0],rowData[1],rowData[2]));
		    	 List<String> vocGroup = new ArrayList<>();
		    	 for(int j=3;j<rowData.length;j++) vocGroup.add(rowData[j]);
		    	 Map<List<String>, List<String>> dataMap = new HashMap<>();
		         dataMap.put(partyGroup, vocGroup);
		         modData[i] = new Object[] {dataMap};
		    }
		}catch(Exception e) {
			System.out.println("Error Happened in lsnData... "+e);
		}
	   return modData;
	}
	
	@DataProvider(name="partyFinYear")
	public String [][] ptyFinYearData() {
		try {
			String myXL = ".\\voucherData.xlsx";
			String mySheet = "partyFinYear";
			return extractData(myXL, mySheet);
		}catch(Exception e) {
			System.out.println("Error Happened in ptyFinYearData... "+e);
		}
	   return new String[0][0];
	}
	
}
