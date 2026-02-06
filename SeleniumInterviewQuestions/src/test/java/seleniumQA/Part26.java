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

public class Part26 {

	public static void main(String[] args) throws IOException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		
		//1. Full Page Screenshot
//		TakesScreenshot ts= (TakesScreenshot)driver;
//		//TakesScreenshot ts=driver;  //If we use ChromeDriver driver = new ChromeDriver() (No typecasting needed)
//		File src=ts.getScreenshotAs(OutputType.FILE);
//		File target=new File(".\\Screenshots\\homepage.png");
//		
//		FileUtils.copyFile(src, target);
//		
//		driver.close();
		
		//2. Screenshot of section/portion of the page.
//		WebElement section=driver.findElement(By.xpath("//section[@class='product-grid home-page-product-grid']"));
//		File src=section.getScreenshotAs(OutputType.FILE);
//		File tar=new File(".\\Screenshots\\featuredproducts.png");
//		FileUtils.copyFile(src, tar);
//		driver.close();
		
		//3. Screenshot of specific web element
		WebElement ele=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		File src=ele.getScreenshotAs(OutputType.FILE);
		File tar=new File(".\\Screenshots\\logo.png");
		FileUtils.copyFile(src, tar);
		driver.close();
		
		
		
		
		
	}

}
