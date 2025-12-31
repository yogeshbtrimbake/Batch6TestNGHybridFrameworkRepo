package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;
import base.Base;
import pages.Accountlogoutpage;
import pages.Accountpage;
import pages.Homepage;
import pages.Loginpage;

public class LogOut extends Base{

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
	public void LogoutFromMyAccountDropMenu() throws InterruptedException {

		loginpage = homepage.Navigatetologinpage();
		accountpage = loginpage.logintoapplication(prop.getProperty("validemailone"),prop.getProperty("validpassword"));
		Thread.sleep(3000);
		accountpage.clickonmyaccountdropmenu();
		accountlogoutpage = accountpage.selectlogoutoption();
		Assert.assertEquals(driver.getTitle(), "Account Logout");
		accountlogoutpage.clickoncontinuebutton();
		Assert.assertEquals(driver.getTitle(), "Your Store");
	}

	@Test(priority = 2)
	public void LogoutFromRightColumnOptions() {

		loginpage = homepage.Navigatetologinpage();
		accountpage = loginpage.logintoapplication(prop.getProperty("validemailone"),prop.getProperty("validpassword"));
		accountlogoutpage = accountpage.selectrightcolumnlogoutoption();
		Assert.assertEquals(driver.getTitle(), "Account Logout");
		accountlogoutpage.clickoncontinuebutton();
		Assert.assertEquals(driver.getTitle(), "Your Store");

	}
}
