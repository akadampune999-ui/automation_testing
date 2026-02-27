package test.automation_tasing23jan;

import java.sql.Driver;

import org.openqa.selenium.chrome.ChromeDriver;

public class fb_test {
	void lounch_fb()
	{
	  test driver=new test();
	  driver.get("\"https://www.facebook.com/\"");
	}
	
	void invalid_login()
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Aniket Kadam\\eclipse-workspace\\28octcorejava\\automation_tasing23jan\\driverresources\\chromedriver.exe");
		System.out.println("1.Configure chromedriver");
		
		//2.Initialize webdriver
		ChromeDriver Driver=new ChromeDriver();
		System.out.println("2.Initialize chromedriver");


}
}