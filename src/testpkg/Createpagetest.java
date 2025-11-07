package testpkg;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Createpage;

public class Createpagetest extends Baseclass{
	@Test
	public void createpagetest()
	{
		
		cp.createpageclick();
		String actualtitle=cp.titleverification();
		String exptitle="Facebook";
		Assert.assertEquals(actualtitle, exptitle);
		System.out.println(actualtitle);
	}
	@Test
	public void signupbuttonclick()
	{
		cp.signupbuttonclick();
	}
	@Test
	public void contentVerification()
	{
		String content=cp.contentVerification();
		Assert.assertTrue(content.contains("Create a Page"));
	
	}
	@Test
	public void linkcount()
	{
		int count=cp.link();
		System.out.println(count);
		Assert.assertTrue(count==10);
	}
	

}
