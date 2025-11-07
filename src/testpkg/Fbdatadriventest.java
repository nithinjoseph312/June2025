package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.FbloginPage;
import utilitypkg.Excelutils;

public class Fbdatadriventest extends Baseclass {
	@Test
	public void getLoginwithdata() throws Exception
	{
		FbloginPage l=new FbloginPage(driver);
		String x= "C:\\Users\\admin\\Desktop\\Book1.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutils.getRowcount(x, sheet);
		for(int i=1;i<=rowcount;i++)
		{
			String username=Excelutils.getCellvalue(x, sheet, i, 0);
			System.out.println(username);
			String password=Excelutils.getCellvalue(x, sheet, i, 1);
			System.out.println(password);
			l.setValues(username, password);
			l.loginClick();
			driver.navigate().back();
			Thread.sleep(3000);
			
		}
		
		
	}

}
