package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBusSricpt {
	
	public static void main(String[] args) throws InterruptedException {
		
       ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/");
		
		Thread.sleep(1000);
		
		WebElement logo = driver.findElement(By.xpath("//div[@class='rbLogo___723252']"));
		if (logo.isDisplayed()) {
			System.out.println("Red Bus Logo Is Present.Page Verified");
	    driver.findElement(By.xpath("//input[@id='src']")).sendKeys("Jalna");
	    
	    Thread.sleep(1000);
	    
	    driver.findElement(By.xpath("//input[@id='dest']")).sendKeys("pune");
	    
	    Thread.sleep(1000);
	    
	    driver.findElement(By.xpath("//span[text()='Date']")).click();
	    
	    Thread.sleep(1000);
	    
	    for(;;)
		{
			try
			{
				driver.findElement(By.xpath("//div[@class=\"DatePicker__MainBlock-sc-1kf43k8-1 hHKFiR\"]//div//div[5]//div[5]//span")).click();
				Thread.sleep(1000);
				driver.findElement(By.id("search_button")).click();
				 break;
			} 
			
			catch (Exception e) 
			{    
				 Thread.sleep(4000);
				 driver.findElement(By.xpath("//div[@class='DayNavigator__CalendarHeader-qj8jdz-1 fxvMrr']//div[3]")).click();
			}
			
			Thread.sleep(1000);
		}
		}
		else {
			System.out.println("RedBus Logo Is Not Present .Page Is Not Verified!!");
		}
	   
	}

}