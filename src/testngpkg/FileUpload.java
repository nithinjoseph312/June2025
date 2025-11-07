package testngpkg;

import java.io.FileInputStream;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class FileUpload {
	ChromeDriver driver;
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
	}
@Test
public void fileUpload()
{
	
	driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).sendKeys("C:\\Users\\admin\\Pictures\\image1.png");
	
	WebElement checkbox=driver.findElement(By.xpath("//*[@id=\"terms\"]"));
	if(checkbox.isSelected())
	{
		System.out.println("checkbox is selected");
	}
	else
	{
		checkbox.click();
	}
	WebElement button=driver.findElement(By.xpath("//*[@id=\"submitbutton\"]"));
	if(button.isEnabled())
	{
		System.out.println("button enabled");
	}
	else
	{
		System.out.println("button not enabled");
	}
	button.click();
}
}
