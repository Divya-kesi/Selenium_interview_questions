package seleniumQA;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part11 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpCountry=driver.findElement(By.xpath("//select[@id='country']"));
		Select drpCountryEle = new Select(drpCountry);
		
		List<WebElement> options=drpCountryEle.getOptions();
		
		ArrayList originalList = new ArrayList();
		ArrayList tempList = new ArrayList();
		
		for(WebElement option:options)
		{
			originalList.add(option.getText());
			tempList.add(option.getText());			
		}
		
		System.out.println("Original list: "+originalList);
		System.out.println("Temp list: "+tempList);
		
		Collections.sort(tempList);  //Ascending Order Sorting
//		Collections.sort(tempList,Collections.reverseOrder());  //Descending Order Sorting
		
		
		System.out.println("Original list: "+originalList);
		System.out.println("Temp list after sorting: "+tempList);
		
		if(originalList.equals(tempList))
		{
			System.out.println("Dropdown sorted..");
		}
		else
		{
			System.out.println("Dropdown Unsorted..");
		}
		
		driver.close();
		
		
		

	}

}
