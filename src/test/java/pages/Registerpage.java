package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Elementutils;

public class Registerpage {

	WebDriver driver;
	Elementutils elementutils;

	
	public Registerpage(WebDriver driver)
	{
		this.driver = driver;
		elementutils = new Elementutils(driver);
		PageFactory.initElements(driver,this);
	}

	@FindBy(id = "input-firstname")
	WebElement firstnamefield;

	@FindBy(id = "input-lastname")
	WebElement lastnamefield;

	@FindBy(id = "input-email")
	WebElement emailfield;

	@FindBy(id = "input-telephone")
	WebElement telephonefield;

	@FindBy(id = "input-password")
	WebElement passwordfield;

	@FindBy(id = "input-confirm")
	WebElement passwordconfirmfield;

	@FindBy(name = "agree")
	WebElement privacypolicyfield;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continuebutton;

	@FindBy(xpath = "//input[@name='newsletter'][@value='1']")
	WebElement yesnewsletteroption;
	
	@FindBy(xpath = "//input[@name='newsletter'][@value='0']")
	WebElement nonewsletteroption;
	


	public void enterfirstname(String firstnametext) {
		elementutils.entertextintotheelement(firstnamefield, firstnametext);
	}

	public void enterlastname(String lastnametext) {
		elementutils.entertextintotheelement(lastnamefield, lastnametext);
	}

	public void enteremail(String emailtext) {
		elementutils.entertextintotheelement(emailfield, emailtext);
	}

	public void entertelephone(String telephonetext) {
		elementutils.entertextintotheelement(telephonefield, telephonetext);
	}

	public void enterpassword(String passwordtext) {
		elementutils.entertextintotheelement(passwordfield, passwordtext);
	}

	public void enterconfirmpassword(String passwordtext) {
		elementutils.entertextintotheelement(passwordconfirmfield, passwordtext);
	}

	public void selectprivacypolicy() {
		elementutils.clickonelement(privacypolicyfield);
	}

	public Accountsuccesspage clickoncontinuebutton() {
		elementutils.clickonelement(continuebutton);
		return new Accountsuccesspage(driver);
	}

	public void selectyesnewsletteroption() {
		elementutils.clickonelement(yesnewsletteroption);
	}
	
	public void selectnonewsletteroption() {
		elementutils.clickonelement(nonewsletteroption);
	}

}
