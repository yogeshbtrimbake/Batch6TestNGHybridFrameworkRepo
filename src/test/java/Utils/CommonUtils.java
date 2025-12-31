package Utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ExtentSparkReporterConfig;

public class CommonUtils {

	ExtentReporter extentreport;
	ExtentSparkReporter sparkreporter;

	public static Properties loadPropertiesFile() {
		Properties prop = new Properties();
		File propFile = new File(System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties");
		FileInputStream fis;
		try {
			fis = new FileInputStream(propFile);
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

	public static String generateBrandNewEmail() {
		return "arunmotoori" + System.currentTimeMillis() + "@gmail.com";
	}

	public static ExtentReports getextentreport() {
		ExtentReports extentreports = new ExtentReports();

		ExtentSparkReporter sparkreporter = new ExtentSparkReporter(
				System.getProperty("user.dir") + "\\Reports\\extentReport.html");
		ExtentSparkReporterConfig sparkreportConfig = sparkreporter.config();
		sparkreportConfig.setDocumentTitle("TutorialsNinja Report");
		sparkreportConfig.setReportName("TN Test Results");

		extentreports.attachReporter(sparkreporter);
		extentreports.setSystemInfo("Username", "Arun Motoori");
		extentreports.setSystemInfo("Selenium", "4.38.0");
		extentreports.setSystemInfo("Operating System", "Windows 11");

		return extentreports;
	}

	public static String takeScreenshot(WebDriver driver, String testName) {

		File screenshotsDir = new File(System.getProperty("user.dir") + "/Screenshots");

		if (!screenshotsDir.exists()) {
			screenshotsDir.mkdirs();
		}

		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);

		String destination = screenshotsDir.getAbsolutePath() + "/" + testName + ".png";

		try {
			FileHandler.copy(src, new File(destination));
		} catch (IOException e) {
			e.printStackTrace();
		}
		return destination;
	}

	public static Object[][] getTestData(MyXLSReader xls_received, String testName, String sheetName) {

		MyXLSReader xls = xls_received;

		String testCaseName = testName;

		String testDataSheet = sheetName;

		int testStartRowNumber = 1;

		while (!(xls.getCellData(testDataSheet, 1, testStartRowNumber).equals(testCaseName))) {

			testStartRowNumber++;

		}

		int columnStartRowNumber = testStartRowNumber + 1;
		int dataStartRowNumber = testStartRowNumber + 2;

		int rows = 0;
		while (!(xls.getCellData(testDataSheet, 1, dataStartRowNumber + rows).equals(""))) {

			rows++;

		}

		// Total number of columns in the required test
		int columns = 1;

		while (!(xls.getCellData(testDataSheet, columns, columnStartRowNumber).equals(""))) {

			columns++;

		}

		Object[][] obj = new Object[rows][1];

		HashMap<String, String> map = null;

		// Reading the data in the test
		for (int i = 0, row = dataStartRowNumber; row < dataStartRowNumber + rows; row++, i++) {

			map = new HashMap<String, String>();

			for (@SuppressWarnings("unused")
			int j = 0, column = 1; column < columns; column++, j++) {

				String key = xls.getCellData(testDataSheet, column, columnStartRowNumber);

				String value = xls.getCellData(testDataSheet, column, row);

				map.put(key, value);
			}

			obj[i][0] = map;
		}
		return obj;
	}
}
