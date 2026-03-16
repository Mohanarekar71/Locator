package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class searchField {
     public static void main(String[] args) throws InterruptedException {
		
    	 ChromeDriver driver = new ChromeDriver();
    	 
    	 driver.manage().window().maximize();
    	 
    	 Thread.sleep(1000);
    	 
    	 driver.get("https://demowebshop.tricentis.com/");
    	 
    	 Thread.sleep(1000);
    	 
    	 driver.findElement(By.id("small-searchterms")).sendKeys("laptop");
    	 Thread.sleep(1000);
    	 driver.findElement(By.cssSelector(".search-box-button")).click();
    	 Thread.sleep(1000);
         driver.findElement(By.id("As")).click();
         Thread.sleep(1000);
         driver.findElement(By.id("Isc")).click();
         Thread.sleep(1000);
         driver.findElement(By.id("Pf")).sendKeys("25000");
         driver.findElement(By.id("Pt")).sendKeys("40000");
         Thread.sleep(1000);
         driver.findElement(By.id("Sid")).click();
         Thread.sleep(1000);
         driver.findElement(By.cssSelector(".master-wrapper-main")).click();
    	 
    	   driver.findElement(By.id("products-orderby")).click();  
     }
}
