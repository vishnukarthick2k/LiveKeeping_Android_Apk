package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyReader {
   
   private Properties property;	
   private String path;
  
   public PropertyReader(String path) {	
     this.path = path;	  
     property = new Properties();
   }
   // property reader
   public void loadfile() {
		try (FileInputStream fis= new FileInputStream(path)){
			property.load(fis);
			fis.close();
		}catch(Exception e) {
			System.out.println("Error occured while reading the config file... at loc"+this.path);
		}
	}
   
    // extracted properties ~
	public String Mydevice_name() {
		return property.getProperty("deviceName");
	}
	public String Mydevice_udid() {
		return property.getProperty("deviceUdid");
	}
	public String Myautomation_name() {
		return property.getProperty("automationName");
	}
	public String Mydevice_platform() {
		return property.getProperty("devicePlatform");
	}
	public String Myapp_package() {
		return property.getProperty("appPackage");
	}
	public String Myapp_appActivity() {
		return property.getProperty("appActivity");
	}
	public String Myplatform_version() {
		return property.getProperty("platformVersion");
	}
	public String Myhostport() {
		return property.getProperty("hostPort");
	}
	
	public String Myapp_name() {
		return property.getProperty("applicationName");
	}
	
	public String myCompanyName() {
		return property.getProperty("company");
	}
	
}