package seleniumQA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//Topic: Generic Method for Handling Multiple Bootstrap Dropdowns
public class Part9_subpart {
	
	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.hdfcbank.com/");
		driver.manage().window().maximize();
		
		//** Product Type dropdown **
		driver.findElement(By.xpath("//div[@class='drp1']//div[@class='dropdown']")).click();
		List<WebElement> productType = driver.findElements(By.xpath("//ul[@class='dropdown1 dropdown-menu']/li"));
		System.out.println("Number of options: " + productType.size());
		
		selectOptionFromDropDown(productType,"Accounts");
		
		//** Product dropdown **
		driver.findElement(By.xpath("//div[@class='drp2']//div[@class='dropdown']")).click();
	    List<WebElement> products = driver.findElements(By.xpath("//ul[@class='dropdown2 dropdown-menu']/li"));
	    System.out.println("Number of options: " + products.size());
	    
	    selectOptionFromDropDown(products,"Savings Accounts");	    
	}
	
	public static void selectOptionFromDropDown(List<WebElement> options, String value)
	{
		for(WebElement option:options)
		{
			if(option.getText().equals(value))
			{
				option.click();
				break;				
			}
		}		
	}

}
