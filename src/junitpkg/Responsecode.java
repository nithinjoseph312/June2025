package junitpkg;


import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;

import org.junit.Test;

public class Responsecode {
	String link="https://wwww.facebook.com";
	@Test
	public void test() throws Exception
	{
		URI ob=new URI(link);
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	con.connect();
	int code=con.getResponseCode();
	System.out.println(code);
	if(code==200)
	{
		System.out.println("successful link");
	}
	
	}

}
