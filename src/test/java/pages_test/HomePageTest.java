package pages_test;

import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;

public class HomePageTest extends BaseClassOfPageTest {
	//WebDriver driver;
	
	
	@Test
	public void homePageTest() {
		
		HomePage hp = new HomePage(driver);
		logger.info("myaccount clicked");
			hp.clickmyAccount();
			logger.info("Register clicked");
			hp.clickRegister();
			hp.clicklogout();
			logger.info("Login Button Clicked");
			hp.clickLogin();
		}
	}


