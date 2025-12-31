package base;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import Utils.CommonUtils;
import Utils.MyXLSReader;
import pages.Accountlogoutpage;
import pages.Accountpage;
import pages.Accountsuccesspage;
import pages.Homepage;
import pages.Loginpage;
import pages.Newsletterpage;
import pages.Registerpage;
import pages.Searchpage;

public class Base {
	
	WebDriver driver;
	public Properties prop;
	public Homepage homepage;
	public Registerpage registerpage;
	public Accountsuccesspage accountsuccesspage;
	public Accountpage accountpage;
	public Newsletterpage newsletterpage;
	public Loginpage loginpage;
	public Accountlogoutpage accountlogoutpage;
	public Searchpage searchpage;
	public MyXLSReader myXLSReader;

	public WebDriver openapplicationURLinthebrowser() {

		prop = CommonUtils.loadPropertiesFile();
		myXLSReader = new MyXLSReader("\\src\\test\\resources\\DataSheetQA.xlsx");
	
		String browsername = prop.getProperty("browsername");
//		String browsername = myXLSReader.getCellData("DataSheet", 2, 11);
		
		
		if (browsername.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browsername.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browsername.equals("edge")) {
			driver = new EdgeDriver();
		} else if (browsername.equals("safari")) {
			driver = new SafariDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(prop.getProperty("url"));
	//	driver.get(myXLSReader.getCellData("DataSheet",2,1));
		
		return driver;
	}
	
	public void closebrowser(WebDriver driver)
	{
		if(driver!=null)
		{
			driver.quit();
		}
	}
	
}
	


