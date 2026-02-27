package test.automation_tasing23jan;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class orangehrm {
	ChromeDriver driver;
	void launch_setup() {
		driver=new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	void xpath_setup() {
		//driver.findElement(By.xpath("//input[@placeholder='username']")).click();
		driver.findElement(By.xpath("//input[@class='oxd-input oxd-input--active']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit'")).click();
	}
	void cssselector_setup() {
	  driver.findElement(By.cssSelector("input[name='password']")).sendKeys("admin123");
	}
	void tagnameclassname_setup(){
		999
		
	}
	public static void main(String[] args) {
		orangehrm ob=new orangehrm();
		ob.launch_setup();
		//ob.xpath_setup();
		ob.cssselector_setup();
	}

}
