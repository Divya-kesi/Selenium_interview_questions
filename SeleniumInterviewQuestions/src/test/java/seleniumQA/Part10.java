package seleniumQA;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//jQuery Dropdowns
public class Part10 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/");
		driver.manage().window().maximize();
		
		//click the dropdown element
		driver.findElement(By.id("justAnInputBox")).click();
		
//		selectChoiceValues(driver,"choice 1");  //pass single option
//		selectChoiceValues(driver,"choice 2 3","choice 3","choice 6","choice 6 1","choice 6 2","choice 6 2 1"); //pass multiple options
		selectChoiceValues(driver,"all");  //pass all options
	}
	
	public static void selectChoiceValues(WebDriver driver, String... value)
	{
		List<WebElement> choiceList = driver.findElements(By.xpath("//span[@class='comboTreeItemTitle']"));
		
		//Select Single or Multiple Options
		if(!value[0].equalsIgnoreCase("all"))
		{
			for(WebElement item:choiceList)
			{
				String text=item.getText();
				
				for(String val:value)
				{
					if(text.equals(val))
					{
						item.click();
						break;
					}
				}
			}
		}
		else //Select "All" Options
		{
			try 
			{
				for (WebElement item : choiceList) 
				{
					item.click();
				}
			} 
			catch (Exception e) 
			{

			}

		}
		
	}

}
