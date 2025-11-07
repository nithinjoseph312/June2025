package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Createpage;

public class Baseclass {
	public static WebDriver driver;
	public Createpage cp;
	@BeforeClass
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/?__tn__=*F");
	}
	@BeforeMethod
	public void cpmethod()
	{
		cp=new Createpage(driver);
	}
	

}
