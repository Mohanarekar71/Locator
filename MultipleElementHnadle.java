package Locators;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElementHnadle {
    public static void main(String[] args) throws InterruptedException {
    	
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		driver.get("https://demowebshop.tricentis.com");
		
		Thread.sleep(2000);
		
//		FindElements by using common attribute 
		
//		List<WebElement> community_poll = driver.findElements(By.xpath("//input[@name='pollanswers-1']"));
////		community_poll.get(0).click();
////		community_poll.get(1).click();
////		community_poll.get(2).click();
////		community_poll.get(3).click();
//		
////		using for for each loop
//		
//		for (WebElement webElement : community_poll) {
//			webElement.click();
//			Thread.sleep(1000);
//		}
		
		
		//traversing for the common parent element to child elements
		
		List<WebElement> community_poll = driver.findElements(By.xpath("//ul[@class='poll-options']/li/input"));
		for (WebElement webElement : community_poll) {
			webElement.click();
			Thread.sleep(2000);
		}
		driver.close();
	}
}
