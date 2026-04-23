package pages;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;


public class ItemsLocator extends PageLocator{
	static WebDriverWait itmDW;
    //Constructor ~
    public ItemsLocator(AppiumDriver driver){
    	super(driver);
    	itmDW = new WebDriverWait(driver, Duration.ofSeconds(1)); 
    } 
    
    //Locators ~ 
    private By itemsMenu = By.xpath("(//android.widget.ImageView[contains(@content-desc,'Items')])[2]");
    private By itemsBack = By.xpath(".//android.view.View[@content-desc='Items']//preceding-sibling ::android.widget.Button");
    private By itemsSearchIcon = By.xpath("//android.view.View[@content-desc='Items']//following-sibling :: android.view.View[1]");
    private By itemsSearchInput = By.xpath("//android.widget.EditText[1]");
    private By itemPdf = By.xpath("//android.view.View[@content-desc='Items']//following-sibling :: android.widget.ImageView[1]");
    private By itemSummary = By.xpath("//android.widget.Button[contains(@content-desc,'SUMMARY')]");
    private By itemGroup = By.xpath("//android.widget.Button[contains(@content-desc,'GROUP')]");
    private By itemCategory = By.xpath("//android.widget.Button[contains(@content-desc,'CATEGORY')]");
    private By itemShowAll = By.xpath("//android.view.View [@content-desc='Show All']");   
    private By itemInStock = By.xpath("//android.view.View [@content-desc='In Stock']");
    private By itemNotInStock = By.xpath("//android.view.View [@content-desc='Not In Stock']");
    private By negativeStock = By.xpath("//android.view.View [@content-desc='Negative Stock']");
    private By summaryList = By.xpath("(//android.view.View/android.view.View)[18]/android.view.View[@content-desc]");
    private By foundSmryItemListAfterSearch = By.xpath("//android.view.View[contains(@content-desc, 'Qty')]//following ::*//android.view.View[@content-desc][1]");
    private By custosupplierSearch = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//following :: android.widget.EditText[1]");
    
    private By groupSearchBox = By.xpath("//android.widget.Button[contains(@content-desc,'CATEGORY')]//following-sibling :: android.widget.EditText[1]");
    private By groupNameSort = By.xpath("//android.view.View [contains(@content-desc,'Name')]");
    private By groupClosingValueSort = By.xpath("//android.view.View [contains(@content-desc,'Closing Value')]");
    private By groupList = By.xpath("(//android.view.View/android.view.View)[12]/android.view.View[@content-desc]");
    private By groupItemStockList = By.xpath("(//android.view.View/android.view.View)[12]//android.view.View[@content-desc]");
    
    private By categorySearch = By.xpath("//android.widget.Button[contains(@content-desc,'CATEGORY')]//following-sibling :: android.widget.EditText[1]");
    private By categoryNameSort = By.xpath("//android.view.View [contains(@content-desc,'Name')]");
    private By categoryClosingValueSort = By.xpath("//android.view.View [contains(@content-desc,'Closing Value')]");
    private By categoryList = By.xpath("(//android.view.View/android.view.View)[12]//android.view.View[@content-desc]");
    // common loc for Groups and Category ~
    private By selectedGrpCgrySearchIcon = By.xpath("//android.view.View[@content-desc='In Stock']//preceding :: android.view.View[1]");
    private By foundGrpCgryItemListAfterSearch = By.xpath("//android.view.View[contains(@content-desc, 'Negative Stock')]//following ::*//android.view.View[@content-desc][1]");
    
    // after Read and selected item ~
    private By itemBack = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//preceding :: android.widget.Button[1]");
    private By myItemInformation = By.xpath("(//android.widget.ImageView[contains(@content-desc, ' - ')]//preceding :: android.view.View[1])[1]");
    private By myItemSummary = By.xpath(".//android.view.View[@content-desc='Summary']");
    private By myItemSummaryGroupList = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//following :: *//android.view.View/android.view.View/android.view.View[@content-desc]");
    private By myItemCustomers = By.xpath(".//android.view.View[@content-desc='Customers']");
    private By myItemCustomersList = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//following ::android.view.View[11]//android.view.View[@content-desc]");
    private By myItemSuppliers = By.xpath(".//android.view.View[@content-desc='Suppliers']");
    private By myItemSuppliersList = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//following ::android.view.View[11]//android.view.View[@content-desc]");
    private By myItemGroupMonthWiseList = By.xpath(".//android.view.View[contains(@content-desc, 'TOTAL')]//following-sibling :: *//android.view.View[@content-desc]"); // need to change loc
    private By myItemGroupTotalWise = By.xpath(".//android.view.View[contains(@content-desc, 'TOTAL')]");
    private By selectedItemSearch = By.xpath("//android.widget.Button/following-sibling :: android.view.View[2]");
    
    // selected item total turn over, what are the parties related with that item ~
    private By itemTotalAmt = By.xpath("//android.view.View[@content-desc='Total']//following-sibling :: android.view.View[@content-desc][1]");
    private By itemDateSort = By.xpath("//android.view.View[contains(@content-desc,'Date')]");
    private By itemAmtSort = By.xpath("//android.view.View[contains(@content-desc,'Amount')]");
    protected By itemHoldersList = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//following-sibling ::*//android.view.View[@content-desc]");
    private By MYITEM_BACK = By.xpath("(.//android.widget.Button)[1]");
    private By partyTransActionList = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//following-sibling ::*//android.view.View[@content-desc]");
    
    // sorting locators ~ 
    private By nameSort = By.xpath("//android.view.View [contains(@content-desc,'Name')]");
    private By qtySort = By.xpath("//android.view.View [contains(@content-desc,'Qty')]");
    private By closingValueSort = By.xpath("//android.view.View[contains(@content-desc, 'Closing Value')]");
    private By lastSoldDateSort = By.xpath("//android.view.View[contains(@content-desc, 'Last Sold Date')]");
    private By dateSort = By.xpath("//android.view.View[contains(@content-desc, 'Date')]");
    private By amtSort = By.xpath("//android.view.View[contains(@content-desc, 'Amount')]");
    
    // normalizeTagNames
    // Methods ~
    public void itemsReader(String category, String summaryCategory) {
    	try {
    		clickBy(itemsMenu);
    		Thread.sleep(1000);
    		By option = null;
    		By optionList = null;
    		By SumryCategory = null;
    		int maxView = 0;
    		if(category.toLowerCase().equals("summary")) {
    			maxView = 6;
    			option = itemSummary; optionList = summaryList;
    			// sub-category selection ~
    			switch(summaryCategory.toLowerCase()) {
    			  case "show all" : { SumryCategory = itemShowAll; break; }
    			  case "in stock" : { SumryCategory = itemInStock; break; }
    			  case "not in stock" : { SumryCategory = itemNotInStock; break; }
    			  case "negative stock" : { SumryCategory = negativeStock; break; }
    			  default : pagelogger.info("Invalid summary-option: "+ summaryCategory);
    			}
    		}
    		else if(category.toLowerCase().equals("group")) { maxView = 10; option = itemGroup; optionList = groupList;}
    		else if(category.toLowerCase().equals("category")) { maxView = 10; option = itemCategory; optionList = categoryList;}
    		// going to that section ~
    		if(option!=null) {
    			clickBy(option);
    			if(category.toLowerCase().equals("summary")) clickBy(SumryCategory);
    		 }
    		List<String> RECEIVED_LIST = ListScroller(maxView, optionList, "");  
    		if(RECEIVED_LIST.size() < 1) {
    			System.out.println("No Items found inside "+category); return;
    		}else {
    			RECEIVED_LIST.stream().forEach(System.out :: println);
    			Thread.sleep(1000);
    			wbd.until(ExpectedConditions.presenceOfElementLocated(itemsBack)).click();
    			Thread.sleep(1000);
    			clickBy(itemsMenu);
    			Thread.sleep(1000);
    		}
    	    // selecting every item and enter into each profile ~	
    		Queue<SimpleEntry<By, By>> profiles = new ArrayDeque<>();
			AtomicBoolean isSummary = new AtomicBoolean(false);
			if(category.toLowerCase().equals("summary")) {
				profiles.add(new SimpleEntry<By, By>(myItemSummary, myItemSummaryGroupList));
    			profiles.add(new SimpleEntry<By, By>(myItemCustomers, myItemCustomersList)); 
    			profiles.add(new SimpleEntry<By, By>(myItemSuppliers, myItemSuppliersList));
    			isSummary.set(true);
			}
			if(category.toLowerCase().equals("group") || category.toLowerCase().equals("category")) { 
				profiles.add(new SimpleEntry<By, By>(itemInStock, groupItemStockList));
    			profiles.add(new SimpleEntry<By, By>(itemNotInStock, groupItemStockList));
    			profiles.add(new SimpleEntry<By, By>(negativeStock, groupItemStockList));
			}

    	  for(String OPTION :RECEIVED_LIST) {
    			List<String> currOption = ListScroller(maxView, optionList, OPTION);
    			System.out.println("Clicked Item:"+ currOption);
    			//financialYearSelector("01 Apr 25 - 31 Mar 26", true);
    		
    			AtomicInteger frameSize = new  AtomicInteger(0);
    			AtomicInteger iCounter = new  AtomicInteger(0);
    			AtomicReference<String> profileName = new AtomicReference<>(null);
    			profiles.stream().forEach( choice -> {
    				try { 
    					int i = iCounter.getAndIncrement();
    					if(i == 0) { 
    						if(isSummary.get()) { profileName.set("SUMMARY"); frameSize.set(11);}
    					                    else{ profileName.set("IN STOCK"); frameSize.set(8);} 
    					}
    					else if(i == 1) { 
    						if(isSummary.get()) { profileName.set("CUSTOMERS"); frameSize.set(9);}
    					                    else{ profileName.set("NOT IN STOCK"); frameSize.set(8);} 
    					}
    					else if(i == 2) { 
    						if(isSummary.get()) { profileName.set("SUPPLIERS"); frameSize.set(9);}
    					                   else { profileName.set("NEGATIVE STOCK"); frameSize.set(8);} 
    					}
    					Thread.sleep(1000);
    					itmDW.until(ExpectedConditions.presenceOfElementLocated(choice.getKey())).click();
        				List<String> myRecords= ListScroller(Integer.parseInt(frameSize.toString()), choice.getValue(), "");
        				if(myRecords.size() < 1) {
        					System.out.println("No records found under selected Profile: "+profileName);
        				}else {
        					System.out.println("Selected Item: "+ currOption +" Selected Profile: "+ profileName);
        					myRecords.stream().forEach(System.out :: println);
        				}
        			    Thread.sleep(1000);
    				}catch(Exception e) {
    					System.out.println("Exception occured inside profiles stream... "+e);
    				}
    			});
    			wbd.until(ExpectedConditions.presenceOfElementLocated(MYITEM_BACK)).click();
    			pagelogger.info("MyITEM BACK BUTTON CLICKED...");
    			try {
    				Thread.sleep(1000); // 
    				if(itmDW.until(ExpectedConditions.presenceOfElementLocated(financialYear))!=null) { 
    					System.out.println("App's unExpected Behaviour Happened;And OverCome From it :)"); clickBy(itemsMenu);
    				}
    			}catch(Exception e) {
    				System.out.println("All Goes Well..");
    			}
    		}
    	    // HIT BACKS ~
    	    Thread.sleep(1000); // 
			wbd.until(ExpectedConditions.presenceOfElementLocated(itemsBack)).click();
			pagelogger.info("ITEM-MENU-BACK-BUTTON HITTED...");
    	}catch(Exception e) {
    		pagelogger.info("Error happened in itemsReader... ");
    		e.printStackTrace();
    		itemHitBacks();
    	}
    }
    
  public List<Collection<String>> readAndDoItem(String category,String summaryCategory, String myItem, String myItemMenu, String myItemGroup, String myItemGroupOption, String myParty, String division) {
    	// EXPORTING DATA ~
    	List<String> XP_DATA = new ArrayList<String>();
        Set<String> MYITEM_RELATEDPARTY = new HashSet<String>();
    	try {
    		clickBy(itemsMenu);
    		Thread.sleep(1000);
    		By option = null;
    		By optionList = null;
    		By SumryCategory = null;
    		if(category.toLowerCase().equals("summary")) { 
    			option = itemSummary; optionList = summaryList;
    			// sub-category selection ~
    			switch(summaryCategory.toLowerCase()) {
    			  case "show all" : { SumryCategory = itemShowAll; break; }
    			  case "in stock" : { SumryCategory = itemInStock; break; }
    			  case "not in stock" : { SumryCategory = itemNotInStock; break; }
    			  case "negative stock" : { SumryCategory = negativeStock; break; }
    			  default : pagelogger.info("Invalid summary-option: "+ summaryCategory);
    			}
    		}
    		else if(category.toLowerCase().equals("group")) { option = itemGroup; optionList = groupList;}
    		else if(category.toLowerCase().equals("category")) { option = itemCategory; optionList = categoryList;}
    		// going to that section if it's summary ~
    		if(option!=null) {
    			clickBy(option);
    			if(category.toLowerCase().equals("summary")) clickBy(SumryCategory);
    		}
      // MAJOR CAT 1 ~
      List<String> SELECTED_ITEM = null;
      if(category.toLowerCase().equals("summary")) {
    		// selecting prefered item ~
    		SELECTED_ITEM = ListScroller(6, optionList, myItem);
    		if(SELECTED_ITEM.size() < 1){ itemHitBacks(); System.out.println("No Items found in "+category+" "+summaryCategory); return null; }
    		//..
      }
      // MAJOR CAT 2 ~
      else if(category.toLowerCase().equals("group") || category.toLowerCase().equals("category")) {
        	// selecting divison ~
        	List<String> SELECTED_ITEMDIV = ListScroller(10, optionList, division);
			if(SELECTED_ITEMDIV.size() < 1) {
				System.out.println("No Kind Of Division: "+division+" Found Inside: "+category); itemHitBacks(); return null; //***
			}
			// selecting stock cateory under selected division ~
		    Thread.sleep(1000);
		    By stockCategory = null;
		    switch(summaryCategory.toLowerCase()) {
			  case "in stock" : { stockCategory = itemInStock; clickBy(stockCategory); break; } 
			  case "not in stock" : { stockCategory = itemNotInStock; clickBy(stockCategory); break; }
			  case "negative stock" : { stockCategory = negativeStock; clickBy(stockCategory); break; }
			  default : pagelogger.info("Invalid stock summary-option under: "+ summaryCategory);
			}
		    int viewCap = category.toLowerCase().equals("group") ? 10 : 8;
		    SELECTED_ITEM = ListScroller(viewCap, groupItemStockList, myItem); // 10 8
			if(SELECTED_ITEM.size() < 1) {
				System.out.println("No Item found under "+summaryCategory); itemHitBacks(); return null; //***
			} 
        }
        /*****/
        // selected Items detailed view ~
		Thread.sleep(1000);
		By itemSubView = null;
		By itemSubViewList = null;
		switch(myItemMenu.toLowerCase()) { 
		  case "summary" : { itemSubView = myItemSummary; clickBy(itemSubView); itemSubViewList= myItemSummaryGroupList; break; }
		  case "customers" : { itemSubView = myItemCustomers; clickBy(itemSubView); itemSubViewList= myItemCustomersList; break; }
		  case "suppliers" : { itemSubView = myItemSuppliers;  clickBy(itemSubView); itemSubViewList= myItemSuppliersList; break; }
		}

		if(myItemMenu.toLowerCase().equals("customers") || myItemMenu.toLowerCase().equals("suppliers")) {
			List<String> SELECTED_PARTY = ListScroller(9, itemSubViewList, myParty);
			if(SELECTED_PARTY.size() < 1){ 
				if(myItemMenu.toLowerCase().equals("customers")){ System.out.println("No Customers found under "+myItem); itemHitBacks(); return null; }//***
				if(myItemMenu.toLowerCase().equals("suppliers")){ System.out.println("No Suppliers found under "+myItem); itemHitBacks(); return null; }//***
			}
			
	  		 // After selecting particular item, gettin no of times that same party had made business with that particular item ~
	  		 Thread.sleep(1000);
	  		 // gettin total displayed for that item ~ 
	  		 String itemTotalAmtInMyItems = wbd.until(ExpectedConditions.presenceOfElementLocated(itemTotalAmt)).getAttribute("content-desc"); // DATA_sTORE
	  		
	  		 XP_DATA = ListScroller(9, partyTransActionList, "");
	  		 if(XP_DATA.size() < 1) {
	  			System.out.println("No Parties found under "+myItem); itemHitBacks(); return null;
	  		 }     
	  		 XP_DATA.add(0, itemTotalAmtInMyItems); // DATA_sTORE
	  		 //Hittin Backs ~
	  		 itemHitBacks();
	  		 return new ArrayList <>(List.of(XP_DATA)); // ArrList
		}
		else if(myItemMenu.toLowerCase().equals("summary")) {
			 List<String> SELECTED_ITEMGRP = ListScroller(11, itemSubViewList, myItemGroup);
			 if(SELECTED_ITEMGRP.size() < 1) {
					System.out.println("No Groups found under "+myItem); itemHitBacks(); return null; //***
			 }
			 Thread.sleep(1500);
			 String totalPreviewContent = ""; // DATA_sTORE
	  		 String myMonthTotalPreviewContent = ""; // DATA_sTORE
	  		 List<String> allMonthTotal = null; // DATA_sTORE 
	  		 List<WebElement> receivedGroups = null; 
			 // gettin info ~
			 WebElement total = wbd.until(ExpectedConditions.presenceOfElementLocated(myItemGroupTotalWise));
			 totalPreviewContent = total.getAttribute("content-desc");
	
			 List<WebElement> monthWise = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myItemGroupMonthWiseList));
		     // get available months for that item ~
		     allMonthTotal = monthWise.stream().map(month -> month.getAttribute("content-desc")).collect(Collectors.toList());
				
		     // ACTION WITH THAT ITEM ~
			 if(myItemGroupOption.toLowerCase().equals("total")) { // selecting total value ~
				 total.click();
			 }
			 if(!myItemGroupOption.toLowerCase().equals("total")) { // selecting item status on particular month ~
			    	WebElement monthTotal = monthWise.stream().filter(month -> month.getAttribute("content-desc").toLowerCase().contains(myItemGroupOption.toLowerCase()))
			    	                        .collect(Collectors.toList()).get(0);
			    	myMonthTotalPreviewContent = monthTotal.getAttribute("content-desc");
			    	monthTotal.click();
			  }
			 // After selecting particular item, gettin list of same parties related with the item ~
	  		 Thread.sleep(1000);
	  		 // gettin total displayed for that item ~ 
	  		 String itemTotalAmtInMyItems = wbd.until(ExpectedConditions.presenceOfElementLocated(itemTotalAmt)).getAttribute("content-desc"); // DATA_sTORE 
	  		 MYITEM_RELATEDPARTY.addAll(ListScroller(9, itemHoldersList, ""));
				if(MYITEM_RELATEDPARTY.size() < 1) {
					System.out.println("No Parties found under "+myItem); itemHitBacks(); return null; //***
				}
				        		
	  		 //Hittin Backs ~ MYITEM_BACK
	  		 itemHitBacks();
	  		 if(myItemGroupOption.toLowerCase().equals("total")){
	  			XP_DATA.add(SELECTED_ITEM.get(0));
	  			XP_DATA.add(totalPreviewContent);
	  			XP_DATA.add(itemTotalAmtInMyItems);
	  			return new ArrayList <>(List.of(XP_DATA, allMonthTotal, MYITEM_RELATEDPARTY)); // ArrList, ArrList, Set
	  		 }else {
	  			XP_DATA.add(SELECTED_ITEM.get(0));
	  			XP_DATA.add(myMonthTotalPreviewContent);
	  			XP_DATA.add(itemTotalAmtInMyItems);
	  			return new ArrayList <>(List.of(XP_DATA, MYITEM_RELATEDPARTY)); // ArrList, Set
	  		}
       }

      return null; // &*&*&*&*
     }catch(Exception e) {
    		pagelogger.info("Error happened in readAndDoItem... ");
    		e.printStackTrace();
    		return new ArrayList <>(); // none
     }
 }
  
  private void itemHitBacks() {
	  boolean check = false;
	  try {
		
  		while(!check) {
  			Thread.sleep(1000);
  			try {
	  			WebElement itemMenuBack = wbd.until(ExpectedConditions.presenceOfElementLocated(itemsBack));
	  			if(itemMenuBack.isEnabled()){ itemMenuBack.click(); check = false; break; }
	  		}catch(Exception e) {
	  			pagelogger.info("itemMenuBack is not displayed...");
	  		}
      		wbd.until(ExpectedConditions.presenceOfElementLocated(MYITEM_BACK)).click();
  		} 
  		Thread.sleep(1000);
	  }catch(Exception e) {
		  pagelogger.info("Error happened in itemHitBacks... ");
	  }
  }
  
  public List<String> ListScroller(int frameSize, By optionsList, String myTarget) {
	  List<String> selectedOptionContent = new ArrayList<String>(); // DATA_sTORE
	  try {
  		//selecting prefered item ~
  		Thread.sleep(1000);
  		boolean found = false;
  		int viewSize = 1;
  		String prevContent = "";
  		List<WebElement> receivedItems = null;
  		while(!found) {
  			if(viewSize > frameSize) {
  				    viewSize = 1;
  				    WebElement CurrentfirstOption = receivedItems.get(0);
	    			WebElement CurrentlastOption = receivedItems.get(receivedItems.size()-1);
	    			   
	   			    int ElementLoc_1 = CurrentfirstOption.getLocation().getY() + CurrentfirstOption.getSize().getHeight() /2; // current list 1st element 
	   			    int ElementLoc_2 = CurrentlastOption.getLocation().getY() + CurrentlastOption.getSize().getHeight() /2;   // current list last element
	   			     
	   			    // location calc ~
	   			    int deviceHeight = driver.manage().window().getSize().height;
	   		        float from = (float) ElementLoc_2 / deviceHeight;
	   		        float to = (float) ElementLoc_1 / deviceHeight;
	   				verticalSwipe(from, to); //0.9f 0.4f //swipe up
	    			Thread.sleep(2000);
  			}
  			try {
  				receivedItems = itmDW.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionsList));
  			}catch(Exception e) {
  				System.out.println("THIS PAGE CONTAINS LIST OF 0 ELEMENTS..."); 
  				return selectedOptionContent; //***
  			}
  			
  			String curListLastOption = receivedItems.get(receivedItems.size()-1).getAttribute("content-desc");
  			// if same then immediately break ~
  			if(curListLastOption.equals(prevContent)) break;
  			// get the list last item after read it ~
  			prevContent = receivedItems.get(receivedItems.size()-1).getAttribute("content-desc");
  			for(WebElement item :receivedItems) {
  				 viewSize++;
  				 String optionContext = item.getAttribute("content-desc");
  				 if(!myTarget.isEmpty() && myTarget !=null) {
  	  				 if(optionContext.toLowerCase().contains(myTarget.toLowerCase())) {
  	  					 selectedOptionContent.add(optionContext);
  	  					 item.click(); found=true; break; 
  	  			     } 
  				 }else {
  					//System.out.println(partyContent);
  					selectedOptionContent.add(optionContext); // DATA_sTORE
  				 }
  		    }
  		}
  		  return selectedOptionContent.stream().distinct().collect(Collectors.toList());
	  }catch(Exception e) {
		  pagelogger.info("Error Happened in ListScroller..."+ e);
		  itemHitBacks();
		  return selectedOptionContent;
	  }
   }
  
  public void itemSearch(String category, String smryCategory, String grpCgryDivision ,String myProfile, String myGroup, String myGroupOption, String myTarItem, String myTarParty) {
	   try {
	  		clickBy(itemsMenu);
	  		Thread.sleep(1000);
    		By optionList = null;
    		By searchField = null;
    		WebElement searchBox = null;
      		WebElement foundMatch = null;
    		int maxView = 0;
    		
    		if(category.toLowerCase().equals("summary")) {
    			maxView = 6;
    			clickBy(itemSummary); optionList = summaryList;
    			// sub-category selection ~
    			Thread.sleep(1000);
    			switch(smryCategory.toLowerCase()) {
    			  case "show all" : { clickBy(itemShowAll);break; }
    			  case "in stock" : { clickBy(itemInStock);break; }
    			  case "not in stock" : { clickBy(itemNotInStock);break; }
    			  case "negative stock" : { clickBy(negativeStock);break; }
    			  default : pagelogger.info("Invalid summary-option: "+ smryCategory);
    			}
    			
    			//*** going to that search ~ itemsSearch
        		Thread.sleep(1000);
        		searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(itemsSearchIcon)); // 
        		searchBox.click(); 
        		Thread.sleep(1000);
        		searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(itemsSearchInput));
        		searchBox.click(); searchBox.clear(); searchBox.sendKeys(myTarItem);
        		Thread.sleep(1000);
        		foundMatch = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(foundSmryItemListAfterSearch)).get(0);
        		foundMatch.click();
    		}
    		if(category.toLowerCase().equals("group") || category.toLowerCase().equals("category")) {
    			switch(category.toLowerCase()) {
    			   case "group" : { maxView = 10; clickBy(itemGroup); optionList = groupList; searchField = groupSearchBox; break;}
    			   case "category" : { maxView = 10; clickBy(itemCategory); optionList = categoryList; searchField = categorySearch; break;}
    			}
    			Thread.sleep(1000);
    			// groupSearchBox groupList groupItemStockList categorySearch categoryList
    			// searching and selecting item group under category (eg. Group > First Aid)
    			searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(searchField)); // selectedGrpCgrySearchIcon foundGrpCgryItemListAfterSearch
        		searchBox.click(); searchBox.clear(); searchBox.sendKeys(grpCgryDivision);
        		Thread.sleep(1000);
        		foundMatch = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(optionList)).get(0);
        		foundMatch.click();
        		Thread.sleep(1000);
        		// searching item under selected group (eg. first aid)
        		searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(selectedGrpCgrySearchIcon));
        		searchBox.click();
        		Thread.sleep(1000); // itemsSearchInput
        		searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(itemsSearchInput));
        		searchBox.click(); searchBox.clear(); searchBox.sendKeys(myTarItem);
        		Thread.sleep(1000);
        		foundMatch = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(foundGrpCgryItemListAfterSearch)).get(0);
        		foundMatch.click();
    		}
    		// selected items Summary | Customers | Suppliers ~
    		Thread.sleep(1000);
	        By itemSubViewList = null;
	        switch(myProfile.toLowerCase()) { 
	    		case "summary" : { clickBy(myItemSummary);     itemSubViewList= myItemSummaryGroupList; break; }
	    		case "customers" : { clickBy(myItemCustomers); itemSubViewList= myItemCustomersList; break; }
	    		case "suppliers" : { clickBy(myItemSuppliers); itemSubViewList= myItemSuppliersList; break; }
	    	}
		    if(myProfile.toLowerCase().equals("summary")) { //myGroup
		    	 List<String> SELECTED_ITEMGRP = ListScroller(11, itemSubViewList, myGroup);
			   	  if(SELECTED_ITEMGRP.size() < 1) {
			   		 System.out.println("No Groups found under "+myTarItem); itemHitBacks(); return; //***
			   	  }
		   		  Thread.sleep(1500);
		   		  WebElement total = wbd.until(ExpectedConditions.presenceOfElementLocated(myItemGroupTotalWise));
		   		  // ACTION WITH THAT ITEM ~
		   	      if(myGroupOption.toLowerCase().equals("total")) total.click();  // selecting total option ~
		
		   		  if(!myGroupOption.toLowerCase().equals("total")) { // selecting item status on particular month ~
		   				List<WebElement> monthWise = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myItemGroupMonthWiseList));
		   		        // get available months for that item ~
		   				WebElement monthTotal = monthWise.stream().filter(month -> 
		   				                                                     month.getAttribute("content-desc").toLowerCase().contains(myGroupOption.toLowerCase()))
		                                                                     .collect(Collectors.toList()).get(0);
		                monthTotal.click();
		   	      }
		   }
		   else if(myProfile.toLowerCase().equals("customers") || myProfile.toLowerCase().equals("suppliers")) {
		    	  // searching inside customer / supplier ~ 
		    	  searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(custosupplierSearch)); 
		    	  searchBox.click(); searchBox.clear(); searchBox.sendKeys(myTarParty);
		    	  Thread.sleep(1000);
		    	  foundMatch = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(itemSubViewList)).get(0);
		    	  foundMatch.click();
		    	  Thread.sleep(1000); 
		   }
    	   // searching party transaction for the selected item ~
    	   Thread.sleep(1000);
		   searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(selectedItemSearch));
		   searchBox.click(); 
		   Thread.sleep(1000);
    	   searchBox = wbd.until(ExpectedConditions.presenceOfElementLocated(itemsSearchInput));
		   searchBox.click(); searchBox.clear(); searchBox.sendKeys(myTarParty); // itemHoldersList
		   // show all parties related to my search
		   System.out.println("SEARCHED PARTY: "+myTarParty +"related to ITEM: "+ myTarItem);
		   ListScroller(9, itemHoldersList, "").stream().forEach(System.out :: println);
		   Thread.sleep(1000);
		   itemHitBacks();
	   }catch(Exception e) {
		    pagelogger.info("Error happened in itemSearch... "+ e);
		    itemHitBacks();
	   }
   }
  
  public void sortChecker(String category, String smryCategory, String grpCgryDivision , String grpCgryStockOption, String myProfile, String myGroup, String myGroupOption, String myTarItem, String myTarParty) {
	  try {
		clickBy(itemsMenu);
  		Thread.sleep(1000);
  		By optionList = null;
		int maxView = 0;
		
		if(category.toLowerCase().equals("summary")) {
			maxView = 6;
			clickBy(itemSummary); optionList = summaryList;
			// sub-category selection ~
			Thread.sleep(1000);
			switch(smryCategory.toLowerCase()) {
			  case "show all" : { clickBy(itemShowAll);break; }
			  case "in stock" : { clickBy(itemInStock);break; }
			  case "not in stock" : { clickBy(itemNotInStock);break; }
			  case "negative stock" : { clickBy(negativeStock);break; }
			  default : pagelogger.info("Invalid summary-option: "+ smryCategory);
			}
		     // sort checker ~ nameSort qtySort closingValueSort lastSoldDateSort dateSort amtSort
			List<SimpleEntry<String, By>> sortButtons = new ArrayList<>();
			sortButtons.add(new SimpleEntry<String, By>("Name",nameSort));
			sortButtons.add(new SimpleEntry<String, By>("Qty",qtySort));
			sortButtons.add(new SimpleEntry<String, By>("NameAndQty", null));
			nameQtySortResultAnnouncer(6, optionList, sortButtons);
			Thread.sleep(1000);
			// selectin myTarItem ~
			clickBy(nameSort); Thread.sleep(1000); // resetting the list to search for the myTarItem ~
			List<String> SELECTED_ITEM = ListScroller(6, optionList, myTarItem); // 10 8
		    if(SELECTED_ITEM.size() < 1) {
				 System.out.println("No Item found under "+category+" >> "+smryCategory); itemHitBacks(); return; //***
		     }
		}
		if(category.toLowerCase().equals("group") || category.toLowerCase().equals("category")) {
			switch(category.toLowerCase()) {
			   case "group" : { maxView = 10; clickBy(itemGroup); optionList = groupList; break;}
			   case "category" : { maxView = 10; clickBy(itemCategory); optionList = categoryList; break;}
			}
			Thread.sleep(1000);
			List<SimpleEntry<String, By>> sortButtons = new ArrayList<>();
			sortButtons.add(new SimpleEntry<String, By>("Name",nameSort));
			sortButtons.add(new SimpleEntry<String, By>("ClosingValue",closingValueSort));
			sortButtons.add(new SimpleEntry<String, By>("NameAndClosingValue", null));
			nameAmountResultAnnouncer(maxView, optionList, sortButtons);
			Thread.sleep(1000);
			clickBy(nameSort); Thread.sleep(1000); // resetting the list to search for the grpCgryDivision ~
			List<String> SELECTED_GRPDIV = ListScroller(maxView, optionList, grpCgryDivision); // selecting group 
		   	if(SELECTED_GRPDIV.size() < 1) {
		   		 System.out.println("No Item Divisions found under "+category); itemHitBacks(); return; //***
		   	}
		    // selecting stock cateory under selected division ~
			Thread.sleep(1000);
			By stockCategory = null;
			switch(grpCgryStockOption.toLowerCase()) {
				  case "in stock" : { stockCategory = itemInStock; clickBy(stockCategory); break; } 
				  case "not in stock" : { stockCategory = itemNotInStock; clickBy(stockCategory); break; }
				  case "negative stock" : { stockCategory = negativeStock; clickBy(stockCategory); break; }
				  default : pagelogger.info("Invalid stock summary-option under: "+ grpCgryStockOption);
			}
			List<String> SELECTED_ITEM = ListScroller(8, groupItemStockList, myTarItem); // 10 8
		    if(SELECTED_ITEM.size() < 1) {
				 System.out.println("No Item found under "+grpCgryStockOption); itemHitBacks(); return; //***
		    } 
		}
		// selected items Summary | Customers | Suppliers ~
		Thread.sleep(1000);
        By itemSubViewList = null;
        switch(myProfile.toLowerCase()) { 
    		case "summary" : { clickBy(myItemSummary);     itemSubViewList= myItemSummaryGroupList; break; }
    		case "customers" : { clickBy(myItemCustomers); itemSubViewList= myItemCustomersList; break; }
    		case "suppliers" : { clickBy(myItemSuppliers); itemSubViewList= myItemSuppliersList; break; }
    	}
	    if(myProfile.toLowerCase().equals("summary")) { //myGroup
	    	 List<String> SELECTED_ITEMGRP = ListScroller(10, itemSubViewList, myGroup); // selecting group
		   	  if(SELECTED_ITEMGRP.size() < 1) {
		   		 System.out.println("No Ledger Groups found under "+myTarItem); itemHitBacks(); return; //***
		   	  }
	   		  Thread.sleep(1500);
	   		  WebElement total = wbd.until(ExpectedConditions.presenceOfElementLocated(myItemGroupTotalWise));
	   		  // ACTION WITH THAT ITEM ~
	   	      if(myGroupOption.toLowerCase().equals("total")) total.click();  // selecting total option ~
	
	   		  if(!myGroupOption.toLowerCase().equals("total")) { // selecting item status on particular month ~
	   				List<WebElement> monthWise = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(myItemGroupMonthWiseList));
	   		        // get available months for that item ~
	   				WebElement monthTotal = monthWise.stream().filter(month -> 
	   				                                                     month.getAttribute("content-desc").toLowerCase().contains(myGroupOption.toLowerCase()))
	                                                                     .collect(Collectors.toList()).get(0);
	                monthTotal.click();
	   	      }
	   }
	   else if(myProfile.toLowerCase().equals("customers") || myProfile.toLowerCase().equals("suppliers")) {
		      // sort checker ~ nameSort qtySort closingValueSort lastSoldDateSort dateSort amtSort
			  List<SimpleEntry<String, By>> sortButtons = new ArrayList<>();  
			  sortButtons.add(new SimpleEntry<String, By>("Name",nameSort));
			  sortButtons.add(new SimpleEntry<String, By>("LastSoldDate",lastSoldDateSort));
			  sortButtons.add(new SimpleEntry<String, By>("NameAndLastSoldDate", null));
			  nameDateResultAnnouncer(8, itemSubViewList, sortButtons);
		      Thread.sleep(1000);
		      // select party to view > transaction with myTarItem ~
		      clickBy(nameSort); Thread.sleep(1000); // resetting the list to search for the myTarParty ~
		      List<String> SELECTED_PARTY = ListScroller(9, itemSubViewList, myTarParty);
				if(SELECTED_PARTY.size() < 1){ 
					if(myProfile.toLowerCase().equals("customers")){ System.out.println("No Customers found under "+myTarItem); itemHitBacks(); return; }//***
					if(myProfile.toLowerCase().equals("suppliers")){ System.out.println("No Suppliers found under "+myTarItem); itemHitBacks(); return; }//***
				}
	   }
	   // searching party transaction for the selected item ~
	   Thread.sleep(1000);
	   // sort checker ~ nameSort qtySort closingValueSort lastSoldDateSort dateSort amtSort
	   List<SimpleEntry<String, By>> sortButtons = new ArrayList<>();
	   sortButtons.add(new SimpleEntry<String, By>("Date",dateSort));
	   sortButtons.add(new SimpleEntry<String, By>("Amount",amtSort));
	   sortButtons.add(new SimpleEntry<String, By>("DateAndAmount", null));
	   dateAmtSortResultAnnouncer(9, itemHoldersList, sortButtons);
	   itemHitBacks();

	  }catch(Exception e) {
		  pagelogger.info("Error happened in sortChecker..."+ e);
	  }
  }
  
  public String stringSortValidator(List<String> rawData) {
	 try {
		 if (rawData.size() < 2) return "Not enough elements to determine order";

		    boolean ascending = IntStream.range(0, rawData.size() - 1)
		        .allMatch(i -> rawData.get(i).compareTo(rawData.get(i + 1)) <= 0);

		    boolean descending = IntStream.range(0, rawData.size() - 1)
		        .allMatch(i -> rawData.get(i).compareTo(rawData.get(i + 1)) >= 0);

		    if (ascending) return "Ascending Strings";
		    else if (descending) return "Descending Strings";
		    else return "Unsorted Strings";
	 }catch(Exception e) {
		 pagelogger.info("Error happened in stringSortValidator..."+ e);
		 return null;
	 }
  }
  
  public String numberSortValidator(List<Double> rawData) {
	  try {
		  if (rawData.size() < 2) return "Not enough elements to determine order";
		  boolean isAscending = IntStream.range(0, rawData.size() - 1)
				                .allMatch(i -> rawData.get(i) <= rawData.get(i + 1));
		  boolean isDescending = IntStream.range(0, rawData.size() - 1)
				                 .allMatch(i -> rawData.get(i) >= rawData.get(i + 1));
		  if (isAscending) return "Ascending Numbers";
		  else if (isDescending) return "Descending Numbers";
		  else return "Unsorted Numbers";

	  }catch(Exception e) {
		  pagelogger.info("Error happened in numberSortValidator..."+ e);
		  return null;
	  }
  }
  
  public String dateSortValidator(List<String> rawData) {
	  try {
		  if (rawData.size() < 2) return "Not enough elements to determine order";
		  // Date formatter
	      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy");

	      // Parse strings to LocalDate
	      List<LocalDate> dates = rawData.stream()
	    		                         .filter(s -> s != null && !s.trim().isEmpty())  // filter out null or blank strings
						    		     .map(s -> LocalDate.parse(s, formatter))        // parse into LocalDate
						    		     .distinct()                                     // remove duplicates
						    		     .collect(Collectors.toList());
	      
	      boolean isAscending = true;
	      boolean isDescending = true;
	      boolean allEqual = true;
	      
	      for(int i = 0; i < dates.size() - 1; i++) {
	    	    if (!dates.get(i).equals(dates.get(i + 1))) {
	                allEqual = false;
	            }
	            if (!dates.get(i).isBefore(dates.get(i + 1))) {
	                isAscending = false;
	            }
	            if (!dates.get(i).isAfter(dates.get(i + 1))) {
	                isDescending = false;
	            }
	      }
	      if (allEqual) return "Dates Are Equal";
	      else if (isAscending) return "Ascending Dates";
		  else if (isDescending) return "Descending Dates";
		  else return "Unsorted Dates";

	  }catch(Exception e) {
		  pagelogger.info("Error happened in dateSortValidator..."+ e);
		  return null;
	  }
  }
  
private void nameQtySortResultAnnouncer(int frameSize, By optionList, List< SimpleEntry<String, By> > sortBtns) {
	try {
	    int typeChanger= 0;
		while(typeChanger < 3) {                         
				String sortButton = "";
				// before sort
				List<String> BEFORE_DATA = ListScroller(frameSize, optionList, "");
				
			    if(typeChanger == 0) {
			    	sortButton = sortBtns.get(typeChanger).getKey();
			    	// after sort
					clickBy(sortBtns.get(typeChanger).getValue());
					Thread.sleep(1000);
					List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
					BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
	                                                          String [] splitContent = option.split("\n");
	                                                          return splitContent[0].trim();
	                                                      }).collect(Collectors.toList());
					AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
	                                                         String [] splitContent = option.split("\n");
	                                                         return splitContent[0].trim();
	                                                      }).collect(Collectors.toList());
					String result = stringSortValidator(BEFORE_DATA);
					System.out.println("Before sorting "+ sortButton +"Order: "+result);
					
					result = stringSortValidator(AFTER_DATA);
					System.out.println("After sorting "+ sortButton +"Order: "+result);
					
				}
			    if(typeChanger == 1) {
			    	sortButton = sortBtns.get(typeChanger).getKey();
			    	// after sort
					clickBy(sortBtns.get(typeChanger).getValue());
					Thread.sleep(1000);
					List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
					BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
	                                                          String [] splitContent = option.split("\n");
	                                                          return splitContent[1].trim();
	                                                      }).collect(Collectors.toList());
					AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
	                                                         String [] splitContent = option.split("\n");
	                                                         return splitContent[1].trim();
	                                                      }).collect(Collectors.toList());
					String result = stringSortValidator(BEFORE_DATA);
					System.out.println("Before sorting "+ sortButton +"Order: "+result);
					
					result = stringSortValidator(AFTER_DATA);
					System.out.println("After sorting "+ sortButton +"Order: "+result);
					
				}
			    if(typeChanger == 2) {
			    	sortButton = sortBtns.get(typeChanger).getKey();
			    	// after sort
			    	clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue());
					Thread.sleep(1000);
					List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
					
					String result = stringSortValidator(BEFORE_DATA);
					System.out.println("Before sorting "+ sortButton +"Order: "+result);
					
					result = stringSortValidator(AFTER_DATA);
					System.out.println("After sorting "+ sortButton +"Order: "+result);
			  }
			typeChanger++;
		}
	}catch(Exception e) {
		pagelogger.info("Error happened in nameQtySortResultAnnouncer..."+ e);
	}
  }

  private void dateAmtSortResultAnnouncer(int frameSize, By optionList, List< SimpleEntry<String, By> > sortBtns) {
	  try {
		 int typeChanger= 0;
		 while(typeChanger < 3) {                         
				 String sortButton = "";
				 // before sort
				 List<String> BEFORE_DATA = ListScroller(frameSize, optionList, "");
				 if(typeChanger == 0 || typeChanger == 2) {
				     sortButton = sortBtns.get(typeChanger).getKey();
					 // after sort
				     if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				     else clickBy(sortBtns.get(typeChanger).getValue());
				     Thread.sleep(1000);
					 List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
					 BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
						                                                String [] splitContent = option.split("\n");
				                                                        return splitContent[1].substring(0, splitContent[1].indexOf("|")).trim();
				                                                      }).collect(Collectors.toList());
					 AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
				                                                       String [] splitContent = option.split("\n");
				                                                       return splitContent[1].substring(0, splitContent[1].indexOf("|")).trim();
				                                                    }).collect(Collectors.toList());
					String result = dateSortValidator(BEFORE_DATA);
					System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
					result = dateSortValidator(AFTER_DATA);
					System.out.println("After sorting "+ sortButton +"Order: "+result);
								
				 }
				if(typeChanger == 1 || typeChanger == 2) {
				   sortButton = sortBtns.get(typeChanger).getKey();
				   // after sort
				   if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				   else clickBy(sortBtns.get(typeChanger).getValue());
				   Thread.sleep(1000);
				   List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
				   List<Double> BEFORE_AMTS = BEFORE_DATA.stream().map(option ->{ 
					                                                    String [] splitContent = option.split("\n");
					                                                    if(splitContent.length > 4) {
						                                                     try {
						                                                         return Double.parseDouble(splitContent[4].replace(",", ""));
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
													                                return Double.parseDouble(splitContent[4].replace(",", ""));
													                          }catch (NumberFormatException e) {
													                                System.out.println("Invalid number format in: " + Arrays.toString(splitContent));
													                                return 0.0;
													                          }
													                      }else { System.out.println("less string size: "+Arrays.toString(splitContent)); return 0.0; }
				                                                   }).collect(Collectors.toList());
				   
				   String result = numberSortValidator(BEFORE_AMTS);
				   System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
				   result = numberSortValidator(AFTER_AMTS);
				   System.out.println("After sorting "+ sortButton +"Order: "+result);
								
				 }
			  typeChanger++;
		   }
		}catch(Exception e) {
			pagelogger.info("Error happened in dateAmtSortResultAnnouncer..."+ e);
		} 
    }
  
  private void nameDateResultAnnouncer(int frameSize, By optionList, List< SimpleEntry<String, By> > sortBtns) {
	  try {
		 int typeChanger= 0;
		 while(typeChanger < 3) {                         
				 String sortButton = "";
				 // before sort
				 List<String> BEFORE_DATA = ListScroller(frameSize, optionList, "");
				 if(typeChanger == 0 || typeChanger == 2) {
				     sortButton = sortBtns.get(typeChanger).getKey();
					 // after sort
				     if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				     else clickBy(sortBtns.get(typeChanger).getValue());
				     Thread.sleep(1000);
					 List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
					 BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
						                                                String [] splitContent = option.split("\n");
						                                                return splitContent[0].trim();
				                                                     }).collect(Collectors.toList());
					 AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
				                                                       String [] splitContent = option.split("\n");
				                                                       return splitContent[0].trim();
				                                                   }).collect(Collectors.toList());
					String result = stringSortValidator(BEFORE_DATA);
					System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
					result = stringSortValidator(AFTER_DATA);
					System.out.println("After sorting "+ sortButton +"Order: "+result);
								
				 }
				if(typeChanger == 1 || typeChanger == 2) {
				   sortButton = sortBtns.get(typeChanger).getKey();
				   // after sort
				   if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				   else clickBy(sortBtns.get(typeChanger).getValue());
				   Thread.sleep(1000);
				   List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
				   BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
				                                                     String [] splitContent = option.split("\n");
				                                                     if(splitContent.length > 1 && splitContent[1].contains("|")) {
				                                                         return splitContent[1].substring(0, splitContent[1].indexOf("|")).trim();
				                                                     }else {
				                                                    	 System.out.println("less string length: "+Arrays.toString(splitContent)); return "";
				                                                     }
				                                                   }).collect(Collectors.toList());
				   AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
				                                                     String [] splitContent = option.split("\n");
				                                                     if(splitContent.length > 1 && splitContent[1].contains("|")) {
				                                                         return splitContent[1].substring(0, splitContent[1].indexOf("|")).trim();
				                                                     }else {
				                                                    	 System.out.println("less string length: "+Arrays.toString(splitContent)); return "";
				                                                     }
				                                                 }).collect(Collectors.toList());
				   
				   String result = dateSortValidator(BEFORE_DATA);
				   System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
				   result = dateSortValidator(AFTER_DATA);
				   System.out.println("After sorting "+ sortButton +"Order: "+result);
								
			   }
			  typeChanger++;
		   }
		}catch(Exception e) {
			pagelogger.info("Error happened in nameDateResultAnnouncer..."+ e);
		} 
    }
  
  public void nameAmountResultAnnouncer(int frameSize, By optionList, List< SimpleEntry<String, By> > sortBtns) {
	  try {
		 int typeChanger= 0;
		 while(typeChanger < 3) {                         
				 String sortButton = "";
				 // before sort
				 List<String> BEFORE_DATA = ListScroller(frameSize, optionList, "");
				 if(typeChanger == 0 || typeChanger == 2) {
				     sortButton = sortBtns.get(typeChanger).getKey();
					 // after sort
				     if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				     else clickBy(sortBtns.get(typeChanger).getValue());
				     Thread.sleep(1000);
					 List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
					 BEFORE_DATA = BEFORE_DATA.stream().map(option ->{ 
						                                                String [] splitContent = option.split("\n");
						                                                return splitContent[0].trim();
				                                                     }).collect(Collectors.toList());
					 AFTER_DATA = AFTER_DATA.stream().map(option ->{ 
				                                                       String [] splitContent = option.split("\n");
				                                                       return splitContent[0].trim();
				                                                   }).collect(Collectors.toList());
					String result = stringSortValidator(BEFORE_DATA);
					System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
					result = stringSortValidator(AFTER_DATA);
					System.out.println("After sorting "+ sortButton +"Order: "+result);
								
				 }
				if(typeChanger == 1 || typeChanger == 2) {
				   sortButton = sortBtns.get(typeChanger).getKey();
				   // after sort
				   if(typeChanger == 2) { clickBy(sortBtns.get(typeChanger-typeChanger).getValue()); Thread.sleep(1000); clickBy(sortBtns.get(typeChanger-1).getValue()); }
				   else clickBy(sortBtns.get(typeChanger).getValue());
				   Thread.sleep(1000);
				   List<String> AFTER_DATA = ListScroller(frameSize, optionList, "");
				   List<Double> AMTS_BEFORE = BEFORE_DATA.stream().map(option ->{ 
					                                                     String [] splitContent = option.split("\n");
					                                                     if(splitContent.length > 1) {
					                                                         return Double.parseDouble(splitContent[2].replaceAll(",", ""));
					                                                     }else {
					                                                    	 System.out.println("less string length: "+Arrays.toString(splitContent)); return 0.0;
				                                                         }
				                                                   }).collect(Collectors.toList());
				   List<Double> AMTS_AFTER = AFTER_DATA.stream().map(option ->{ 
																	    String [] splitContent = option.split("\n");
												                        if(splitContent.length > 1) {
												                           return Double.parseDouble(splitContent[2].replaceAll(",", ""));
												                        }else {
												                      	 System.out.println("less string length: "+Arrays.toString(splitContent)); return 0.0;
												                        }
				                                                   }).collect(Collectors.toList());
				   
				   String result = numberSortValidator(AMTS_BEFORE);
				   System.out.println("Before sorting "+ sortButton +"Order: "+result);
								
				   result = numberSortValidator(AMTS_AFTER);
				   System.out.println("After sorting "+ sortButton +"Order: "+result);
								
			   }
			  typeChanger++;
		   }
		}catch(Exception e) {
			pagelogger.info("Error happened in nameAmountResultAnnouncer..."+ e);
		} 
    }
}