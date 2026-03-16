package Locators;

import org.openqa.selenium.chrome.ChromeDriver;

public class navigateMethod {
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
    	  //navigate to facebook
    	  driver.navigate().to("https://www.facebook.com/");
    	  Thread.sleep(2000);
    	  //navigate back to dws page
    	  driver.navigate().back();
    	  Thread.sleep(2000);
    	  //Refresh the page
    	  driver.navigate().refresh();
    	  Thread.sleep(2000);
    	  //move to the facebook page
    	  driver.navigate().forward();
    	  Thread.sleep(2000);
    	  driver.close();
	}
}
