package seleniumQA;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part17_subpart {

	//Authentication pop up
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
//		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		//Syntax
		//https://admin:admin@the-internet.herokuapp.com/basic_auth
		//https://username:password@URL
		
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		


	}

}
