package test_package;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base_package.base_class;
import page_pockage.cart_pageclass;

public class cart_testclass extends base_class{
 @Test
 public void initial()
 {
	 homePageObj.search();
 }
 
 @Test 
 public void cartTest()
 {
	 cartpageobj.cart();
 }
	
@Test
public void cartCheckTest()
{
	cartpageobj.cartcheck();
}


@Test 
public void cartremovalTest()
{
	cartpageobj.cartremoval();
}

@Test
public void verifyCartTest() throws Exception
{
	cartpageobj.cartremoval();
	cartpageobj.screenshot();
}
}
