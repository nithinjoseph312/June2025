package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeralaPropertyLogin {

	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	@Test
	public void login()
	{
		driver.findElement(By.xpath("//input[@name='ulogin']")).sendKeys("fredf");
		driver.findElement(By.xpath("//input[@id='upass']")).sendKeys("dydu");
		driver.findElement(By.xpath("//input[@type='button']")).click();
	}
	
}
