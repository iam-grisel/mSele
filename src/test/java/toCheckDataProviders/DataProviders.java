package toCheckDataProviders;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	// We can call the method in the below data-provider into the desired class:
	@DataProvider(name = "loginData3")
	public Object[][] Array2D1() {
		Object[][] data3 = new Object[][] {
			{"standard_user","secret_sauce"},
			{"wrong-usernameABC","wrong-passwordABC"},
			{"wrong-usernameABD","wrong-passwordABD"}
		};
		return data3;
	}
}
