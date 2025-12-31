package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Accountpage {

	WebDriver driver;

	public Accountpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Subscribe / unsubscribe to newsletter")
	WebElement subscribeorunsuscribetonewsletter;

	@FindBy(xpath = "//span[text()='My Account']")
	WebElement myaccountdropmenu;

	@FindBy(linkText = "Logout")
	WebElement menulogoutoption;
	
	@FindBy(xpath = "//*[@id='column-right']//a[text()='Logout']")
	WebElement logoutoption;
	

	public Newsletterpage selectsuscribeorunsuscribetonewsletteroption() {
		subscribeorunsuscribetonewsletter.click();
		return new Newsletterpage(driver);
	}

	public void clickonmyaccountdropmenu() 
	{
		myaccountdropmenu.click();
	}

	public Accountlogoutpage selectlogoutoption()
	{
		menulogoutoption.click();
		return new Accountlogoutpage(driver);
	}
	
	public Accountlogoutpage selectrightcolumnlogoutoption()
	{
		logoutoption.click();
		return new Accountlogoutpage(driver);
	}

}
