package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	ChromeDriver driver;
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
		
	}
	@Test
	public void textVerification()
	{
		String acttext=driver.getPageSource();
		if(acttext.contains("Create"))
		{
			System.out.println("text present");
		}
		else
		{
			System.out.println("text not present");
		}
	}
	@Test
	public void titleVerification()
	{
		String acttitle=driver.getTitle();
		String exptitle="Facebook – log in or sign up";
		if(acttitle.equals(exptitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
	}
	
	@Test
	public void login()
	{
		driver.findElement(By.name("email")).sendKeys("nithinjoseph312@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("jsjdjsdjk7888*");
	driver.findElement(By.name("login")).click();
	
		
		
	}
	@After
	public void tearDown()
	
	{
		driver.quit();
	}

}
