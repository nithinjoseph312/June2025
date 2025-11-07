
package junitpkg;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.amazon.in/b?node=1389401031");
	}
	@Test
	public void LinkCount()
	{
		List<WebElement> links=driver.findElements(By.tagName("a"));
	System.out.println("Total no of link="+links.size());
	for(WebElement ele:links)
	{
		String link=ele.getAttribute("href");
		System.out.println("link="+link);
	}

	}

}
