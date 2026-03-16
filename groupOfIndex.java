package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class groupOfIndex {
     public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.get("https://demowebshop.tricentis.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("Mohan");
		
//		driver.findElement(By.xpath("//a[text()='Digital downloads']"));
		
//		X-path by contain function
		
		driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
		
//		traversing to sibiling
		
		WebElement album = driver.findElement(By.xpath("//a[text()='3rd Album']/../following-sibling::div[3]/div/span"));
		System.out.println(album.getText());
		driver.close();
	}
}
