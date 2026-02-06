package seleniumQA;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

//implicit wait
public class Part19 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		
		//implicit wait
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		
//		driver.findElement(By.name("q")).sendKeys("Selenium WebDriver");
//		driver.findElement(By.name("q")).sendKeys(Keys.RETURN); //Return is like Enter in keyboard
//		
//		driver.findElement(By.xpath("//h3[text(),'WebDriver']"));
		
		//Explicit wait
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(10));  //max 10sec it will wait for element
		
		driver.findElement(By.name("q")).sendKeys("Selenium WebDriver");
		driver.findElement(By.name("q")).sendKeys(Keys.RETURN); //Return is like Enter in keyboard
		
		//if this condition is true, then webelement will be returned
		//if this condition is false , then it throws exception
		WebElement element= mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h3[text(),'WebDriver']")));
		element.click();

		
		
		
		

	}

}
