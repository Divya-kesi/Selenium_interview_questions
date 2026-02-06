package seleniumQA;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part12 {

	public static void main(String[] args) throws InterruptedException {
		
		//Auto Suggest dropdown - Bing search
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		
//		driver.get("https://www.bing.com/");
//		driver.manage().window().maximize();
//		
//		driver.findElement(By.id("sb_form_q")).sendKeys("selenium");  //Search string: selenium
//		List<WebElement> list = driver.findElements(By.xpath("//li[@class='sa_sg  sa_blue_hv   ']//span"));
//		System.out.println("Size of Auto Suggestions: "+list.size());
//		
//		for(WebElement listitem:list)
//		{
//			if(listitem.getText().contains("download"))  //listitem.getText().equals("selenium tutorial")
//			{
//				listitem.click();
//				break;
//			}	
//		}
		
		//Auto Suggest dropdown - Google search
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("java tutorial");	//Search string: java tutorial
		Thread.sleep(3000);  //As it takes time for options to load from server
		List<WebElement> list=driver.findElements(By.xpath("//li[@class='sbct PZPZlf']//div[@class='wM6W7d']//span"));
		System.out.println("Size of Auto Suggestions: "+list.size());
		
		for(WebElement listitem:list)
		{
			if(listitem.getText().contains("beginners"))
			{
				listitem.click();
				break;
			}
			
		}

	}

}
