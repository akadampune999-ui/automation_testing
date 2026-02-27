package test.automation_tasing23jan;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class prioritytesting {
	ChromeDriver driver;
	@Test(priority=1)
	void launch() {
		driver=new ChromeDriver();
	}
	@Test(priority=2)
	void appple() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	@Test(priority=3)
	void charger() {
		driver.manage().window().maximize();
		
	}
	@Test(priority=4)
	void pen() {
		driver.close();
	}

}
