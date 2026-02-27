package test.automation_tasing23jan;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class orangehrmtesing {
	{
}
	ChromeDriver driver;
	@Test
	void launch_setup() {
		driver=new ChromeDriver ();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	}
}
