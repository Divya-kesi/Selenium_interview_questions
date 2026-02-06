package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part23 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		//1. Right click Action
//		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
//		driver.manage().window().maximize();
//		
//		WebElement button=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));  //right click me button
//		
//		Actions act = new Actions(driver);
//		act.contextClick(button).perform(); //Right click action
		
		//2.Double click Action
//		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
//		driver.manage().window().maximize();
//		
//		driver.switchTo().frame("iframeResult");
//		
//		WebElement field1=driver.findElement(By.xpath("//input[@id='field1']"));
//		field1.clear();
//		field1.sendKeys("Welcome to Selenium");
//		
//		WebElement button=driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
//		
//		Actions act = new Actions(driver);
//		act.doubleClick(button).perform();   //Double click Action
		
		//3a. Drag and Drop Action
//		driver.get("http://dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
//		driver.manage().window().maximize();
//		
//		WebElement rome=driver.findElement(By.id("box6"));
//		WebElement italy=driver.findElement(By.id("box106"));
//		
//		Actions act = new Actions(driver);
//		act.dragAndDrop(rome, italy).perform(); // Drag and Drop Action
		
		//3b. Drag and Drop Action - Images
//		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
//		driver.manage().window().maximize();
//		
//		WebElement iframe=driver.findElement(By.xpath("//div[@class='single_tab_div resp-tab-content resp-tab-content-active']//iframe[@class='demo-frame']"));
//		driver.switchTo().frame(iframe);  //driver.switchTo().frame(WebElement)
//		
//		WebElement item1=driver.findElement(By.xpath("//li[1]"));
//		WebElement item2=driver.findElement(By.xpath("//li[2]"));
//		
//		WebElement trash=driver.findElement(By.xpath("//div[@id='trash']"));
//		
//		Actions act = new Actions(driver);
//		
//		//moved both items to trash
//		act.dragAndDrop(item1, trash).perform();
//		act.dragAndDrop(item2, trash).perform();
		
		//4. Mouse Hover Action
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		WebElement desktopsMenu=driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		WebElement macMenuItem=driver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
		
		Actions act = new Actions(driver);
		// mouse hover to Desktops, mouse hover to Mac and then click 
		act.moveToElement(desktopsMenu).moveToElement(macMenuItem).click().perform();
		
		

	}

}
