package com.TestNGconcepts;

import org.testng.annotations.Test;

@Test(groups= {"AllTests"})
public class GroupingTestCases {
		
		@Test(groups={"smoke","regression"})
		public void test1() {
			System.out.println("Test1");	
		}
		
		@Test(groups={"sanity"})
		public void test2() {
			System.out.println("Test2");	
		}
		
		@Test(groups={"smoke","sanity"})
		public void test3() {
			System.out.println("Test3");	
		}
		
		@Test(groups={"smoke"})
		public void test4() {
			System.out.println("Test4");	
		}
		
		@Test(groups={"windows.regression"})
		public void test5() {
			System.out.println("Test5");	
		}
		
		@Test(groups={"windows.smoke"})
		public void test6() {
			System.out.println("Test6");	
		}
		
}
