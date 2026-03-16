package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class productSelectors {
    public static void main(String[] args) throws InterruptedException {
		
    	ChromeDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	Thread.sleep(1000);
    	driver.get("https://demowebshop.tricentis.com");
    	driver.findElement(By.xpath("//a[@href='/gift-cards']")).click();
        WebElement product_order = driver.findElement(By.id("products-orderby"));
        Select sel = new Select(product_order);
        List<WebElement> option = sel.getOptions();
        int i =0;
        for (WebElement webElement : option) {
			product_order = driver.findElement(By.xpath("//select[@name='products-orderby']"));
			sel = new Select(product_order);
			sel.selectByIndex(i++);
			Thread.sleep(2000);
		}
	}
}
