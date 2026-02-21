package page_pockage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class cart_pageclass {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"a9afc353-e39f-4327-b564-47fbf67179b7\"]/div/div/div/div/span/div/div/div/div[1]/div/div[2]/div/span/a/div/img") WebElement lap;
	@FindBy(xpath="")WebElement remove;
	@FindBy(xpath="//*[@id=\"a-autoid-3-announce\"]")WebElement addtocart;
	@FindBy(xpath="")WebElement cart;
	

	public cart_pageclass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	public void cart()
	{
		addtocart.click();
	}
	
	public void cartcheck()
	{
		cart.click();
		System.out.println("cart count is 1");
	}
	
	 public void cartremoval()
	 {
		 remove.click();
		 
		 
	 }
	
	
	public void screenshot() throws Exception
	{
		File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1,new File("./screenshot/amazon.png"));
		System.out.println("cart is empty");
		
	}

}
