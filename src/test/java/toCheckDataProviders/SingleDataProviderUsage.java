package toCheckDataProviders;

import java.lang.reflect.Method;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class SingleDataProviderUsage {
	
	@Test (dataProvider = "userData")
	public void test1(String firstName1, String middleName2, int rollNumber3) {
		System.out.print(firstName1+" ");
		System.out.print(middleName2+", ");
		System.out.println(rollNumber3);
	}
	
	@Test (dataProvider = "userData")
	public void test2(String subject1, String subject2) {
		System.out.print(subject1+", ");
		System.out.println(subject2);
	}
	
	@Test (dataProvider = "userData")
	public void test3(String s1, String s2) {
		System.out.println(s1);
		System.out.println(s2);
	}

	@DataProvider(name = "userData")
	public Object[][] userData1(Method method1) {
		Object[][] data1 = {{"Nandha","Kumar", 21}};
		Object[][] data2 = {{"Maths","English"}};
		Object[][] data3 = {{"1. Please provide 1st test data in row1","2. Please provide 2nd test data in row1"},
							{"3. Please provide 1st test data in row2","4. Please provide 2nd test data in row2"}};
		String methodName1 = method1.getName();
		if(methodName1.equals("test1")) {
			return data1;
		}
		else if(methodName1.equals("test2")) {
			return data2;
		}
		else {
		return data3;
		}
	}
}
