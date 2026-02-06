package seleniumQA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

//Topic: Handle multiple dropdowns using Generic method
public class Part8_subpart {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1. Using multiple Select class objects
//		Select drpCountry = new Select(driver.findElement(By.id("country")));
//		drpCountry.selectByVisibleText("Germany");
//		
//		Select drpColors = new Select(driver.findElement(By.id("colors")));
//		drpColors.selectByVisibleText("White");
//		
//		Select drpSortedList = new Select(driver.findElement(By.id("animals")));
//		drpSortedList.selectByVisibleText("Dog");
		
		//2. By Calling Generic method
		
		WebElement drpCountryEle=driver.findElement(By.id("country"));
		selectOptionFromDropDown(drpCountryEle,"Germany");
		
		WebElement drpColorsEle=driver.findElement(By.id("colors"));
		selectOptionFromDropDown(drpColorsEle,"White");
		
		WebElement drpSortedListEle=driver.findElement(By.id("animals"));
		selectOptionFromDropDown(drpSortedListEle,"Dog");
	}
	
	//Generic method
	public static void selectOptionFromDropDown(WebElement ele,String value)
	{
		Select drp = new Select(ele);
		List<WebElement> allOptions = drp.getOptions();
		for(WebElement option:allOptions)
		{
			if(option.getText().equals(value))
			{
				option.click();
				break;
			}
		}
	}
	
	

}
