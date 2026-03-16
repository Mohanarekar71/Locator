package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName {
       public static void main(String[] args) throws InterruptedException {
		
    	   //open the browser
    	   ChromeDriver driver = new ChromeDriver();
    	   //maximize the browser
   	  	      driver.manage().window().maximize();
   	  	      //waiting condition
			  Thread.sleep(2000);
			  //enter into the dws page
			  driver.get("https://demowebshop.tricentis.com/");
			  Thread.sleep(2000);
			  // ClassName locators
//			  driver.findElement(By.className("ico-login")).click();
//			  driver.findElement(By.className("cart-label")).click();
//			  Thread.sleep(2000);
			  
			  // Id locators
			  driver.findElement(By.id("small-searchterms")).sendKeys("Watch");
			  Thread.sleep(2000);
//			  driver.findElement(By.className("button-1 search-box-button")).click();
			  
			  //Name Locators
//			  driver.findElement(By.name("q")).sendKeys("Laptop");
//			  Thread.sleep(2000);
			  driver.close();
	}
}
