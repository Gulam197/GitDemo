package WebTesting.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import WebTesting.AbstractComponent.AbctractComponent;

public class confirmationPage extends AbctractComponent {
	
	WebDriver d;

	public confirmationPage(WebDriver d) {
		super(d);
		this.d=d;
		PageFactory.initElements(d, this);
	}
	
	By actionSubmit = By.cssSelector(".action__submit");
	@FindBy(css=".hero-primary")
	WebElement hPrimary;
	
	
	public String cnfrmPage(String cnfrms)
	{
		WebElement submitBtn =elementToBePresent(actionSubmit);
//				wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".action__submit")));
    	((JavascriptExecutor) d).executeScript("arguments[0].click();", submitBtn);
    	System.out.println("✅ Order placed successfully");
        return hPrimary.getText();
		     
	}
	

}
