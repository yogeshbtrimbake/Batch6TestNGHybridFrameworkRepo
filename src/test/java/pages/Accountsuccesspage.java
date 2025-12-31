package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Elementutils;

public class Accountsuccesspage {

	WebDriver driver;
	Elementutils elementutils;

	public Accountsuccesspage(WebDriver driver) {
		this.driver = driver;
		elementutils = new Elementutils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//aside[@id='column-right']//a[text()='Logout']")
	WebElement logoutoption;

	@FindBy(linkText = "Continue")
	WebElement continuebutton;

	public boolean displaystatusoflogoutoption() {
		return elementutils.iselementdisplayed(logoutoption);
	}

	public Accountpage clickoncontinuebutton() {
		elementutils.clickonelement(continuebutton);
		return new Accountpage(driver);
	}
}
