package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName {
      public static void main(String[] args) throws InterruptedException {
		
    	  	String expected_url = "https://demowebshop.tricentis.com/";
    	  	//open the browser   
    	  	ChromeDriver driver = new ChromeDriver();
    	  	//maximize the browser
    	  	driver.manage().window().maximize();
    	  	//waiting for condition
			  Thread.sleep(2000);
			  driver.get("https://demowebshop.tricentis.com/");
			  String actual_url = driver.getCurrentUrl();
//			  Thread.sleep(2000);
			  if (expected_url.equals(actual_url)) {
					System.out.println("I am in dws page......");
					
//			         WebElement	search_field =driver.findElement(By.tagName("input"));
//			         Thread.sleep(2000);
//				     search_field.sendKeys("Watch");
				     WebElement register = driver.findElement(By.tagName("a"));
				     Thread.sleep(2000);
				     register.click();
				} else {
		           System.out.println("i am not in dws page.....");
				}
				  Thread.sleep(5000);
				  driver.close();
 	  	
	}
}
