package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part20 {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.selenium.dev/downloads/");
		driver.manage().window().maximize();
		
		//1) How many rows in table
		int rows=driver.findElements(By.xpath("//table[@class='data-list']/tbody/tr")).size();
		System.out.println("Total number of rows in a table: "+rows);
		
		//2) How many columns in a table
		int cols=driver.findElements(By.xpath("//table[@class='data-list']/thead/tr/th")).size();
		System.out.println("Total number of columns in a table: "+cols);
		
		//3) Retrieve specific row and column data
		String value=driver.findElement(By.xpath("//table[@class='data-list']//tr[2]/td[1]")).getText();
		//  Xpath : //table[@class='data-list']/tbody/tr[2]/td[1]  or //table[@class='data-list']//tr[2]/td[1] (double slash //tr[2])
		System.out.println("The value is: "+value);
		
		
		//4) Retrieve all the data from the table
//		System.out.println("data from the table..");
//		for(int r=1;r<=rows;r++)  //outer for loop - incrementation of rows
//		{
//			for(int c=1;c<=cols;c++) //inner for loop - incrementation of cols
//			{
//				String data=driver.findElement(By.xpath("//table[@class='data-list']//tr["+r+"]/td["+c+"]")).getText();
//				System.out.print(data + "    ");
//			}
//			System.out.println();
//		}
		
		//5) conditional data retrieval
		//print version number, release date of Java language
		for(int r=1;r<=rows;r++)
		{
			String lang=driver.findElement(By.xpath("//table[@class='data-list']/tbody/tr["+r+"]/td[1]")).getText();
			if(lang.equals("Java"))
			{
				String versionno=driver.findElement(By.xpath("//table[@class='data-list']/tbody/tr["+r+"]/td[2]")).getText();
				String releasedate=driver.findElement(By.xpath("//table[@class='data-list']/tbody/tr["+r+"]/td[3]")).getText();
				System.out.println(lang+"  "+ versionno+"  "+releasedate);
			}
		}
		
		driver.quit();
		
		

	}

}
