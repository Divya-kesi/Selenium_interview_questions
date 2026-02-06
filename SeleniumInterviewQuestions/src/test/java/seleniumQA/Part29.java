package seleniumQA;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Part29 {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		
		//1. How to Capture Cookies from the Browser
		Set<Cookie> cookies=driver.manage().getCookies();
		System.out.println("Size of Cookies: "+cookies.size());
		
		//2. How to print cookies from the browser
		for(Cookie cookie:cookies)
		{
			System.out.println(cookie.getName()+" : "+cookie.getValue());
		}
		
		//3. Add Cookie to the Browser
		Cookie cookieobj=new Cookie("Mycookie123","12345");
		driver.manage().addCookie(cookieobj);
		
		cookies=driver.manage().getCookies();
		System.out.println("Size of Cookies after adding: "+cookies.size());
		
		//4. Delete specific cookie from the browser
//		driver.manage().deleteCookie(cookieobj);
		driver.manage().deleteCookieNamed("Mycookie123");
		
		cookies=driver.manage().getCookies();
		System.out.println("Size of Cookies after deletion: "+cookies.size());
		
		//5. Delete All the Cookies from Browser
		driver.manage().deleteAllCookies();
		
		cookies=driver.manage().getCookies();
		System.out.println("Size of Cookies after deletion: "+cookies.size());
		
		driver.quit();
		

	}

}
