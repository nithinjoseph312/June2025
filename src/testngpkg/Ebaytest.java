package testngpkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Ebaytest {
	ChromeDriver driver;
	@BeforeTest
	public  void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
	}
@Test(priority=1)
public void test()
{
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	WebElement menu=driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/a"));
	Actions act=new Actions(driver);
	act.moveToElement(menu).perform();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[3]/div[2]/div[1]/nav[1]/ul/li[1]/a"))).click();
	
	
}
@Test(priority=4)
public void titleVerification()
{
	String acttitle=driver.getTitle();
	String exptitle=" eBay";
	Assert.assertEquals(acttitle, exptitle,"test is failed ");
}
@Test(priority=2)
public void buttontext()
{
	WebElement button=driver.findElement(By.xpath("//*[@id=\"gh-search-btn\"]/span"));
	String actbuttontext=button.getText();
	String expbuttontext="search";
	Assert.assertEquals(actbuttontext, expbuttontext,"case different");
	System.out.println("same text");
}
@Test(priority=3)
public void logo()
{
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
boolean logo=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"gh-logo\"]"))).isDisplayed();
Assert.assertTrue(logo);
System.out.println("logo present");

}


}
