package seleniumQA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part16 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/");
		Thread.sleep(5000);
		
		driver.manage().window().maximize();
		
		//Link Text - pass full inner text
//		driver.findElement(By.linkText("Laptops & Notebooks")).click();
		//Partial Link Text - pass part of the inner text
//		driver.findElement(By.partialLinkText("Notebooks")).click();
		
		//How to capture all the links in a webpage
		List<WebElement> links=driver.findElements(By.tagName("a"));
//		System.out.println("Number of Links present in webpage : " + links.size());
		
		//Normal for loop
//		for(int i=0;i<=links.size();i++)
//		{
//			System.out.println(links.get(i).getText());  //inner text
//			System.out.println(links.get(i).getAttribute("href"));  //URL 
//		}
		
		//for each loop
		for(WebElement link:links)
		{
			System.out.println(link.getText());
			System.out.println(link.getAttribute("href"));
		}
		

	}

}
