package pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Keralapropertyloginpage {
	WebDriver driver;
	@FindBy(name="ulogin")
	WebElement email;
	@FindBy(id="upass")
	WebElement pswd;
	@FindBy(id="sub_logbtn")
	WebElement button;
	@FindBy(tagName="a")
List<WebElement> link;
	public Keralapropertyloginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setValues(String username,String password)
	{
		email.sendKeys(username);
		pswd.sendKeys(password);
	}
	public void button()
	{
		button.click();
	}
	public String  url()
	{
		return driver.getCurrentUrl();
	}
	public int linkcount()
	{
		return link.size();
	}

}
