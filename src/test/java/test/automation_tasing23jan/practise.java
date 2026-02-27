package test.automation_tasing23jan;


import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class practise {
	ChromeDriver driver;

	@BeforeTest
    public void set() {

        System.out.println("Launching browser...");
        driver = new ChromeDriver();   // initialize
        driver.manage().window().maximize();
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    @Test
    public void login() {

        System.out.println("Running Login Test");

        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
        driver.findElement(By.id("submit")).click();
    }

    @AfterTest
    public void close() {

        System.out.println("Closing browser...");
        driver.quit();
    }
}

