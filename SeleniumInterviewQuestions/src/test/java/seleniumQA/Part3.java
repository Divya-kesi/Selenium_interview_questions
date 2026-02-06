package seleniumQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part3 {

	public static void main(String[] args) {
		
		// --- Chrome Browser ---
        // Sets the system property for the Chrome driver. Replace the path with the location of your chromedriver.exe
//        System.setProperty("webdriver.chrome.driver", "C:\\Users\\admin\\Downloads\\chromedriver_win32\\chromedriver.exe");
//        WebDriver driver = new ChromeDriver();  //ChromeDriver driver = new ChromeDriver();
//        driver.get("https://frontend.nopcommerce.com/");  //Open URL
        
        // --- Firefox Browser ---
        // Sets the system property for the Firefox driver. Replace the path with the location of your geckodriver.exe
//        System.setProperty("webdriver.gecko.driver", "C:\\Users\\admin\\Downloads\\geckodriver-v0.29.0-win64\\geckodriver.exe");
//        WebDriver driver = new FirefoxDriver(); //FirefoxDriver driver = new FirefoxDriver();
//        driver.get("https://frontend.nopcommerce.com/");  //Open URL

        // --- Edge Browser ---
        // Sets the system property for the Edge driver. Replace the path with the location of your msedgedriver.exe
//        System.setProperty("webdriver.edge.driver", "C:\\Users\\admin\\Downloads\\edgedriver_win64\\msedgedriver.exe");
//        WebDriver driver = new EdgeDriver();  //EdgeDriver driver=new EdgeDriver();
//        driver.get("https://frontend.nopcommerce.com/");  //Open URL
        
     
		
		//**** using WebDriverManager ****///

      //Chrome browser
      WebDriverManager.chromedriver().setup();
      WebDriver driver=new ChromeDriver();

      //Firefox browser
//      WebDriverManager.firefoxdriver().setup();
//      WebDriver driver=new FirefoxDriver();

      //Edge
//      WebDriverManager.edgedriver().setup();
//      WebDriver driver=new EdgeDriver();

      driver.get("https://demo.nopcommerce.com/");

      System.out.println("Title of the web page is:"+driver.getTitle());
      System.out.println("Current URL the web page is:"+driver.getCurrentUrl());
      System.out.println(driver.getPageSource());

	}

}
