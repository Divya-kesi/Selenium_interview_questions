package seleniumQA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part6 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		//findElement()  --> returns single webelement
		
		//1. locator pointing to single webelement - return single webelement
//		WebElement searchbox=driver.findElement(By.xpath("//input[@id='small-searchterms']"));
//		searchbox.sendKeys("XYZ"); //perform action on webelement directly
		
		//2. locator pointing to multiple webelements - return first webelement
//		WebElement ele=driver.findElement(By.xpath("//div[@class='footer-upper']//a"));
//		System.out.println(ele.getText());  
		
		//3. element not present on webpage - throws 'nosuchelementexception'
//		WebElement searchBtn=driver.findElement(By.xpath("//button[normalize-space()='login']"));
		
		
		//findElements()  --> returns multiple webelements
		
		//1. locator pointing to single webelement - return single webelement
//		List<WebElement> logo= driver.findElements(By.xpath("//img[@alt='nopCommerce demo store']"));
//		System.out.println(logo.size());  //1
		
		//2. locator pointing to multiple webelements - return multiple webelements
		List<WebElement> links = driver.findElements(By.xpath("//div[@class='footer-upper']//a"));
		System.out.println("Number of elements captured: " + links.size());  //23 elements 
		
		//enhanced for loop - to perform actions on webelements , we need to iterate over the list of elements
		for(WebElement ele:links)
		{
			System.out.println(ele.getText());  //Action
		}
		
		//3. element not present on webpage - returns zero elements (no exception thrown)
		List<WebElement> elements=driver.findElements(By.xpath("//button[normalize-space()='login']"));
		System.out.println(elements.size());  //0
		
		

	}

}
