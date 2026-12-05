package pages_test;

import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Utilities.DataProviders;
import pages.HomePage;
import pages.LoginPage;

public class LoginPageTest extends BaseClassOfPageTest  {
	
@Test(dataProvider="loginData", dataProviderClass=DataProviders.class)
public void loginTest(String email, String password,
        String expectedResult) {
	HomePage hp= new HomePage(driver);
	hp.clickmyAccount();
	hp.clickLogin();
		LoginPage lp = new LoginPage(driver);
		logger.info("enter email for login");
	    //lp.setEmail(getRandomAlphabetics());
		//System.out.println("email" +prop.getProperty("myEmail"));
		lp.setEmail(email);
		lp.setPassWord(password);
	    //lp.setEmail(prop.getProperty("myEmail"));
		logger.info("enter password for login");
		//lp.setPassWord(prop.getProperty("myPassword"));
		lp.clickLoginButton();
		
	}

}
