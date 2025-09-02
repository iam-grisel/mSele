package shareDataUsingITestContext;

import org.testng.ITestContext;
import org.testng.annotations.Test;

public class shareDataFromOneTestToAnotherInDifferentClass {
	
	@Test
	public void UpdateUserName(ITestContext context1) {
		
		// The below section is copied and pasted here from the neighboring class from which the data is to be shared.
		String UsernameToBeUpdated1 = (String) context1.getAttribute("New Username");//"(String)" is a 'Add Cast to String' process.
		System.out.println("The updated username2 is: "+UsernameToBeUpdated1);
		//System.out.println(context1.getAttribute("New Username"));
		
	}

}
