package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id {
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
			  driver.findElement(By.id("small-searchterms")).sendKeys("Book");
	}
}
