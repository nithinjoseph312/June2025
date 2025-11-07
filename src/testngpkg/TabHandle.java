package testngpkg;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TabHandle {
	WebDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		
	}
	@Test
	public void test()
	{
		driver.get("https://demo.guru99.com/popup.php");
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.ebay.com/");
		driver.switchTo().newWindow(WindowType.TAB);
		
	ArrayList<String> li =new ArrayList<> (driver.getWindowHandles());
	driver.switchTo().window(li.get(1));
	}

}
