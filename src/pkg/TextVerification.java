package pkg;

import org.openqa.selenium.chrome.ChromeDriver;

public class TextVerification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeDriver driver=new ChromeDriver();
driver.get("https://www.google.com");
String source=driver.getPageSource();
String expsource="Gmail";
if(source.contains(expsource))
{
	System.out.println("Text is present");
}
else
{
	System.out.println("Text is not present");
}


	}

}
