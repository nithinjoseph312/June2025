package junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeTestAutomation {
ChromeDriver driver;
@Before
public void setup()
{
	driver=new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
}
@Test
public void titleVerification()
{
	String acttitle=driver.getTitle();
	String exptitle="Practice Test";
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
	driver.findElement(By.name("username")).sendKeys("student");
	driver.findElement(By.id("password")).sendKeys("Password123");
	driver.findElement(By.id("submit")).click();
}
@After
public void tearDown()
{
	driver.quit();
}
}
