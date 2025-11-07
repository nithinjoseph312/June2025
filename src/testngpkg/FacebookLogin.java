package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class FacebookLogin {
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
	
		driver.get("https://www.facebook.com/?__tn__=*F");
	}
	@Parameters({"email","pass"})
	@Test
	public void login(String email,String pass)
	{
		driver.findElement(By.name("email")).sendKeys("email");
		driver.findElement(By.name("pass")).sendKeys("pass");
		driver.findElement(By.name("login")).click();
		System.out.println("value="+email);
	}

	
	

}
