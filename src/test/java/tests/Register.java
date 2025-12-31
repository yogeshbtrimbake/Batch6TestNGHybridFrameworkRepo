package tests;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Utils.CommonUtils;
import base.Base;
import pages.Accountpage;
import pages.Accountsuccesspage;
import pages.Homepage;
import pages.Newsletterpage;
import pages.Registerpage;

public class Register extends Base{

	public WebDriver driver;
	
	@BeforeMethod
	public void setup() throws InterruptedException {
		
		driver = openapplicationURLinthebrowser();		
		homepage = new Homepage(driver);
		registerpage = homepage.Navigatetoregisterpage();
	}

	@AfterMethod
	public void teardown()
	{
		closebrowser(driver);
	}


	@Test(priority = 1)
	public void VerifyRegisterAccountUsingMandatoryFields()

	{
		
	//	registerpage.enterfirstname(prop.getProperty("firstname"));
		registerpage.enterfirstname(myXLSReader.getCellData("DataSheet",2,2));
		registerpage.enterlastname(prop.getProperty("lastname"));
		registerpage.enteremail(CommonUtils.generateBrandNewEmail());
		registerpage.entertelephone(prop.getProperty("telephonenumber"));
		registerpage.enterpassword(prop.getProperty("validpassword"));
		registerpage.enterconfirmpassword(prop.getProperty("validpassword"));
		registerpage.selectprivacypolicy();
		accountsuccesspage = registerpage.clickoncontinuebutton();

		Assert.assertTrue(accountsuccesspage.displaystatusoflogoutoption());

		Assert.assertEquals(driver.getTitle(), "Your Account Has Been Created!");

		accountsuccesspage.clickoncontinuebutton();

		Assert.assertEquals(driver.getTitle(), "My Account");

	}

//		---------------------------------------------------------------------------------------------------------------		
//		driver.findElement(By.id("input-firstname")).sendKeys(prop.getProperty("firstname"));
//		driver.findElement(By.id("input-lastname")).sendKeys(prop.getProperty("lastname"));
//		driver.findElement(By.id("input-email")).sendKeys(generateBrandNewEmail());
//		driver.findElement(By.id("input-telephone")).sendKeys(prop.getProperty("telephonenumber"));
//		driver.findElement(By.id("input-password")).sendKeys(prop.getProperty("validpassword"));
//		driver.findElement(By.id("input-confirm")).sendKeys(prop.getProperty("validpassword"));
//		driver.findElement(By.name("agree")).click();
//		driver.findElement(By.xpath("//input[@value='Continue']")).click();

//		WebElement LogoutOption = driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Logout']"));
//		Assert.assertTrue(LogoutOption.isDisplayed());
//	
//		Assert.assertEquals(driver.getTitle(), "Your Account Has Been Created!");
//	
//		driver.findElement(By.linkText("Continue")).click();
//	
//		Assert.assertEquals(driver.getTitle(), "My Account");
//		

//	---------------------------------------------------------------------------------------------------------------	
//		WebElement LogoutOption = driver.findElement(By.xpath("//aside[@id='column-right']//a[text()='Logout']"));
//		boolean LogoutDisplayStatus = LogoutOption.isDisplayed();
//		if (LogoutDisplayStatus) {
//			System.out.println("User has successfully Login");
//		}
// 	-------------------------------------------------------------------------------------------------------------
//		String PageTitle = driver.getTitle();
//		boolean AccountSuccessPageStatus = PageTitle.equals("Your Account Has Been Created!");
//		if (AccountSuccessPageStatus)
//		{
//			System.out.println("User has Successfully navigated to Account Success page");
//		}
//
//		driver.findElement(By.linkText("Continue")).click();
// 	---------------------------------------------------------------------------------------------------------------
//		String PageTitleTwo = driver.getTitle();
//		boolean AccountPageStatus = PageTitleTwo.equals("My Account");
//		if (AccountSuccessPageStatus) 
//		{
//			System.out.println("User has Successfully navigated to Account page");
//		}
//  --------------------------------------------------------------------------------------------------------------

	@Test(priority = 2)
	public void VerifyRegisteringAnAccountbyProvidingAllTheFields() {

		registerpage.enterfirstname(prop.getProperty("firstname"));
		registerpage.enterlastname(prop.getProperty("lastname"));
		registerpage.enteremail(CommonUtils.generateBrandNewEmail());
		registerpage.entertelephone(prop.getProperty("telephonenumber"));
		registerpage.enterpassword(prop.getProperty("validpassword"));
		registerpage.enterconfirmpassword(prop.getProperty("validpassword"));
		registerpage.selectyesnewsletteroption();
		registerpage.selectprivacypolicy();
		accountsuccesspage = registerpage.clickoncontinuebutton();

		Assert.assertTrue(accountsuccesspage.displaystatusoflogoutoption());

		Assert.assertEquals(driver.getTitle(), "Your Account Has Been Created!");

		accountsuccesspage.clickoncontinuebutton();

		Assert.assertEquals(driver.getTitle(), "My Account");

	}

	@Test(priority = 3)
	public void VerifyRegisteringBySuscribingToNewsletter() {

		registerpage.enterfirstname(prop.getProperty("firstname"));
		registerpage.enterlastname(prop.getProperty("lastname"));
		registerpage.enteremail(CommonUtils.generateBrandNewEmail());
		registerpage.entertelephone(prop.getProperty("telephonenumber"));
		registerpage.enterpassword(prop.getProperty("validpassword"));
		registerpage.enterconfirmpassword(prop.getProperty("validpassword"));
		registerpage.selectyesnewsletteroption();
		registerpage.selectprivacypolicy();
		accountsuccesspage = registerpage.clickoncontinuebutton();

		accountpage = accountsuccesspage.clickoncontinuebutton();

		newsletterpage = accountpage.selectsuscribeorunsuscribetonewsletteroption();

		Assert.assertEquals(driver.getTitle(), "Newsletter Subscription");

		Assert.assertTrue(newsletterpage.isyesnewsletteroptionselected());

	}

	@Test(priority = 4)
	public void VerifyRegisteringByNotSuscribingToNewsletter() {


		registerpage.enterfirstname(prop.getProperty("firstname"));
		registerpage.enterlastname(prop.getProperty("lastname"));
		registerpage.enteremail(CommonUtils.generateBrandNewEmail());
		registerpage.entertelephone(prop.getProperty("telephonenumber"));
		registerpage.enterpassword(prop.getProperty("validpassword"));
		registerpage.enterconfirmpassword(prop.getProperty("validpassword"));
		registerpage.selectnonewsletteroption();
		registerpage.selectprivacypolicy();
		accountsuccesspage = registerpage.clickoncontinuebutton();

		accountpage = accountsuccesspage.clickoncontinuebutton();

		newsletterpage = accountpage.selectsuscribeorunsuscribetonewsletteroption();

		Assert.assertEquals(driver.getTitle(), "Newsletter Subscription");

		Assert.assertTrue(newsletterpage.isnonewsletteroptionselected());

	}

	
}
