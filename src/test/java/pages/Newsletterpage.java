package pages;

import java.lang.annotation.ElementType;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utils.Elementutils;

public class Newsletterpage {

	WebDriver driver;
	Elementutils elementutils;


	public Newsletterpage(WebDriver driver) {
		this.driver = driver;
		elementutils = new Elementutils(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='newsletter'][@value='1']")
	WebElement yesnewsletteroption;
	
	@FindBy(xpath = "//input[@name='newsletter'][@value='0']")
	WebElement nonewsletteroption;


	public boolean isyesnewsletteroptionselected() {
		return elementutils.iselementselectedstate(yesnewsletteroption);
	}
	
	public boolean isnonewsletteroptionselected() {
		return elementutils.iselementselectedstate(nonewsletteroption);
	}

}
