package toCheckDataProviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class RunOnlySpecificDataFromDataProvider {
	
	@Test(dataProvider = "userdata1")
	public void test1(String s1, String s2) {
		System.out.println("Data for s1 is: "+s1);
		System.out.println("Data for s2 is: "+s2);
	}

	@DataProvider(name = "userdata1", indices = {0,2}) //'indices' is used to invoke data from a specific index of DataProvider.
	public Object[][] DataToBeUsed1(){
		Object[][] data1 = {
				{"0th index data for s1", "0th index data for s2"},
				{"1st index data for s1", "1st index data for s2"},
				{"2nd index data for s1", "2nd index data for s2"},
				{"3rd index data for s1", "3rd index data for s2"}
				};
		return data1;
		}
	}
