package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Elementutils;

public class Accountlogoutpage {

	WebDriver driver;
	Elementutils elementutils;

	public Accountlogoutpage(WebDriver driver) {
		this.driver = driver;
		elementutils = new Elementutils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Continue")
	WebElement continuebutton;

	public void clickoncontinuebutton() {
		elementutils.clickonelement(continuebutton);
	}

}
