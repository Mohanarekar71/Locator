package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
     public static void main(String[] args) throws InterruptedException {
		
    	 ChromeDriver driver = new ChromeDriver();
    	 
    	 driver.manage().window().maximize();
    	 
    	 Thread.sleep(2000);
    	 
    	 driver.get("https://demowebshop.tricentis.com/");
    	 
    	 Thread.sleep(1000);
    	 driver.findElement(By.className("ico-login")).click();
    	 Thread.sleep(1000);
    	 driver.findElement(By.id("Email")).sendKeys("mohanarekar100@gmail.com");
    	 Thread.sleep(1000);
    	 driver.findElement(By.id("Password")).sendKeys("monya@123");
    	 Thread.sleep(2000);
    	 driver.findElement(By.id("RememberMe")).click();
    	 Thread.sleep(1000);
//    	 driver.findElement(By.className("forgot-password")).click();
//    	 Thread.sleep(1000);
//    	 driver.findElement(By.className("button-1 login-button")).click();  // they thrrow the invalidselectorexcepation
    	 
//    	 CSS selector
    	 driver.findElement(By.cssSelector("input[value='Log in']")).click();
    	 
//    	  xpath locators
//         driver.findElement(By.xpath("//input[@class=\"button-1 login-button\"]")).click();
    	 Thread.sleep(4000);
    	 driver.close();
	}
}
