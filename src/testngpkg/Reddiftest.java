package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Reddiftest {

	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	@Test
	public void test()
	{
		String text=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input")).getAttribute("value");
		String exp="check availabity";
		Assert.assertEquals(text, exp);
	}
	
}
