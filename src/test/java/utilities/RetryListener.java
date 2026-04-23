package utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryListener implements IRetryAnalyzer {
     private int retryCount = 0;
     private final int MAX_COUNT = 1;
	
     @Override
	 public boolean retry(ITestResult result) {
		  if(retryCount < MAX_COUNT) {
			  retryCount++;
			  return true;
		   }
	    return false;
	 }
   
}
