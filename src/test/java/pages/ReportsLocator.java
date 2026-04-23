package pages;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumDriver;

public class ReportsLocator extends PageLocator{
	public static boolean firsTime;
    
	//Constructor ~
    public ReportsLocator(AppiumDriver driver) {
    	super(driver);
    	firsTime = true;
    } 
    
    //Locators ~
    // Reports page ~
 	 private By reportsBack = By.xpath("//android.view.View[@content-desc = 'Reports']//preceding-sibling :: android.widget.Button");
 	 private By myEntries = By.xpath("//android.widget.ImageView[contains(@content-desc,'Entries')]");
 	 private By myVouchers = By.xpath("//android.view.View[@content-desc='My Vouchers']");
 	 
 	 // My Vouchers page ~
	 private By myVouchersBack = By.xpath("//android.view.View[@content-desc = 'My Vouchers']//preceding-sibling :: android.widget.Button[1]");
	 private By myVoucherSearch = By.xpath("//android.view.View[@content-desc='My Vouchers']//following-sibling :: android.view.View[1]");
	 private By myVoucherSearchInput = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//preceding :: android.widget.EditText[1]");
	 private By myVoucherSearchCancel = By.xpath("//android.widget.ImageView[contains(@content-desc, ' - ')]//preceding :: android.widget.EditText/android.view.View");
	 private By all = By.xpath("//android.view.View[@content-desc='All']");
	 private By pending = By.xpath("//android.view.View[@content-desc='Pending']");
	 private By completed = By.xpath("//android.view.View[@content-desc='Completed']");
	 private By cancelled = By.xpath("//android.view.View[@content-desc='Cancelled']");
	 private By deleted = By.xpath("//android.view.View[@content-desc='Deleted']");
	 private By rejected = By.xpath("//android.view.View[@content-desc='Rejected']");
	 private By createdVouchersList = By.xpath("//android.view.View[@content-desc = 'My Vouchers']//following ::android.view.View[12]//android.view.View[@content-desc]");
	 private By voucherListDelete = By.xpath("//android.widget.ImageView"); // used with createdVouchersList
	 private By voucherFilterButton = By.xpath("//android.view.View[@content-desc = 'My Vouchers']//following :: android.view.View[2]");
	 private By voucherFilterClose = By.xpath("//android.view.View[@content-desc = 'Filter']//following-sibling :: android.view.View[1]");
	 private By voucherTypeCheckBoxes = By.xpath("//android.widget.CheckBox[@content-desc]");
	 private By voucherCheckBoxesClearAll = By.xpath("//android.widget.Button[contains(@content-desc,'CLEAR ALL')]");
	 private By voucherCheckBoxesDone = By.xpath("//android.widget.Button[contains(@content-desc,'DONE')]");
	 private By voucherDeleteMsg = By.xpath(".//android.view.View [contains(@content-desc, 'Are you sure')]");
	 private By voucherDeleteYes = By.xpath(".//android.view.View [@content-desc='Yes']");
	 private By voucherDeleteNo = By.xpath(".//android.view.View [@content-desc='No']");
	 private By noVoucherFoundMsg = By.xpath("//android.view.View[@content-desc = 'Create Vouchers to get started']");
    
    //Methods ~
	 public By getReportPageLocs(String giveLocator) {
		 Field[] fields = this.getClass().getDeclaredFields();
		 Map<String,By> myLocs = new HashMap<String,By>();
		 try { 
			 for (Field field : fields) {
				 if (field.getType().equals(By.class)) { // Only process fields that are of type 'By'
		                field.setAccessible(true); // in case its private
		                try {
		                    myLocs.put(field.getName(), (By) field.get(this));
		                } catch (IllegalAccessException e) {
		                    e.printStackTrace();
		                }
		            }
		        }
			 return myLocs.get(giveLocator);
		 }catch(Exception e) {
			 pagelogger.info("Error happened in getReportPageLocs..."+ e);
			 return null;
		 }
	 }
	 
	 public By getStatus(String myStatus){
		   Map<String, By> statusLocs = new HashMap<String, By>();
		    try {
		    	statusLocs.put("all", all);
		    	statusLocs.put("pending", pending);
		    	statusLocs.put("completed", completed);
		    	statusLocs.put("cancelled", cancelled);
		    	statusLocs.put("deleted", deleted);
		    	statusLocs.put("rejected", rejected);
		    	return statusLocs.get(myStatus.toLowerCase());
		    }catch(Exception e) {
		    	pagelogger.info("Error happened in getStatus..."+ e);
		    	return null;
		    } 
	   }
	 
	 public boolean filterVoucherType(String voucherName, boolean hitBack) {
		 boolean conclusion = false;
		 try {
			  clickWebElement(reportsOption);
			  Thread.sleep(1000); 
			  clickBy(getReportPageLocs("myEntries")); 
			  Thread.sleep(1000);
			  clickBy(getReportPageLocs("myVouchers")); 
			  Thread.sleep(2000);
			  
			 if(voucherName.isEmpty() || voucherName==null) { 
				 System.out.println("PROVIDE VALID FILTER VOUCHER TYPE, YOURS: "+voucherName);
				 return conclusion;
			 }
			 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherFilterButton)).click();
			 Thread.sleep(1000);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherCheckBoxesClearAll)).click();
			 List<WebElement> voucherTypes = wbd.until(ExpectedConditions.presenceOfAllElementsLocatedBy(voucherTypeCheckBoxes));
			 
			 if(voucherName.toLowerCase().equals("all")) {
				 voucherTypes.stream().forEach(checkBox -> {
					 try {
						Thread.sleep(500);
						checkBox.click();
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				 });
				 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherCheckBoxesDone)).click();
				 System.out.println("All VocucherCheckBoxes are selected..."); 
				 conclusion = true;
			 }else {
				 WebElement myVoucher = null;
				 try {
					myVoucher = voucherTypes.stream().filter(
			                                             myChexBx -> myChexBx.getAttribute("content-desc")
			                                             .toLowerCase().contains(voucherName.toLowerCase())
			                                          ).collect(Collectors.toList()).get(0);
				 }catch(IndexOutOfBoundsException e) {
					 System.out.println("No Such CheckBox Found For Provided CheckBox: "+voucherName);
				 }
				Thread.sleep(1000);
				if(myVoucher!=null) { 
					myVoucher.click(); 
					System.out.println("Requested CheckBox: "+voucherName +" has been clicked...");
					wbd.until(ExpectedConditions.presenceOfElementLocated(voucherCheckBoxesDone)).click();
					conclusion = true;
				}
			 }
			Thread.sleep(1000);
			if(hitBack) wbd.until(ExpectedConditions.presenceOfElementLocated(myVouchersBack)).click();
		 }catch(Exception e) { // 
			 pagelogger.info("Error happened in filterVoucherType..."+ e);
			 wbd.until(ExpectedConditions.presenceOfElementLocated(voucherFilterClose)).click();
		 }
		 return conclusion;
	 }
}
