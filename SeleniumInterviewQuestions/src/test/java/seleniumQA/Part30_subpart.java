package seleniumQA;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part30_subpart {

	public static void main(String[] args) {
        String location=System.getProperty("user.dir") + "\\Downloads\\";
		
		//Chrome
//		HashMap preferences=new HashMap();
//		preferences.put("plugins.always_open_pdf_externally", true);  //for pdf download
//		preferences.put("download.default_directory", location);
//	
//		
//		ChromeOptions options=new ChromeOptions();
//		options.setExperimentalOption("prefs", preferences);
//		
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver=new ChromeDriver(options);
		
		//Edge
//		HashMap preferences=new HashMap();
//		preferences.put("plugins.always_open_pdf_externally", true);  //for pdf download
//		preferences.put("download.default_directory", location);
//		
//		EdgeOptions options=new EdgeOptions();
//		options.setExperimentalOption("prefs", preferences);
//		
//		WebDriverManager.edgedriver().setup();
//		WebDriver driver=new EdgeDriver(options);
		
		//FireFox
		FirefoxProfile profile=new FirefoxProfile();
		profile.setPreference("pdfjs.disabled", true);  //for pdf download
		profile.setPreference("browser.helperApps.neverAsk.saveToDisk", "application/pdf");  //mime type
		profile.setPreference("browser.download.folderList", 0); //0--> file downloaded on desktop,  1---> browser downloads, 2---> desired desktop
		profile.setPreference("browser.download.dir", location);
		
		FirefoxOptions options=new FirefoxOptions();
		options.setProfile(profile);
		
		WebDriverManager.firefoxdriver().setup();
		WebDriver driver=new FirefoxDriver(options);
		
		//This is for Pdf file
		driver.get("https://file-examples.com/index.php/sample-documents-download/sample-pdf-download/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//tbody/tr[1]/td[5]/a[1]")).click();

	}

}
