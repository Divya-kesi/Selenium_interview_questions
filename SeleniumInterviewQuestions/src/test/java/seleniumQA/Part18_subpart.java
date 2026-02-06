package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//Nested iFrames
public class Part18_subpart {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://demo.automationtesting.in/Frames.html");
		driver.findElement(By.xpath("//a[normalize-space()='Iframe with in an Iframe']")).click();
		
		WebElement outerframe=driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(outerframe); //here we are passing frame as WebElement
		
		WebElement innerframe=driver.findElement(By.xpath("iframe[src='SingleFrame.html']"));
		driver.switchTo().frame(innerframe); //here we are passing frame as WebElement
		
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Welcome");
		
		
		
		

	}

}
