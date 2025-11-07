package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Addpropertypage;
import pagepkg.Keralapropertyloginpage;

public class Keralapropertybase {
	public static WebDriver driver;
	public Keralapropertyloginpage lp;
	public Addpropertypage ap;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@BeforeMethod
	public void method()
	{
		lp=new Keralapropertyloginpage(driver);
		ap=new Addpropertypage(driver);
	
	}
	

}
