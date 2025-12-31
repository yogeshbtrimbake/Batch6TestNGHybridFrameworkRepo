package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Elementutils;

public class Searchpage {

	WebDriver driver;
	Elementutils elementutils;

	public Searchpage(WebDriver driver) {
		this.driver = driver;
		elementutils = new Elementutils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "iMac")
	WebElement existingproductone;

	@FindBy(xpath = "//div[@id='content']/p[2]")
	WebElement noproductmassage;

	public boolean isproductdisplayedinsearchresults() {
		return elementutils.iselementdisplayed(existingproductone);
	}

	public String getmassage() {
		return elementutils.gettextfromelement(noproductmassage);
	}

}
