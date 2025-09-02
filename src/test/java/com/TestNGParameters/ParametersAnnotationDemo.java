package com.TestNGParameters;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;

public class ParametersAnnotationDemo {
	
	@Parameters ({"browser","URL"})
	@Test
	public void parameterAnnotationTest(@Optional("edge") String browserName, String testURL) {
		System.out.println("The browsername is "+browserName+" and URL is "+testURL);
		
	}
}
