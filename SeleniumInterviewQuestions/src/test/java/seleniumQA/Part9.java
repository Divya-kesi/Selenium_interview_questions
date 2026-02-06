package seleniumQA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//Bootstrap dropdown
public class Part9 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.hdfcbank.com/");
		driver.manage().window().maximize();
		
		//** Product Type dropdown **
		//First we need to click on the dropdown
		driver.findElement(By.xpath("//div[@class='drp1']//div[@class='dropdown']")).click();
		
		//Get all the options in the dropdown
		List<WebElement> productType = driver.findElements(By.xpath("//ul[@class='dropdown1 dropdown-menu']/li"));
		
		System.out.println("Number of options: " + productType.size());
		
		for(WebElement pType:productType)
		{
			if(pType.getText().equals("Accounts"))
			{
				pType.click();
				break;				
			}
		}
		
		//** Product dropdown **
		
		driver.findElement(By.xpath("//div[@class='drp2']//div[@class='dropdown']")).click();
		
		List<WebElement> products = driver.findElements(By.xpath("//ul[@class='dropdown2 dropdown-menu']/li"));
		
		System.out.println("Number of options: " + products.size());
		
		for(WebElement product:products)
		{
			if(product.getText().equals("Savings Accounts"))
			{
				product.click();
				break;				
			}
		}
		

	}

}
