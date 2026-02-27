package test.automation_tasing23jan;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshotHandling {
	 ChromeDriver driver;
	 void flipcart_launch() throws InterruptedException
	 {
		 driver=new ChromeDriver();
		 driver.get("https://www.flipkart.com/");
		 Thread.sleep(5000);
		 driver.manage().window().maximize();
		 }
	 void screen_shot() throws IOException
	 {
		 File ts=driver.getScreenshotAs(OutputType.FILE);
		 File dest=new File("C:\\Users\\Aniket Kadam\\Pictures\\Screenshots\\flipcart.jpg");
		 FileHandler.copy(ts, dest);
	 }
	 void partical_ss()
	 {
		 WebElement image=driver.findElement(By.xpath("//img[@alt='FLIPKAR'T]"));
		 File src=image.getScreenshotAs(Output.f)
	 }
	 public static void main(String[] args) throws IOException, InterruptedException {
		 screenshotHandling ob=new screenshotHandling();
		 ob.flipcart_launch();
		 ob.screen_shot();
		
	}
		
	}
	

