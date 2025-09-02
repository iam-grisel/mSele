package testNGenabled;

import org.testng.annotations.Test;

public class DemoTest2 {
	
	//Just assume this class has test cases for logout:
	
	@Test
	public void logout1() {
		System.out.println("logout1");
	}
	
	@Test(enabled = false)
	public void logout2() {
		System.out.println("logout2");
	}

	@Test
	public void logout3() {
		System.out.println("logout3");
	}

	@Test
	public void logout4() {
		System.out.println("logout4");
	}
}
