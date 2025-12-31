package tests;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utils.CommonUtils;
import Utils.MyXLSReader;
import base.Base;
import pages.Homepage;

public class Login extends Base {

	public WebDriver driver;

	@BeforeMethod
	public void setup() {
		driver = openapplicationURLinthebrowser();
		homepage = new Homepage(driver);
		loginpage = homepage.Navigatetologinpage();
	}

	@AfterMethod
	public void teardown() {
		closebrowser(driver);
	}

	@Test(priority = 1, dataProvider = "loginDataProvider")
	public void VerifyLoginWithValidCredentials(HashMap<String, String> hMap) {

		Assert.assertEquals(driver.getTitle(), "Account Login");

		loginpage.enteremailaddress(hMap.get("Username"));
		loginpage.enterpassword(hMap.get("Password"));
		accountpage = loginpage.clickonloginbutton();

		Assert.assertTrue(driver.findElement(By.xpath("//*[@id='column-right']//a[text()='Logout']")).isDisplayed(),
				"Logout link not displayed");

		Assert.assertEquals(driver.getTitle(), "My Account");
	}
	
	@DataProvider(name = "loginDataProvider")
	public Object[][] dataSupplierMethod() {

		myXLSReader = new MyXLSReader("\\src\\test\\resources\\DataSheetQA.xlsx");

		Object[][] data = CommonUtils.getTestData(myXLSReader, "Login", "DataDrivenSheet");
		return data;
	}
	
// ----------------------------------------------------------------------------------------------------------------	

//	@Test(priority = 1)
//	public void VerifyLoginWithValidCredentials() {
	
//	Assert.assertEquals(driver.getTitle(), "Account Login");

//	loginpage.enteremailaddress(prop.getProperty("validemailone"));
//	loginpage.enterpassword(prop.getProperty("validpassword"));
//	loginpage.clickonloginbutton();		
	
//	Assert.assertTrue(driver.findElement(By.xpath("//*[@id='column-right']//a[text()='Logout']")).isDisplayed());
//	Assert.assertEquals(driver.getTitle(), "My Account");

// ----------------------------------------------------------------------------------------------------------------	



	@Test(priority = 2)
	public void VerifyLoginWithInvalidEmailAndValidPassword() {

		loginpage.enteremailaddress(CommonUtils.generateBrandNewEmail());
		loginpage.enterpassword(prop.getProperty("invalidpassword"));
		loginpage.clickonloginbutton();

		Assert.assertEquals(loginpage.getwarningmassage(), "Warning: No match for E-Mail Address and/or Password.");

	}

	@Test(priority = 3)
	public void VerifyLoginWithInvalidEmailAndValidPassward() {

		loginpage.enteremailaddress(CommonUtils.generateBrandNewEmail());
		loginpage.enterpassword(prop.getProperty("validpassword"));
		loginpage.clickonloginbutton();

		Assert.assertEquals(loginpage.getwarningmassage(), "Warning: No match for E-Mail Address and/or Password.");

	}

	@Test(priority = 4)
	public void VerifyLoginWithValidEmailAndInvalidPassward() {

		loginpage.enteremailaddress(prop.getProperty("validemailone"));
		loginpage.enterpassword(prop.getProperty("invalidpassword"));
		loginpage.clickonloginbutton();

		Assert.assertEquals(loginpage.getwarningmassage(), "Warning: No match for E-Mail Address and/or Password.");

	}

	@Test(priority = 5)
	public void VerifyLoginWithoutEnteringAnyCredentials() {
		loginpage.clickonloginbutton();

		Assert.assertEquals(loginpage.getwarningmassage(), "Warning: No match for E-Mail Address and/or Password.");

	}

}
