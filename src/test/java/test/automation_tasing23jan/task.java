package test.automation_tasing23jan;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class task {
	ChromeDriver driver;
	@Test(priority=1)
	void launch() {
		driver=new ChromeDriver();
	}
	@Test(priority=2)
	void appple() {
		driver.get("https://www.saucedemo.com/");
		
		
	}
	@Test(priority=3)
	void charger() {
		driver.manage().window().maximize();
		
	}
	@Test(priority=4)
	void user()
	{
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		driver.findElement(By.id("react-burger-menu-btn")).click();
		
		driver.findElement(By.id("logout_sidebar_link")).click();
		
	}
//	@Test(priority=5)
//	void pen() {
//		driver.close();
//	}

}
