package seleniumQA;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part14 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		//1) select specific checkbox
//		driver.findElement(By.xpath("//input[@id='sunday']")).click();
		
		//2) select all the checkboxes
		List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));
		System.out.println("Total no of checkboxes: "+ checkboxes.size());
		
		//using for loop
//		for(int i=0;i<checkboxes.size();i++)
//		{
//			checkboxes.get(i).click();
//		}
		
		//using for each loop
//		for(WebElement chbox:checkboxes)
//		{
//			chbox.click();
//		}
		
		//3) select multiple checkboxes by choice
//		for(WebElement chbox:checkboxes)
//		{
//			String chboxName=chbox.getAttribute("id");
//			if(chboxName.equals("monday") || chboxName.equals("sunday"))  //compare with the required checkbox "id" attribute value
//			{
//				chbox.click();
//			}
//		}
		
		//4) select last 2 checkboxes
		//startingIndex = totalCheckBoxes - numberOfCheckBoxesToSelect  //7-2=5 (starting index)
		
//		int totalchkboxes = checkboxes.size();
//		for(int i=totalchkboxes-2; i<totalchkboxes; i++)
//		{
//			checkboxes.get(i).click();
//		}
		
		//select last 3 checkboxes
		//startingIndex = totalCheckBoxes - numberOfCheckBoxesToSelect  //7-3=4 (starting index)
//		int totalchkboxes = checkboxes.size();
//		for(int i=totalchkboxes-3; i<totalchkboxes; i++)
//		{
//			checkboxes.get(i).click();
//		}
		
		//5) select first 3 checkboxes
		int totalchkboxes = checkboxes.size();
//		for(int i=0;i<totalchkboxes;i++)
//		{
//			if(i<3)  //select first 3 checkboxes
//			{
//				checkboxes.get(i).click();
//			}
//		}
		
		//mtd-2 //select first 3 checkboxes
		for(int i=0; i<3; i++)
		{
			checkboxes.get(i).click();
		}
		

	}

}
