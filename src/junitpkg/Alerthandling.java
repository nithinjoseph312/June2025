package junitpkg;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Alerthandling {

	ChromeDriver driver;
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/admin/Desktop/web.html");
	}
	@Test
	public void alertHandle()
	{
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		Alert a=driver.switchTo().alert();
	String alerttext=a.getText();
	System.out.println("alerttext="+alerttext);
		a.accept();
		//a.dismiss()//
		
		
		
	}
	@Test
	public void screenshot() throws Exception
	{
	  File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	  FileHandler.copy(src, new File("D://screenshot.png")); 
	  WebElement button=driver.findElement(By.xpath("/html/body/input[1]"));
	File s=button.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("./screenshot/button.png"));
	}
}
