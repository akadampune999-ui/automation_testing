package test.automation_tasing23jan;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class annotation_class {
	@AfterSuite
	void a() {
		System.out.println("aftersuite");
	}
	@AfterMethod
	void b() {
		System.out.println("aftermethods");
	}
@BeforeTest
	void c() {
		System.out.println("beforetest");
	}
@AfterTest
	void d() {
		System.out.println("aftertest");
	}
@BeforeMethod
    void e() {
	System.out.println("beformethod");
	
	
}
@BeforeSuite
void f() {
	System.out.println("beforesuite");
}
@BeforeClass
void g() {
	System.out.println("beforeclass");
}
@AfterClass
void h() {
	System.out.println("afterclass");
}
@Test
void i() {
	System.out.println("test");
}






}
