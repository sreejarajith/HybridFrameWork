package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Registrationpage extends BaseComponents {
	
	public Registrationpage(WebDriver driver){
		super(driver);
	}
	@FindBy(id="input-firstname")
	WebElement firstName;
	@FindBy(id="input-lastname")
	WebElement lastName;
	@FindBy(css="#input-email")
	WebElement email;
	@FindBy(xpath="//input[@id='input-telephone']")
	WebElement telephone;
	@FindBy(id="input-password")
	WebElement password;
	@FindBy(id="input-confirm")
	WebElement passwordConfirmation;
	@FindBy(xpath="//*[@id='content']/form/fieldset[3]/div/div/label[2]/input")
	WebElement newsLetter;
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement policyCheckbox;
	@FindBy(xpath="//*[@id=\"content\"]/form/div/div/input[2]")
	WebElement continueButton;
	@FindBy(xpath="//div[@id=\"content\"]/h1")
	WebElement accountcreatedMessge;
	
	
	public void setFirstname(String userFName) {
		firstName.sendKeys(userFName);
	}
	public void setLastname(String userLName) {
		lastName.sendKeys(userLName);
	}
	public void setEmail(String userEmail) {
		email.sendKeys(userEmail);
	}
	public void setPhone(String userPhone) {
		telephone.sendKeys(userPhone);
	}
	public void setPassword(String userPassword) {
		password.sendKeys(userPassword);
	}
	public void setPasswordConfirmation(String userConfirmedPassword) {
		passwordConfirmation.sendKeys(userConfirmedPassword);
	}
	public void clickNewsLetter() {
		newsLetter.click();
	}
	public void clickPolicy() {
		policyCheckbox.click();
	}
	public void clickContinue() {
	continueButton.click();
}
	
	public String getMessageAccountcreationSuccessful() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(accountcreatedMessge));
		System.out.println("**confirmation message:"+accountcreatedMessge.getText());
		return accountcreatedMessge.getText();
		
	}
	
		
	}
