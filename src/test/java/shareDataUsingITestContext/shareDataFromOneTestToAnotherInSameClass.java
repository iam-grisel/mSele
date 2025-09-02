package shareDataUsingITestContext;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class shareDataFromOneTestToAnotherInSameClass {
	
	@Test
	public void createUser(ITestContext context1) {
		String UserName1 = "Ramu";
		context1.setAttribute("New Username", UserName1 ); // Similar to adding element in Map as key-value pair.
	}
	
	@Test
	public void updateUser(ITestContext context1) {
		String UsernameToBeUpdated1 = (String) context1.getAttribute("New Username");//"(String)" is a 'Add Cast to String' process.
		System.out.println("The updated username is: "+UsernameToBeUpdated1);
		//System.out.println(context1.getAttribute("New Username"));
	}

}
