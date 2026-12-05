package pages_test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.HasCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BaseClassOfPageTest {
	WebDriver driver;
	public Logger logger;
	public Properties prop;

	@Parameters("Browser")
	@BeforeMethod(alwaysRun=true)
	public void setups(String browserName) throws IOException {
		Properties prop= new Properties();
		FileInputStream fins=new FileInputStream("./src//test//resources//data.properties");
		prop.load(fins);
		logger= LogManager.getLogger();
		
		switch(browserName.toLowerCase())
		{
			case "chrome":driver= new ChromeDriver();
			break;
		
	        case "firefox":driver= new FirefoxDriver();
	        break;
	        
	        case "edge":driver= new EdgeDriver();
	        break;
		}
		//driver= new ChromeDriver();
		//driver.get("https://tutorialsninja.com/demo");
		driver.get(prop.getProperty("BaseUrl"));
		BaseClassOfPageTest bc= new BaseClassOfPageTest();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
	}
	
	
	
	
	@Test
	public String getRandomAlphabetics() {
	String randomString=RandomStringUtils.insecure().nextAlphabetic(6);
	return randomString; 
	}
	@Test
	public String getRandomNumber() {
		String randomNumbers = RandomStringUtils.insecure().nextAlphanumeric(10);
		return randomNumbers;
	}
	
		@AfterMethod
		(alwaysRun=true)
	public void tearDown() {
		String windowTitle=driver.getTitle();
		System.out.println("windowTitle:"+windowTitle);
		driver.quit();
		String browserName = ((HasCapabilities) driver)
		        .getCapabilities()
		        .getBrowserName();

		System.out.println("Browser: " + browserName);
	}
	
}
