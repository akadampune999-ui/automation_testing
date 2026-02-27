package test.automation_tasing23jan;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class test {
	
	void invalid_login()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Aniket Kadam\\eclipse-workspace\\28octcorejava\\automation_tasing23jan\\driverresources\\chromedriver.exe");
		System.out.println("1.Configure chromedriver");
		
		//2.Initialize webdriver
		ChromeDriver driver=new ChromeDriver();
		System.out.println("2.Initialize chromedriver");

		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//uing ID locatore finding email textbox
		driver.findElement(By.id("email")).sendKeys("aniket@gmail.com");
		
		
		driver.findElement(By.id("pass")).sendKeys("ani123");
		
		driver.findElement(By.name("login")).click();
		System.out.println("test fb login using ID");
	}
		void forget_pass()
		{
		  
			Driver.findElement(By.linkText("Forgotten account?")).click();
		}
		void partial_linktext()
		{
		  Driver.findElement(By.partialLinkText("Forgotten"));	
		}
		

	
	public static void main(String args[]) {
		test ob = new test ();
		ob.invalid_login();
		ob.forget_pass();
	}

}