package testngpkg;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.internal.annotations.TestAnnotation;

public class Testngdemo {
	@BeforeTest
	public void setup()
	{
		System.out.println("browseropen");
	}
	@BeforeMethod
	public void url()
	{
		System.out.println("url loading");
	}
	@Test(priority=0,dependsOnMethods="test3")
	public void test1()
	{
		System.out.println("test1");
	}
	@Test(priority=-1 ,enabled=false)//skip test
	public void test2()
	{
		System.out.println("test2");
	}
	@Test(priority=1,invocationCount=3)//no of times execute
	public void test3()
	{
		System.out.println("test3");
	}
	@Test
	public void test4()
	{
		System.out.println("test4");
	}
	@AfterMethod
	public void reporting()
	{
		System.out.println("report ");
	}
	@AfterTest
	public void browserclose()
	{
		System.out.println("browserclose");
	}

}
