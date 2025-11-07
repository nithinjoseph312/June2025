package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/b?node=1389401031");
		
	}
	@Test
	public void locatelement() throws Exception
	{
		Thread.sleep(3000);
		driver.findElement(By.xpath("//form[@id='nav-search-bar-form']/div[2]/div/input")).sendKeys("phone");//value phone
		driver.findElement(By.xpath("//form[@id='nav-search-bar-form']/div[3]/div/span/input")).click();//search button
		driver.findElement(By.xpath("//span[@id='nav-cart-count']")).click();//cart
	driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[3]/div/a")).click();//sell
	driver.findElement(By.xpath("//header[@id='navbar-main']/div/div[5]/div/a")).click();//hamburg
	driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[4]/div/a")).click();//bestsellers
	driver.findElement(By.xpath("//div[@id='nav-xshop']/ul/li[6]/div/a")).click();
		
	}

}
