package pramodextentreports.ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	

public class ExtentReportsDemo {
	
	ExtentReports extent;
	
	@BeforeTest
	public void ConfigExtRep() {
		
		String path = System.getProperty("user.dir") + "\\reports\\Index.html";
		
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Pramod Automation Results");
		reporter.config().setDocumentTitle("Pramod's Execution Results");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		
		extent.setSystemInfo("Tester", "Pramod Pandit");
	
	}
	
	
	
	@Test
	public void Initialize() {
		 
		ExtentTest test = extent.createTest("DemoTest");
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\Styloboy\\Desktop\\Selenium\\Installation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/");
		driver.close();
		
		test.fail("Results do not match");
		extent.flush();
		
	}

}
