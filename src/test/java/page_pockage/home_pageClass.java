package page_pockage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class home_pageClass {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"twotabsearchtextbox\"]") WebElement searchbar;
	@FindBy(xpath="")WebElement lap;

	public home_pageClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}




	public String titleVerify()
	{
		return driver.getTitle();
	}
	
	public void search()
	{
		searchbar.sendKeys("Laptop");
		lap.click();
		
	}
	
	public void  window()
	{
		driver.switchTo().newWindow(WindowType.WINDOW);
	}
	
	
	
}
