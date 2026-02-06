package seleniumQA;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

//Topic: Input box Text Handling
public class Part7 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://admin-demo.nopcommerce.com/login");
		
		WebElement emailinputbox=driver.findElement(By.id("Email"));
		
//		emailinputbox.clear();  //clears the input box
//		emailinputbox.sendKeys("admin123@gmail.com");  //enter text into input box
		
		
		//getAttribute()
//		String captureText=emailinputbox.getAttribute("value"); //capture text from input box
//		System.out.println("Result from getAttribute() method: "+ captureText);
		
		
		//getText()
//		System.out.println("Result from getText() method: "+ emailinputbox.getText());
		
		
		
//		WebElement LoginBtn=driver.findElement(By.xpath("//button[normalize-space()='Log in']"));
//		System.out.println(LoginBtn.getAttribute("type"));
//		System.out.println(LoginBtn.getAttribute("class"));
//		System.out.println(LoginBtn.getText());
		
		
		
		String title=driver.findElement(By.xpath("//div[@class='page-title']//h1")).getText();
		System.out.println(title);

	}

}
