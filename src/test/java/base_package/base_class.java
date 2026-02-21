package base_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_pockage.cart_pageclass;
import page_pockage.home_pageClass;

public class base_class {

	public static WebDriver driver;
	public home_pageClass homePageObj ;
	public cart_pageclass cartpageobj;
	
	@BeforeTest
	public void setUp()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.com");
		driver.manage().window().maximize();
		
	}
	@BeforeMethod()
	public void objdeclrmthd()
	{
		homePageObj=new home_pageClass(driver);
		cartpageobj=new cart_pageclass(driver);
	}
	
}
