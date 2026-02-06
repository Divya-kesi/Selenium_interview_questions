package seleniumQA;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part5 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
//		WebDriver driver=new ChromeDriver();
		RemoteWebDriver driver=new ChromeDriver();
	
		
		driver.get("https://snapdeal.com/");
//		driver.get("https://www.amazon.com/");
		driver.navigate().to("https://www.amazon.com/");
		
		driver.navigate().back(); //snapdeal website
		Thread.sleep(5000);
		driver.navigate().forward();  //amazon website
		Thread.sleep(5000);
		
		driver.navigate().refresh(); //refresh/reloads the page
		
		

	}

}
