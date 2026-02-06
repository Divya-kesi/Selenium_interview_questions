package seleniumQA;

import java.util.List;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

//Topic : Dropdowns
public class Part8 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.orangehrm.com/30-day-free-trial/");
		
		WebElement drpCountryEle=driver.findElement(By.id("Form_getForm_Country"));
		
		//we need to create Select class object , to select the webelement from dropdown
		Select drpCountry = new Select(drpCountryEle);
		
//		drpCountry.selectByVisibleText("Denmark");    //Denmark
//		drpCountry.selectByValue("Algeria");     //Algeria
//		drpCountry.selectByIndex(2);     //Albania 
		
		
		//selecting the option from dropdown without using select methods.
		
		List<WebElement> allOptions=drpCountry.getOptions();
		
		for(WebElement option: allOptions)
		{
			if(option.getText().equals("Denmark"))
			{
				option.click();
				break;
			}
		}
		
		

	}

}
