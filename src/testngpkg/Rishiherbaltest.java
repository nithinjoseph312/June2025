package testngpkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class Rishiherbaltest {
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver= new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/health");
	}
	@Test(priority=0)
	public void logoVerification()
	{
		WebElement logo=driver.findElement(By.xpath("//*[@id=\"logo\"]/a/img"));
		if(logo.isDisplayed())
		{
			System.out.println("logo is present");
		}
		else
		{
			System.out.println("logo is not present");
		}
	}
	@Test(priority=1)
	public void linkCount()
	{
		List<WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println("total no of links="+link.size());
	}
	@Test(priority=2)
	public void textVerification()
	{
		String s=driver.getPageSource();
		if(s.contains("health"))
		{
			System.out.println("health text is present");
		}
		else
		{
			System.out.println("health text is not present");
		}
	}
	@Test(priority=3)
	public void SkinMenu()
	{
		driver.findElement(By.xpath("//*[@id=\"menu\"]/ul/li[4]/a")).click();
	
	}

	@Test(priority=4)
	public void SortByPrice()
	{
		WebElement price=driver.findElement(By.xpath("//*[@id=\"input-sort\"]"));
		Select pricedetails=new Select(price);
		pricedetails.selectByValue("price-asc");
	}
	@Parameters({"email","pass"})
	@Test(priority=5)
	public void myAccount(String email,String pass) throws InterruptedException
	{
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/a/span")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[1]/input")).sendKeys("email");
	
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/div[2]/input")).sendKeys("pass");
	
		driver.findElement(By.xpath("//*[@id=\"cont-login-with-email\"]/form/button[1]")).click();
		System.out.println("email="+email);
		System.out.println(pass);
	
	}
	



}
