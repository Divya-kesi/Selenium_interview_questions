package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part24_subpart {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		WebElement desktopsMenu=driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		
		Actions act=new Actions(driver);
//		act.moveToElement(desktopsMenu).perform();  //mouse hover action
//		act.moveToElement(desktopsMenu).build().perform();  //mouse hover action
		
		Action action=act.moveToElement(desktopsMenu).build(); //build - create the action
		action.perform(); //perform- execute the action

	}

}
