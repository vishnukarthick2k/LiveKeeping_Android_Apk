package utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
   private static FileInputStream fis;
   private static FileOutputStream fos;
   private static XSSFWorkbook wrb;
   private static XSSFSheet sheet;
   private static XSSFRow row;
   private static XSSFCell cell;
   private static CellStyle style;
	
   
   public static int getRowCount(String xlfile,String xlsheet) throws IOException {
	   
	   fis = new FileInputStream(xlfile);
	   wrb = new XSSFWorkbook(fis);
	   sheet = wrb.getSheet(xlsheet);
	   int rowcount = sheet.getLastRowNum();
	   wrb.close();
	   fis.close();
	   return rowcount;     
   }
   
   public static int getCellCount(String xlfile,String xlsheet,int rowindex) throws IOException {
	   fis = new FileInputStream(xlfile);
	   wrb = new XSSFWorkbook(fis);
	   sheet = wrb.getSheet(xlsheet);
	   row = sheet.getRow(rowindex);
	   wrb.close();
	   fis.close();
	   
	   return row.getLastCellNum();
	   
   }
   // colindex -> cellnum
   // rowindex -> rownum
   public static String getCellData (String xlfile,String xlsheet,int rowindex,int colindex) throws IOException {
	  try {
		   fis = new FileInputStream(xlfile);
		   wrb = new XSSFWorkbook(fis);
		   sheet = wrb.getSheet(xlsheet);
		   row = sheet.getRow(rowindex);
		   cell = row.getCell(colindex);
		   
		   String data;
		   try {
			   // 1)get data by this simply (or)
			   data = cell.toString();  
			   //2) get data by Apache POI predefined method
			   DataFormatter formatter = new DataFormatter();
			   data = formatter.formatCellValue(cell); // Returns the formatted value of a cell as String regardless of the cell type
		   }catch(Exception e) {
			   data = "";
		   }
		   wrb.close();
		   fis.close();
		  // return row.getCell(colindex).toString();
		   return data; 
	 }catch(Exception e) {
		 System.out.println("Error happened in getCellData..."+ e);
		 return "";
	 }
 }
   
   public static int getRowIndexByCellValue(String xlfile, String xlSheet, String targetValue, int columnIndex) {
	   try {
		   fis = new FileInputStream(xlfile);
	       wrb = new XSSFWorkbook(fis);
	       sheet = wrb.getSheet(xlSheet);
	       if (sheet == null) {
	    	    System.out.println("Required Sheet: "+xlSheet+" Not Found!!");
	            return -1; // sheet not found
	        }

	        Iterator<Row> allRows = sheet.iterator();

	        while (allRows.hasNext()) {
	            Row row = allRows.next();
	            Cell cell = row.getCell(columnIndex);
	            if (cell != null) {
	                String cellValue = cell.toString().trim();
	                if (cellValue.equalsIgnoreCase(targetValue.trim())) {
	                    return row.getRowNum();
	                }
	            }
	        }
	       System.out.println("Your TargetValue: "+ targetValue + "Not found...");
	       return -1;
	   }catch(Exception e) {
		   System.out.println("Error happened in getRowIndexByCellValue..."+ e);
		   return -1; // not found  
	   }         
   }
   
   public static void setCellData(String xlfile,String xlsheet,int rowindex,int colindex,String data) throws IOException {
	   
	   fis = new FileInputStream(xlfile);
	   wrb = new XSSFWorkbook(fis);
	   sheet = wrb.getSheet(xlsheet);
	   row = sheet.getRow(rowindex);
	   cell = row.createCell(colindex);
	   cell.setCellValue(data);
	   
	   fos = new FileOutputStream(xlfile);
	   wrb.write(fos);
	   wrb.close();
	   fis.close();
	   fos.close();  
	   
   }
   
  public static void createCellData(String xlfile,String xlsheet,String[][] data) throws IOException {
	   
	 wrb = new XSSFWorkbook();
	 if(wrb.getSheet(xlsheet)==null) {sheet = wrb.createSheet(xlsheet);}
	 else { sheet = wrb.getSheet(xlsheet);}
	 
	 for(int i=0;i<data.length;i++) {
		  row = sheet.createRow(i);
	   for(int j=0;j<data[i].length;j++) {
		   cell = row.createCell(j);
		   cell.setCellValue(data[i][j]);   
	   } 
    } 
	 fos = new FileOutputStream(xlfile);
	   wrb.write(fos); 
	    fos.close(); 
	     wrb.close();
    }
  
  public static List<Integer> getRowIndicesByCellValue(String xlfile, String xlSheet, String targetValue, int columnIndex) {
	    List<Integer> matchingRows = new ArrayList<>();

	    try (FileInputStream fis = new FileInputStream(xlfile);
	         XSSFWorkbook wrb = new XSSFWorkbook(fis)) {

	    	XSSFSheet sheet = wrb.getSheet(xlSheet);
	        if (sheet == null) {
	            System.out.println("Sheet not found: " + xlSheet);
	            return matchingRows;
	        }

	        Iterator<Row> allRows = sheet.iterator();
	        while (allRows.hasNext()) {
	            Row row = allRows.next();
	            Cell cell = row.getCell(columnIndex);

	            if (cell != null) {
	                String cellValue = cell.toString().trim();
	                if (cellValue.equalsIgnoreCase(targetValue)) {
	                    matchingRows.add(row.getRowNum());
	                }
	            }
	        }

	        if (matchingRows.isEmpty()) {
	            System.out.println("No rows found with value: " + targetValue);
	        }

	    } catch (Exception e) {
	        System.out.println("Error in getRowIndicesByCellValue: " + e.getMessage());
	    }

	    return matchingRows;
	}
  
	 public static List<List<String>> getSimilarDataList(String xlfile, String mySheet, String myTarget, int tarColum, int readTill){
			List<List<String>> collector = new ArrayList<>();
			try {
				  List<Integer> allMatches = getRowIndicesByCellValue(xlfile, mySheet, myTarget, tarColum);
		          for(Integer everyIdx : allMatches) {
		        	  if(everyIdx < 0) { System.out.println("matching data not found..."); continue; }
		       	    List<String> itemMaker = new ArrayList<String>();
		       	   	  for(int i=1; i<=readTill; i++) {
		       		    itemMaker.add(getCellData(xlfile, mySheet, everyIdx, i)); 
		       	      }
		       	     collector.add(itemMaker);
		          }
			}catch(Exception e) {
				 System.out.println("Error in getSimilarDataList: "+e.getMessage());
			}
		 return collector;
	  }
	 
	public static List<String> getDataList(String xlfile, String mySheet, String myTarget, int tarColum, int readTill){
		List<String> myData = new ArrayList<String>();
		try {
			int targetVoucherIdx = getRowIndexByCellValue(xlfile, mySheet, myTarget, tarColum);   
			if(targetVoucherIdx >= 0) {
	           for(int i=1; i<=readTill; i++) {
	        	   myData.add(getCellData(xlfile,mySheet,targetVoucherIdx, i)); 
	           }    
			}else System.out.println("Required Item Not Found In Target Column "+ myTarget); 
		}catch(Exception e) {
			System.out.println("Error in getDataList: "+e.getMessage());
		}
	   return myData;
	}
	
	public static List<Object> makeBillData(String xlfile, String mySheet, String myTarget, int tarColum, int readTill) {
		Map<String, String> BillDatas = new HashMap<String,String>();
        List<String> BillType = new ArrayList<String>();
		try {
			   int targetVoucherIdx = getRowIndexByCellValue(xlfile,mySheet,myTarget,tarColum);
	           // add~
	           if(mySheet.toLowerCase().contains("add")) BillType.add(0, "ADD");
	           else if(mySheet.toLowerCase().contains("update")) BillType.add(0, "EDIT");
	           for(int i=1; i<=readTill; i++) {
	        	   BillType.add(i, getCellData(xlfile,mySheet,targetVoucherIdx, i)); 
	           } 
	        
	           if(BillType.get(1).equalsIgnoreCase("On account")) {
	        	   String Amount = BillType.get(4);
	        	   BillDatas.put("amount", BillType.get(4));
	        	   BillType.remove(Amount);
	        	   // removing empties ~
	        	   BillType = BillType.stream()
	                                        .filter(s -> !s.trim().isEmpty())
	                                        .collect(Collectors.toList());
	           }else if(BillType.get(1).equalsIgnoreCase("Advance") || BillType.get(1).equalsIgnoreCase("Agst Ref") || BillType.get(1).equalsIgnoreCase("New Ref")) {
	        	   String DATE = BillType.get(2); 
	        	   String NAME = BillType.get(3); 
	        	   String AMOUNT = BillType.get(4);
	        	   BillDatas.put("duedate", DATE); BillDatas.put("name",NAME); BillDatas.put("amount",AMOUNT);
	        	   // after added required elements to map removing those only form the below list ~
	        	   BillType.removeAll(List.of(DATE,NAME,AMOUNT));
	           }
		}catch(Exception e) {
			 System.out.println("Error in makeBillData..."+ e.getMessage());
		}
	   return new ArrayList<Object>(List.of(BillDatas,BillType));
	}
	
	public static int getMatchedDataIndex(String xlfile, String mySheet, Set<String> myTargets){
		boolean found = false;
		try { 
			   fis = new FileInputStream(xlfile);
		       wrb = new XSSFWorkbook(fis);
		       sheet = wrb.getSheet(mySheet);
		       if(sheet == null) {
		    	    System.out.println("Required Sheet: "+mySheet+" Not Found!!");
		            return -1; // sheet not found empty list
		       }
                
		        Iterator<Row> allRows = sheet.iterator();
                while(allRows.hasNext()) {
                	Row row = allRows.next();
                	Set<String> rowContents = new HashSet<String>();
                    for(int i=row.getFirstCellNum(); i<row.getLastCellNum(); i++) {
                	      Cell cell = row.getCell(i);
                	      if(cell!=null) {
                	    	  rowContents.add(cell.toString().toLowerCase().trim());
                	      }   
                    }
                    boolean allMatched = myTargets.stream().map(String::toLowerCase).allMatch(rowContents::contains);
                    if(allMatched) {found = true; System.out.println("Founded Match:=> "+rowContents); return row.getRowNum();}
                }
           if(!found) System.out.println("No matching data found for: "+myTargets);    
		}catch(Exception e) {
			System.out.println("Error in getMatchedData.."+ e);
		}
		return -1;
	}
}
