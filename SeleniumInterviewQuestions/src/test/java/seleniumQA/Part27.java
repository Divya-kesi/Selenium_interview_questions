package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part27 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		
		//1. Capture tooltip of the webelement 
//		driver.get("https://jqueryui.com/tooltip/");
//		driver.manage().window().maximize();
//		
//		driver.switchTo().frame(0);
//		WebElement inputbox=driver.findElement(By.xpath("//input[@id='age']"));
//		String tooltiptext=inputbox.getAttribute("title");
//		System.out.println(tooltiptext);
		
		//2. Open a link in new tab
//		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
//		String tab=Keys.chord(Keys.CONTROL,Keys.RETURN);
//		WebElement register=driver.findElement(By.linkText("Register"));
//		register.sendKeys(tab);
		
//		driver.findElement(By.linkText("Register")).sendKeys(tab);
//		driver.findElement(By.linkText("Register")).sendKeys(Keys.CONTROL,Keys.ENTER);
		
		
		//3. Open URL's in multiple tabs and windows
//		driver.get("https://demo.nopcommerce.com/");
////		driver.switchTo().newWindow(WindowType.TAB);  //opens new tab
//		driver.switchTo().newWindow(WindowType.WINDOW); //opens new window
//		driver.get("https://naveenautomationlabs.com/opencart/");
		
		//4. Capture size and location of the webelement
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
//		
//		//Location -mtd1
//		System.out.println("Location(x,y) : "+logo.getLocation());
//		System.out.println("Location(x): "+logo.getLocation().getX());
//		System.out.println("Location(y): "+logo.getLocation().getY());
		
		//Location - mtd2
//		System.out.println("Location(x,y) : "+logo.getRect().getPoint());
//		System.out.println("Location(x): "+logo.getRect().getX());
//		System.out.println("Location(y): "+logo.getRect().getY());
		
		//Size - mtd1
//		System.out.println("Size(Width,Height): "+logo.getSize());
//		System.out.println("Size(Width): "+logo.getSize().getWidth());
//		System.out.println("Size(Height): "+logo.getSize().getHeight());
		
		//Size - mtd2
		System.out.println("Size(Width,Height): "+logo.getRect().getDimension());
		System.out.println("Size(Width): "+logo.getRect().getDimension().getWidth());
		System.out.println("Size(Height): "+logo.getRect().getDimension().getHeight());
		System.out.println("Size(Width): "+logo.getRect().getWidth());
		System.out.println("Size(Height): "+logo.getRect().getHeight());

	}

}
