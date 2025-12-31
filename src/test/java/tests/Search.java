package tests;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;
import base.Base;
import pages.Homepage;
import pages.Searchpage;

public class Search extends Base{

	public WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = openapplicationURLinthebrowser();
		homepage = new Homepage(driver);
		
	}

	@AfterMethod
	public void teardown()
	{
		closebrowser(driver);
	}


	@Test(priority = 1)
	public void VerifySearchingWithExistingProductName()
	{
		homepage.enterproductintosearchboxfield(prop.getProperty("existingproductone"));
		searchpage = homepage.clickonsearchbutton();
		Assert.assertTrue(searchpage.isproductdisplayedinsearchresults());
	
	}

	@Test(priority = 2)
	public void VerifySearchingWithNonExistingProductName()
	{
		homepage.enterproductintosearchboxfield(prop.getProperty("nonexistingproduct"));
		searchpage = homepage.clickonsearchbutton();
		Assert.assertEquals(searchpage.getmassage(),"There is no product that matches the search criteria.");
		
	}

	@Test(priority = 3)
	public void VerifySearchingWithoutprovidingAnyProductName() 
	{
		searchpage = homepage.clickonsearchbutton();
		Assert.assertEquals(searchpage.getmassage(),"There is no product that matches the search criteria.");
	
	}

}
