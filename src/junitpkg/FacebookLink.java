package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLink {
	ChromeDriver driver;
	@Before
	public void setup()
	
	{
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	@Test
	public void test()
	{
		List<WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println("total link="+link.size());
		for(WebElement ele:link)
		{
			String links=ele.getAttribute("href");
			verifyLink(links);
		}
		
	}
	private void verifyLink(String links)
{
		try
		{
		URI ob=new URI(links);
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	con.connect();
	if(con.getResponseCode()==200)
	{
		System.out.println("successful.."+links);
	}
	else if(con.getResponseCode()==404)
	{
		System.out.println("broken...."+links);
	}
	else
	{
		System.out.println("other responsecode");
	}
		
	}
	catch(Exception e)
		{
		System.out.println(e.getMessage());
		}
	

	}
}
