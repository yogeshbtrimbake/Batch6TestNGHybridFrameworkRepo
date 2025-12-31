package Experiments;

import java.util.HashMap;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utils.CommonUtils;
import Utils.MyXLSReader;

public class Demo2 {

//	@Test(dataProvider = "dataProviderone")
//	public void loginTest(String username, String password) {
//		System.out.println("User has logged in using" + username + "and" + password);
//	}

	@Test(dataProvider = "dataProviderone")
	public void loginTest(HashMap hmap) {
		System.out.println("User has logged in using" + hmap.get("username") + "and" + hmap.get("password"));
	}

	@DataProvider(name = "dataProviderone")
	public Object[][] suppleTestData() {

		MyXLSReader myXLSReader = new MyXLSReader("\\src\\test\\resources\\DataSheetQA.xlsx");

		Object[][] credentials = CommonUtils.getTestData(myXLSReader, "Login", "DataDrivenSheet");

		// Object[][] credentials = { { "arunmotoori", "abcde" }, { "varundhavan",
		// "12345" }, { "tarunbhaskar", "67890" } };

		return credentials;
	}
}
