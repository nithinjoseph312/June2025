package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	ChromeDriver driver;
	@Before
	public void Setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
	}
	@Test
	public void titleVerification()
	{
		String actualtitle=driver.getTitle();
		String exptitle="Google";
		if(actualtitle.equals(exptitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
	}
	@Test
	public void textVerification()
	{
		String text=driver.getPageSource();
		if(text.contains("Gmail"))
		{
			System.out.println("Text is present");
		}
		else
		{
			System.out.println("text is not present");
		}
	}
	
	@After
	public void tearDown()
	{
		driver.quit();
	}

}
