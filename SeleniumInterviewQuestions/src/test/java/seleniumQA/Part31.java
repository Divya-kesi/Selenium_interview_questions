package seleniumQA;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part31 {

	public static void main(String[] args) throws AWTException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.monsterindia.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//span[@class='uprcse semi-bold']")).click();
		
		//using sendKeys()
//		driver.findElement(By.xpath("//input[@id='file-upload']")).sendKeys("C:\\SeleniumPractice\\sample.pdf");
		
		//using Robot class methods
		WebElement button=driver.findElement(By.xpath("//input[@id='file-upload']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", button);  //click action on the button
		
		Robot rb=new Robot();
		rb.delay(2000);  //wait stmt in java (2000milliseconds= 2 sec)
		
		//put file path in clipboard
		StringSelection ss=new StringSelection("C:\\SeleniumPractice\\sample.pdf");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
		//Ctrl+V
		rb.keyPress(KeyEvent.VK_CONTROL);  //press on Ctrl key
		rb.keyPress(KeyEvent.VK_V); //press on "V" 
		rb.delay(2000);
		
		rb.keyRelease(KeyEvent.VK_CONTROL); //release Ctrl key
		rb.keyRelease(KeyEvent.VK_V); // release "V"
		rb.delay(2000);
		
		//ENTER
		rb.keyPress(KeyEvent.VK_ENTER); //press Enter
		rb.keyRelease(KeyEvent.VK_ENTER); //release Enter
		
		
		
		
		
		
		
		
		

	}

}
