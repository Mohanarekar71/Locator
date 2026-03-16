package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VerifyWebElement {
    public static void main(String[] args) throws InterruptedException {
    	
     ChromeDriver driver = new ChromeDriver();
   	 
   	 driver.manage().window().maximize();
   	 
   	 Thread.sleep(2000);
   	 
   	 driver.get("https://demowebshop.tricentis.com");
   	 
   	 Thread.sleep(2000);
   	 
//   	 isDisplayed Method
   	 
   	  WebElement demo_logo = driver.findElement(By.xpath("//div[@class='header-logo']"));
//   	  System.out.println(demo_logo.isDisplayed());
   	  if (demo_logo.isDisplayed()) {
		System.out.println("Is present");
	} else {
        System.out.println("It is not present");
	}
   	  
//   	  isEnabled method
   	  
   	  WebElement register = driver.findElement(By.className("ico-register"));
   	  if (register.isEnabled()) {
		register.click();
	} else {
      System.out.println("register element id disable");
	}
   	  
   	  
//   	  Use isSelected Method
   	  
   	  WebElement male_radio = driver.findElement(By.id("gender-male"));
     	male_radio.click();
   	  if (male_radio.isSelected()) {
   		System.out.println("Male radio is selected");
   	  }
	 else {
        System.out.println("Not selected male radio button");
	}
}
}
