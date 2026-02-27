package test.automation_tasing23jan;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class printnum {
	
	 
	@Parameters({"S"})
	@Test
	void num(int num) {
		System.out.println("the number is:+num");
		
	}

}
