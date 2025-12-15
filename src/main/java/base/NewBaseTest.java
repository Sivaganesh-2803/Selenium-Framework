package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import utils.CommonMethods;
import utils.PropertiesReader;

public class NewBaseTest {
	protected WebDriver driver;
	protected String browser, URL;

	@BeforeClass
	public void setUp() {
		browser = PropertiesReader.getProperty("browser");
		URL = PropertiesReader.getProperty("url");
		 if(URL == null || URL.isEmpty()) {
	            throw new RuntimeException("URL not specified in config.properties");
	        }
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		 default:
             throw new RuntimeException("Browser not supported: " + browser);
		}
		CommonMethods.setDriver(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(URL);
	}

	//@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
