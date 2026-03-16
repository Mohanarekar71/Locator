package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class relativeXpath {
    public static void main(String[] args) throws InterruptedException {
		
    	ChromeDriver driver = new ChromeDriver();
    	
    	driver.manage().window().maximize();
    	
    	Thread.sleep(1000);
    	
    	driver.navigate().to("https://demowebshop.tricentis.com/");
    	
//    	Thread.sleep(1000);
//    	WebElement register = driver.findElement(By.className("ico-register"));
//    	register.click();
//    	Thread.sleep(1000);
//    	driver.navigate().back();
//    	Thread.sleep(1000);
//    	System.out.println(register.getText());
    	
    	WebElement register = driver.findElement(By.xpath("//strong[text()='Community poll']"));
//    	register.click();
    	Thread.sleep(1000);
//    	driver.navigate().back();
    	Thread.sleep(2000);
    	System.out.println(register.getText());
        
    	
    	
    
//       driver.close();
	}
}
