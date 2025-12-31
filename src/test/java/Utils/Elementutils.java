package Utils;

import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Elementutils {

	WebDriver driver;

	public Elementutils(WebDriver driver) {
		this.driver = driver;
	}

	public String gettextfromelement(WebElement element) {
		String text = "";
		if (iselementdisplayed(element)) {
			text = element.getText();
		}
		return text;
	}

	public boolean iselementselectedstate(WebElement element) {
		boolean b = false;
		if (iselementdisplayed(element)) {
			b = element.isSelected();
		}
		return b;
	}

	public void clickonelement(WebElement element) {
		if (iselementdisplayed(element) && iselementenablestate(element)) {
			element.click();
		}
	}

	public boolean iselementdisplayed(WebElement element) {
		boolean b = false;

		try {
			b = element.isDisplayed();
		} catch (NoSuchElementException e) {
			b = false;
		}

		return b;

	}

	public boolean iselementenablestate(WebElement element) {
		boolean b = false;

		if (iselementdisplayed(element)) {
			b = element.isEnabled();
		}
		return b;

	}

	public void entertextintotheelement(WebElement element, String text) {
		if (iselementdisplayed(element) && iselementenablestate(element)) {
			element.clear();
			element.sendKeys(text);
		}
		
		
		
		

	}

}
