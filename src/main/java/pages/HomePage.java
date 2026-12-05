package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseComponents {
	

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = ("//span[text()='My Account']"))
	WebElement myAccount;
	@FindBy(xpath = ("//a[text()='Register']"))
	WebElement register;
	@FindBy(xpath="//a[normalize-space(.)=Logout]")
	WebElement logout;
	@FindBy(xpath="//a[normalize-space(.)='Login']")
	WebElement login;
	

	/*
	 * @FindBy(xpath=("//a[text()='Login'")) WebElement login;
	 */
	public void clickmyAccount() {
		myAccount.click();
		
		System.out.println("My Account Clicked");
	}

	public void clickRegister() {
		register.click();
		System.out.println("Register Clicked");
	}
	
	public void clicklogout() {
		logout.click();	
	}
	public void clickLogin() {
		login.click();
	}
	
}
