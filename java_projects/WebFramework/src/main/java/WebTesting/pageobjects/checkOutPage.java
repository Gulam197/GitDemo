package WebTesting.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import WebTesting.AbstractComponent.AbctractComponent;

public class checkOutPage extends AbctractComponent {
	
	WebDriver d;

	public checkOutPage(WebDriver d) {
		super(d);
		this.d=d;
		PageFactory.initElements(d, this);
	
	}
	
	By CheckOut = By.xpath("//button[contains(text(),'Checkout')]");
	By taResult = By.cssSelector(".ta-results");
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement countrySelect;
	
	@FindBy(css=".ta-item")
	List<WebElement> taItem;
	
	
	public void checkOut()
	{
		WebElement checkoutBtn = elementToBePresent(CheckOut);
//				wait.until(
//        	    ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(text(),'Checkout')]"))
//        	);
        	((JavascriptExecutor) d).executeScript("arguments[0].click();", checkoutBtn);
      	
        	countrySelect.sendKeys("India");
	        	elementToVissible(taResult);
	        
	        	
	        	List<WebElement> counList = taItem;
	        	for (WebElement EleClist : counList) {
	        	    if (EleClist.getText().trim().contains("India")) {
	        	        EleClist.click();
	        	        break;
	        	    }
	        	}
	}

}
