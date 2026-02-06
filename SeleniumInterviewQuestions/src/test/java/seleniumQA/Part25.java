package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part25 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		//1. Single Key Action
//		driver.get("https://the-internet.herokuapp.com/key_presses");
//		driver.manage().window().maximize();
//		
//		Actions act=new Actions(driver);
//		act.sendKeys(Keys.ENTER).perform();
//		Thread.sleep(3000);
//		act.sendKeys(Keys.BACK_SPACE).perform();
//		Thread.sleep(3000);
//		act.sendKeys(Keys.ESCAPE).perform();
//		Thread.sleep(3000);
//		act.sendKeys(Keys.SPACE).perform();
		
		//2. Multiple/Combination Key Actions
		
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
		WebElement input1=driver.findElement(By.xpath("//textarea[@name='text1']"));
		WebElement input2=driver.findElement(By.xpath("//textarea[@name='text2']"));
		
		input1.sendKeys("Welcome To Selenium");
		
		Actions act=new Actions(driver);
		//Ctrl+A
		act.keyDown(Keys.CONTROL);  //press the control key
		act.sendKeys("a");   //press "a"
		act.keyUp(Keys.CONTROL);  //release the control key
		act.perform();
		
		//Ctrl+C
		act.keyDown(Keys.CONTROL);
		act.sendKeys("c");
		act.keyUp(Keys.CONTROL);
		act.perform();
		
		//TAB - shift to input2 box
		act.sendKeys(Keys.TAB);
		act.perform();
		
		//Ctrl+V
		act.keyDown(Keys.CONTROL);
		act.sendKeys("v");
		act.keyUp(Keys.CONTROL);
		act.perform();
		
		//compare texts
		if(input1.getAttribute("value").equals(input2.getAttribute("value")))
			System.out.println("Text copied");
		else
			System.out.println("Text not copied");
		
		

	}

}
