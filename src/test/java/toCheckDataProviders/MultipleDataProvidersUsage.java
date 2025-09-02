package toCheckDataProviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class MultipleDataProvidersUsage {
	
	@Test (dataProvider = "userData1")
	public void test1(String firstName1, String middleName2, int rollNumber3) {
		System.out.print(firstName1+" ");
		System.out.print(middleName2+", ");
		System.out.println(rollNumber3);
	}
	
	@Test (dataProvider = "subjectData2")
	public void test2(String subject1, String subject2) {
		System.out.print(subject1+", ");
		System.out.println(subject2);
	}

	@DataProvider(name = "userData1")
	public Object[][] userData1() {
		Object[][] data1 = new Object[][] {{"Nandha","Kumar", 21}};
		return data1;	
	}
	
	@DataProvider(name = "subjectData2")
	public Object[][] userData2() {
		Object[][] data1 = new Object[][] {{"Maths","English"}};
		return data1;
	}
}
