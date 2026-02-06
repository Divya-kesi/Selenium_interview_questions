package seleniumQA;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part22 {

	public static void main(String[] args) {
		
		//Date picker
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
		
		String year= "2026";
		String month= "July";
		String date="10";
		
		driver.findElement(By.xpath("//div[@class='dateWrapper___054a86 ']")).click();  //opens the date picker
		
		//month & year selection
		while(true) {
			String monthyear= driver.findElement(By.xpath("//p[@class='monthYear___2b924f']")).getText();
			String arr[]= monthyear.split(" ");
			String mth = arr[0];
			String yr = arr[1];
			
			if(mth.equalsIgnoreCase(month) && yr.equals(year))
				break;
			else
			{
				driver.findElement(By.xpath("//i[@class=\"icon icon-arrow arrow___2dd861 right___841620 \"]")).click();
				
			}
		}
		
		//date selection
		List<WebElement> allDates= driver.findElements(By.xpath("//ul[@class='datesWrap___add8bb']//li"));
		
		for(WebElement ele:allDates)
		{
			String dt=ele.getText();
			if(dt.equals(date))
			{
				ele.click();
				break;
			}
		}
		
	}

}
