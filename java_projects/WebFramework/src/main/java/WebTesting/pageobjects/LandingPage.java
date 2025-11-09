package WebTesting.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import WebTesting.AbstractComponent.AbctractComponent;

public class LandingPage extends AbctractComponent {
	
	WebDriver d;

	public LandingPage(WebDriver d)
	{
		super(d);
		this.d=d;
		PageFactory.initElements(d, this);
	}
	
//	d.findElement(By.id("userEmail")).sendKeys("razababu@gmail.com");
	
	@FindBy(id="userEmail")
	WebElement gmail;
	
	@FindBy(id="userPassword")
	WebElement password;
	
	@FindBy(id="login")
	WebElement loginTo;
	
//	.ng-tns-c4-15.ng-star-inserted.ng-trigger.ng-trigger-flyInOut.ngx-toastr.toast-error
	
	@FindBy(css="[class*='flyInOut']")
	WebElement invaldPsswd;
	
	
	public void loginApplication(String email,String passwrd)
	{
		gmail.sendKeys(email);
		password.sendKeys(passwrd);
		loginTo.click();
	}
	
	public String getErrorMsg()
	{
		WebElementToVissible(invaldPsswd);
		return invaldPsswd.getText();
	}
	
	public void goTo()
	{
		d.get("https://rahulshettyacademy.com/client");
	}
	

}
