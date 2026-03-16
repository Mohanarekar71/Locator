package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPathLoactors {
	public static void main(String[] args) throws InterruptedException {
		  //open the browser
  	  ChromeDriver driver = new ChromeDriver();
  	  //maximize
  	  driver.manage().window().maximize();
  	  //waiting condition
  	  Thread.sleep(2000);
  	  //enter into dws page
  	  driver.get("https://demowebshop.tricentis.com/");
  	  Thread.sleep(2000);
  	  
//  	  driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a")).click();
//  	  Thread.sleep(2000);
  	  driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[3]/a/span")).click();
  	  Thread.sleep(2000);
  	  driver.close();
	}

}
