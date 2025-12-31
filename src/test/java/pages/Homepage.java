package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Elementutils;

public class Homepage {

	WebDriver driver;
	Elementutils elementutils;

	public Homepage(WebDriver driver) {
		this.driver = driver;
		elementutils = new Elementutils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='My Account']")
	WebElement myAccountDropMenu;

	@FindBy(linkText = "Register")
	WebElement RegisterOption;

	@FindBy(linkText = "Login")
	WebElement loginOption;

	@FindBy(name = "search")
	WebElement searchboxfield;

	@FindBy(xpath = "//i[@class='fa fa-search']")
	WebElement searchbutton;

	public Registerpage Navigatetoregisterpage() {
		ClickOnMyAccountDropMenu();
		return SelectRegistrationOption();
	}

	public Loginpage Navigatetologinpage() {
		ClickOnMyAccountDropMenu();
		return Selectloginoption();
	}

	public void ClickOnMyAccountDropMenu() {
		elementutils.clickonelement(myAccountDropMenu);
		}

	public Registerpage SelectRegistrationOption() {
		elementutils.clickonelement(RegisterOption);
		return new Registerpage(driver);
	}

	public Loginpage Selectloginoption() {
		elementutils.clickonelement(loginOption);
		return new Loginpage(driver);
	}

	public void enterproductintosearchboxfield(String productText) {
		elementutils.entertextintotheelement(searchboxfield, productText);	
	}

	public Searchpage clickonsearchbutton() {
		elementutils.clickonelement(searchbutton);
		return new Searchpage(driver);
	}

}
