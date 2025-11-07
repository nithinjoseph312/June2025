package practiceself;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FalconAcademy {
	ChromeDriver driver;
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.falconxacademy.com/");
	}

	@Test
	public void titleVerification()
	{
		String actualtitle=driver.getTitle();
		String expecttitle="Falcon Academy";
		if(actualtitle.equals(expecttitle))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
	}
	@Test
	public void linkDisplay()
	{
		List<WebElement> links=driver.findElements(By.tagName("a"));//link
	System.out.println("total link="+links.size());//link size
	for(WebElement ele:links)//link display
	{
		String link=ele.getAttribute("href");//link
	    String linkText=ele.getText();//linkText
		System.out.println("link="+link+"-------"+linkText);
	}
		
	}
	@Test

	public void linkVerification()
	{
	List<WebElement> link=driver.findElements(By.tagName("a"));
	for(WebElement ele:link)
	{
		String links=ele.getAttribute("href");
		linkVerify(links);
	}
	
	}
	private void linkVerify(String links) {
		try {
			URI ob=new URI(links);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
			if(con.getResponseCode()==200)
			{
				System.out.println("successful link......."+links);
				
			}
			else if(con.getResponseCode()==404)
			{
				System.out.println("broken link......."+links);
			}
			else
			{
				System.out.println("other link...."+links);
			}
		} catch (Exception e) {
			
		System.out.println(e.getMessage());
		}
	
		
	}

	@Test
	public void contentVerificaion()
	{
		driver.findElement(By.tagName("a"));//logo
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("course");//searchbar
	
		driver.findElement(By.xpath("//button[@id='signup']"));//signup
		driver.findElement(By.id("login"));//login
	}
	
}
