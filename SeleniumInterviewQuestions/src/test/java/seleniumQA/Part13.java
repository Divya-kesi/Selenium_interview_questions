package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part13 {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/maps");
		driver.manage().window().maximize();
		
		WebElement searchBox = driver.findElement(By.id("searchboxinput"));
        searchBox.sendKeys("Hyderabad");  // This action triggers the API call and displays the dynamic suggestions
        Thread.sleep(3000);
        
        String text;
        do
        {
        	searchBox.sendKeys(Keys.ARROW_DOWN);
        	Thread.sleep(3000);
        	
        	text=searchBox.getAttribute("value");
        	if(text.equals("Hyderabad Decan Railway Station"))
        	{
        		searchBox.sendKeys(Keys.ENTER);
        		break;
        	}
        	Thread.sleep(3000);
        }while(!text.isEmpty());
        
        
		

	}

}
