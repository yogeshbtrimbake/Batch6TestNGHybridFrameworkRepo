package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Elementutils;

public class Loginpage {

	
	WebDriver driver;
	Elementutils elementutils;

	
	public Loginpage(WebDriver driver)
	{
		this.driver = driver;
		elementutils = new Elementutils(driver);
		PageFactory.initElements(driver,this);
	}

	@FindBy(id = "input-email")
	WebElement emailaddressfield;

	@FindBy(id = "input-password")
	WebElement passwordfield;

	@FindBy(xpath = "//input[@value='Login']")
	WebElement loginbutton;
	
	@FindBy(xpath = "//div[contains(@class,'alert alert-danger alert-dismissible')]")
	WebElement warningmassage;
	
	
	public Accountpage logintoapplication(String emailaddressText , String passwordText ) {
		enteremailaddress(emailaddressText);
		enterpassword(passwordText);
		return clickonloginbutton();
	}
	

	public void enteremailaddress(String emailaddressText) {
		elementutils.entertextintotheelement(emailaddressfield, emailaddressText);	
	}
	
	public void enterpassword(String passwordText) {
		elementutils.entertextintotheelement(passwordfield, passwordText);	
	}

	public Accountpage clickonloginbutton() {
		elementutils.clickonelement(loginbutton);
		return new Accountpage(driver);
	}
	
	public String getwarningmassage() {
	return elementutils.gettextfromelement(warningmassage);
	}
	
}
