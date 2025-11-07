package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Createpage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"reg_pages_msg\"]/a")
	WebElement fbcreatepagelink;
	@FindBy(xpath="//*[@id=\"blueBarDOMInspector\"]/div/div[2]/div/div/span/a")
	WebElement fbsignupbutton;
	@FindBy(tagName="a")
	List<WebElement> link;
	
	
	public Createpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void createpageclick()
	{
		fbcreatepagelink.click();
	}
	public String titleverification()
	{
		return driver.getTitle();
	}
	public void signupbuttonclick()
	{
		fbsignupbutton.click();
	}
	public String contentVerification()
	{
		return driver.getPageSource();
	}
	public int link()
	{
		return link.size();
	}

}
