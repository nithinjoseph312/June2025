package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Addpropertypage {
WebDriver driver;
@FindBy(xpath="/html/body/div[3]/div/div/div[1]/div/ul/li[3]/a")
WebElement addproperty;
@FindBy(name="proptype")
WebElement propertytype;
@FindBy(name="listtype")
WebElement plantype;
@FindBy(name="proplabel")
WebElement label;
@FindBy(name="propcategory")
WebElement category;
@FindBy(name="propcost")
WebElement expprice;
@FindBy(name="propbeds")
WebElement bed;
@FindBy(name="propbaths")
WebElement bath;
@FindBy(name="district")
WebElement dist;
@FindBy(xpath="//*[@id=\"proplocation\"]")
WebElement locat;
@FindBy(name="propaddress")
WebElement address;
@FindBy(name="introlabel")
WebElement intro;
@FindBy(xpath="//*[@id=\"frm_property\"]/div[9]/div/div/ul/li[1]/a")
WebElement summary;
@FindBy(xpath="/html/body")
WebElement summarytext;
@FindBy(xpath="//*[@id=\"userfile\"]")
WebElement doc;
public Addpropertypage(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void addproperty()
{
	addproperty.click();
}
public void propertyfor()
{
	Select pfor=new Select(propertytype);
 pfor.selectByValue("rent");
}
public void listplan()
{
	Select plan=new Select(plantype);
	plan.selectByValue("featured");
}
public void setprorpertyinfo() throws Exception
{
	label.sendKeys("land");
	Select c=new Select(category);
	c.selectByValue("7");
	expprice.sendKeys("500000");
	bed.sendKeys("15");
	bath.sendKeys("8");
	Select district=new Select(dist);
	district.selectByValue("7");
	Thread.sleep(3000);
Select l=new Select(locat);
l.selectByValue("336");
address.sendKeys("divine apartment");
}
public void propertysummary()
{
	intro.sendKeys("building");
	driver.switchTo().frame(0);
	summarytext.sendKeys("good life");
	
}
public void fileupload()
{
	doc.sendKeys("D:\\Severity and Priority.docx");
}

}

