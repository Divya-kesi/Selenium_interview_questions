package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//Handling iFrames
public class Part18 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.selenium.dev/selenium/docs/api/java/index.html?overview-summary.html");
		
		driver.manage().window().maximize();
		
		
		//1st iframe
		driver.switchTo().frame("packageListFrame");  //name of the frame1
		driver.findElement(By.xpath("//a[normalize-space()='org.openqa.selenium']")).click();
		driver.switchTo().defaultContent(); //go back to the main page
		
		Thread.sleep(3000);
		
		//2nd iframe
		driver.switchTo().frame("packageFrame"); //name of the frame2
		driver.findElement(By.xpath("//span[normalize-space()='WebDriver']")).click();
		driver.switchTo().defaultContent(); //go back to the main page
		
		Thread.sleep(3000);
		
		//3rd iframe
		driver.switchTo().frame("classFrame"); //name of the frame3
		driver.findElement(By.xpath("//div[@class='topNav']//a[normalize-space()='Help']")).click();
		
		
		
		

	}

}
