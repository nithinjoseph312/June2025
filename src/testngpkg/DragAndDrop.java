package testngpkg;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragAndDrop {
ChromeDriver driver;
@BeforeTest
public void setUp()
{
	driver=new ChromeDriver();
	driver.get("https://demo.guru99.com/test/drag_drop.html");
	
	driver.manage().window().maximize();
}
@Test
public void dragdroptest() throws InterruptedException 
{
	
	WebElement amount1=driver.findElement(By.xpath("//*[@id=\"credit\"]/a"));
	WebElement dropamount1=driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
	WebElement bank=driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
	WebElement dropaccount1=driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
	WebElement amount2=driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
	WebElement dropamount2=driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
	WebElement sales=driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
	WebElement dropaccount2=driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
	Thread.sleep(4000);
	Actions act=new Actions(driver);
	act.dragAndDrop(bank, dropaccount1);
	act.dragAndDrop(amount2, dropamount1);
	act.dragAndDrop(sales, dropaccount2);
	act.dragAndDrop(amount2, dropamount2);
	act.perform();
	WebElement perfect= driver.findElement(By.xpath("//*[@id=\"equal\"]/a"));
	boolean p=perfect.isDisplayed();
	Assert.assertTrue(p);

}
}
