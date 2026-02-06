package seleniumQA;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part28 {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//Syntax:
		//JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript(Script,args);
		

		//1. Drawing Border & Take screenshot
//		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
//		Part28_JavaScriptUtils.drawBorder(logo, driver);
//		
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File src=ts.getScreenshotAs(OutputType.FILE);
//		File target=new File(".\\Screenshots\\logo.png");
//		FileUtils.copyFile(src, target);
		
		//2. Getting Title of the page
//		String title=Part28_JavaScriptUtils.getTitleByJS(driver);
//		System.out.println(title);
		
		//3. Click action
//		WebElement regLink=driver.findElement(By.linkText("Register"));
//		Part28_JavaScriptUtils.clickElementByJS(regLink, driver);
		
		//4.Generate Alert
//		Part28_JavaScriptUtils.generateAlert(driver, "This is my Alert..");
		
		//5. Refreshing the page
//		Part28_JavaScriptUtils.refreshBrowserByJS(driver);
		
		//6. Scrolling down the page
//		Part28_JavaScriptUtils.scrollPageDown(driver);
//		
//		Thread.sleep(4000);
		//7. Scroll Up the page
//		Part28_JavaScriptUtils.scrollPageUp(driver);
		//8. Zoom page
//		Part28_JavaScriptUtils.zoomPageByJS(driver);
		
		//9. Flash
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		Part28_JavaScriptUtils.flash(logo, driver);
		
		
 		
		
		
		
		
	}

}
