package test_package;
import org.testng.annotations.Test;

import base_package.base_class;

public class home_testClass extends base_class {

	
	
	@Test
	public void titleVerification()
	{
		String actual_title=homePageObj.titleVerify();
		String expected_title="Amazon";
		if((actual_title).equals(expected_title))
		{
			System.out.println("Titles matched");
			System.out.println(actual_title);
		}
		else
		{
			System.out.println("Titles are not matched");
			System.out.println(actual_title);
		}
	}
	
	@Test
	public void searchingTest()
	{
		homePageObj.search();
	}
	
	@Test
	public void windowTest()
	{
		homePageObj.window();
	}
	
	

}


