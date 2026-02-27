package test.automation_tasing23jan;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatorsinselinium {
	ChromeDriver Driver;
	void launch_setup() {
		Driver=new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://www.demoblaze.com/");
		
		
		
	}
	void xpath_locator() throws InterruptedException
	{
		//Driver.findElement(By.xpath("//a[@id='signin2']")).click();
		//Driver.findElement(By.xpath("//input[@id='sign-username']")).sendKeys("aniket");
		//Driver.findElement(By.xpath("//input[@type='password']")).sendKeys("ani1223");
		//Driver.findElement(By.xpath("//button[@onclick='register()']")).click();
		Thread.sleep(5000);
		// by tagname
		//Driver.findElement(By.xpath("//img")).click();
		//by tagname[text()='value'
        //Driver.findElement(By.xpath("//a[text()='Samsung galaxy s6']")).click();
		Driver.findElement(By.xpath("//a[contains(text(),'Samsung')]")).click();
		Driver.findElement(By.xpath("//a[@"))
}
	void css_selectorlocator()
	{
		Driver.findElement(By.cssSelector("a[id='login2']")).click();
		Driver.findElement(By.cssSelector("input[id='loginusername']")).sendKeys("om");
		Driver.findElement(By.cssSelector("input[id='loginpassword']")).sendKeys("12233");
		Driver.findElement(By.cssSelector("button[onclick='logIn()']")).click();
	
		
	}
	void tagname_setup() {
		Driver.findElement(By.cssSelector("a.nav-link")).click();
	}
	public static void main(String[] args) throws InterruptedException {
		locatorsinselinium ob=new  locatorsinselinium();
		ob.launch_setup();
		ob.xpath_locator();
		
		//ob.css_selectorlocator();
		//ob.tagname_setup();
	}

}
