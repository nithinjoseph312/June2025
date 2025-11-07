package junitpkg;

import java.io.DataOutput;
import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Alert {
	ChromeDriver driver;
	@Before
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/admin/Desktop/web.html");
	}
	@Test
	public void login()
	{
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		org.openqa.selenium.Alert a=driver.switchTo().alert();
		String alerttext=a.getText();
		a.accept();
		System.out.println("alerttext="+alerttext);


		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("jdjdj");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("djjdd");
		driver.findElement(By.xpath("/html/body/input[4]")).click();
	}
	@Test
	public void screenshot() throws Exception
	{
	File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(src, new File("D://alertscreenshot.png"));
WebElement button=	driver.findElement(By.xpath("/html/body/input[1]"));
 File srs=button.getScreenshotAs(OutputType.FILE);
 FileHandler.copy(srs, new File("./screenshot/buttonscreenshot.png"));

	}

}
