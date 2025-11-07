package junitpkg;



import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Rediff {

	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		
	}
@Test
public void login()
{
	driver.findElement(By.xpath("//form[@method='post']/div/div[2]/input")).sendKeys("fff");
	driver.findElement(By.xpath("//form[@method='post']/div/div[3]/div/input")).sendKeys("fddfg");
	driver.findElement(By.xpath("//form[@method='post']/div/div[4]/input")).click();
	driver.findElement(By.xpath("//form[@method='post']/div/div[6]/div/input")).sendKeys("567gghy");
	driver.findElement(By.xpath("//form[@method='post']/div/div[7]/div/input")).sendKeys("dhdh7678");
	}
@Test
public void dropDown()
{
	WebElement day=driver.findElement(By.xpath("//select[contains(@name,'DOB_Day')]"));
	Select daydetails=new Select(day);
	daydetails.selectByValue("01");
	WebElement month=driver.findElement(By.xpath("//select[contains(@name,'DOB_Month')]"));
	Select monthdetails=new Select(month);
	monthdetails.selectByIndex(05);
	WebElement year=driver.findElement(By.xpath("//select[contains(@name,'DOB_Year')]"));
	Select yeardetails=new Select(year);
	yeardetails.selectByValue("2005");
	
}
@Test
public void radiobutton()
{
	WebElement radiobutton=driver.findElement(By.xpath("//input[contains(@name,'gender')]"));
	if(!radiobutton.isSelected())
	{
		radiobutton.click();
	}
	else
	{
		System.out.println("radiobutton is selected");
	}
	

}

@Test
public void selectCountry()
{
	WebElement country=driver.findElement(By.xpath("//select[contains(@name,'country')]"));
	Select ob=new Select(country);
	ob.selectByValue("43");

}
@Test
public void selectCity()
{
	WebElement city=driver.findElement(By.xpath("//*[@id=\"div_city\"]/div/select"));
	Select ob=new Select(city);
	ob.selectByValue("Agra");
}

@After
public void teardown()
{
	driver.quit();
}
}
