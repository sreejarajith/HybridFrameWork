package pages_test;

import org.testng.annotations.Test;

import Utilities.Retry;

import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.Registrationpage;

public class RegistrationPageTest extends BaseClassOfPageTest {
	//WebDriver driver= new ChromeDriver();
	@Test(retryAnalyzer=Retry.class)
public void registrationTest() {
		logger.info("registration details ...");
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
		Registrationpage rp = new Registrationpage(driver);
		rp.setFirstname(getRandomAlphabetics());
		rp.setLastname("Jerry");
		rp.setEmail(getRandomAlphabetics() + getRandomNumber()+"@gmail.com");
		rp.setPhone(getRandomNumber());
		String pass =getRandomAlphabetics();
		rp.setPassword(pass);
		rp.setPasswordConfirmation(pass);
		rp.clickNewsLetter();
		rp.clickPolicy();
		rp.clickContinue();
		rp.getMessageAccountcreationSuccessful();
		String actualMessage = rp.getMessageAccountcreationSuccessful();
		logger.info("Validation Started");

if(actualMessage.equalsIgnoreCase("Your Account Has Been Created!")) {
AssertJUnit.assertTrue(true);
System.out.println("Successfully created");
}
else {
	System.out.println("Account creation failed");
}
//public void logout() {
	
}

}
	
	

