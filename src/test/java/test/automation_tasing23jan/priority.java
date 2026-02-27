package test.automation_tasing23jan;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class priority {
	@AfterClass
	void a() {
		System.out.println("first ");
	
	}
	@Test//(priority=2)
	void b() {
		System.out.println("second");
		
		
	}
	@BeforeClass
	void c() {
		System.out.println("third");
	
		
	}


}
