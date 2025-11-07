package testngpkg;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AmazonWindow {
	WebDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
	}
	@Test
	public void test() throws Exception

	{
	
	String parentwindow=driver.getWindowHandle();
driver.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("phones");
driver.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div[1]/div/span[1]/div[1]/div[3]/div/div/div/div/span/div/div/div/div[2]/div/div/div[1]/a/h2")).click();
Set<String> tabdetails=driver.getWindowHandles();
for(String handle:tabdetails)
{
	if(!handle.equalsIgnoreCase(parentwindow))
	{
		driver.switchTo().window(handle);
		
		Thread.sleep(2000)	;
	
	driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[40]/div[1]/span/span/span/input")).click();
	}
	
}


		
	}

}
