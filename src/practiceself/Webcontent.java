package practiceself;

import org.openqa.selenium.chrome.ChromeDriver;

public class Webcontent {

	public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com");

	String actualtitle=driver.getTitle();
	String exptitle="Facebook-log in or sign up";
	if(actualtitle.equals(exptitle))
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("fail");
	}


	}

}
