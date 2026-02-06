package seleniumQA;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part15 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");  //opens browser window - parent window
		Thread.sleep(6000);
		
		//getWindowHandle() - ID of single browser window
//		String windowID=driver.getWindowHandle();
//		System.out.println(windowID);
		
		driver.findElement(By.xpath("//a[contains(text(),'OrangeHRM')]")).click();  // opens another browser window - child window
	
		//getWindowHandles() - IDs of multiple browser windows
		Set<String> windowIDs=driver.getWindowHandles();
		
		//first method - iterator()
//		Iterator<String> it=windowIDs.iterator();
//		String parentWindowID=it.next();
//		String childWindowID=it.next();
//		
//		System.out.println("Parent windowID : "+ parentWindowID);
//		System.out.println("Child window ID : "+ childWindowID);
		
		//second method - using List/ ArrayList
//		List<String> windowIDList=new ArrayList(windowIDs);  //converts Set collection to List collection
//		String parentWindowID=windowIDList.get(0);  //Parent window ID
//		String childWindowID=windowIDList.get(1);  //Child window ID
		
//		System.out.println("Parent windowID : "+ parentWindowID);
//		System.out.println("Child window ID : "+ childWindowID);
		
		//How to use window ID's for Switching
//		driver.switchTo().window(parentWindowID);
//		System.out.println("Parent window title: "+ driver.getTitle());
//		
//		driver.switchTo().window(childWindowID);
//		System.out.println("Child window title: "+ driver.getTitle());
		
		//For each loop 
		
//		List<String> windowIDList=new ArrayList(windowIDs);
//		for(String winID:windowIDList)
//		{
////			System.out.println(winID);
//			String title=driver.switchTo().window(winID).getTitle();
//			System.out.println(title);			
//		}
		
//		driver.close();  //close the single browser window which is pointing driver.
//		driver.quit(); //close all browser windows
		
		//Closing Specific Browser Window 
		
		List<String> windowIDList=new ArrayList(windowIDs);
		for(String winID:windowIDList)
		{
			String title=driver.switchTo().window(winID).getTitle();
			if(title.equals("OrangeHRM") || title.equals("Another Title"))
			{
				driver.close();
			}
		
		}
		
		

	}

}
