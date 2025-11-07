package testpkg;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Keralapropertybase;
import pagepkg.Keralapropertyloginpage;

public class Keralapropertylogintest extends Keralapropertybase{
@Test
public void logintest() throws Exception
{
	lp.setValues("nithinjoseph312@gmail.com", "nithin123");
	lp.button();
	Thread.sleep(3000);
    String currenturl=lp.url();
	System.out.println(currenturl);
	Assert.assertEquals(currenturl, "https://keralaproperty.in/member/myhome/");
	lp.linkcount();
	System.out.println(lp.linkcount());

	
}





}
