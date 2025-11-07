package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Keralaproperty {

	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
		
	}
	@Test
	public void loginValidation() throws Exception
	{
		driver.findElement(By.xpath("//*[@id=\"ulogin\"]")).sendKeys("ggdh@gmail.com");
		driver.findElement(By.xpath("//*[@id=\"upass\"]")).sendKeys("sdj1233");
		driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
		Thread.sleep(3000);
		String actualurl=driver.getCurrentUrl();
		String expurl="https://keralaproperty.in/member/myhome/";
		Assert.assertEquals(actualurl,expurl,"incorrect url");
		
	}
}
