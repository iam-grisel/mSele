package toCheckDataProviders;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ParallelModeExecutionOfDataProvider {

	@Test(dataProvider = "userdata1")
	public void test1(String s1, String s2) {
		System.out.println(s1);
		System.out.println(s2);
		System.out.println();
	}
	
	@DataProvider(name = "userdata1", parallel = true)
	// By default parallel is false. We need to set it true for parallel execution of data.
	
	public Object[][] dataToBeUsed(){
		Object[][] data1 = {
							{"1st data for s1","1st data for s2"},
							{"2nd data for s1","2nd data for s2"},
							{"3rd data for s1","3rd data for s2"},
							{"4th data for s1","4th data for s2"}
							};
		return data1;
	}
}
