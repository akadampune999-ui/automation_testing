package test.automation_tasing23jan;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotation {
	
	@AfterTest
	void first() {
		System.out.println("kadam");
	}
	@BeforeTest
	void second() {
		System.out.println("aniket");
		
	}
	@Test
	void third() {
		System.out.println("vishnu");
	}

}
