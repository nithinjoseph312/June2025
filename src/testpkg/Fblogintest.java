package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.FbloginPage;

public class Fblogintest extends Baseclass{
	@Test
	public void logintest()
	{
		FbloginPage login=new FbloginPage(driver);
		login.setValues("xyz@gmail.com", "gggh13");
		login.loginClick();
	}

}
