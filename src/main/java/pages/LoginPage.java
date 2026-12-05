package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BaseComponents {
	 public LoginPage(WebDriver driver){
		super(driver);
				
	}
	//Locators
	
	@FindBy(id="input-email")
	WebElement loginEmail;
	@FindBy(id="input-password")
	WebElement loginPassword;
	@FindBy(css="input[value='Login']")
	WebElement loginButton;
	//Functions
	
	public void setEmail(String UserloginEmail) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(loginEmail));
		loginEmail.sendKeys(UserloginEmail);
		
	}
	public void setPassWord(String UserloginPassword) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(loginPassword));
		loginPassword.sendKeys(UserloginPassword);
		
	}
	public void clickLoginButton() {
		loginButton.click();
	}
	

}
