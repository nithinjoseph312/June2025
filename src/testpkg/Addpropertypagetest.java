package testpkg;

import org.testng.annotations.Test;

import basepkg.Keralapropertybase;

public class Addpropertypagetest extends Keralapropertybase {
	@Test(priority=0)
	public void addpropertylink()
	{
		ap.addproperty();
	}
	@Test(priority=1)
	public void propertyfortest()
	{
		ap.propertyfor();
	}
	@Test(priority=2)
	public void listplantype()
	{
		ap.listplan();
	}
	@Test(priority=3)
	public void propertyinfotest() throws Exception
	{
		ap.setprorpertyinfo();
	}
	@Test(priority=4)
	public void summarytest()
	{
		ap.propertysummary();
	}
	@Test(priority=5)
	public void Fileupload() 
	{
	
		ap.fileupload();
	}

}
