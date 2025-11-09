package WebTesting.AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbctractComponent {
	
	WebDriver d;
	
//	d.findElement(By.cssSelector("[routerlink*='cart']")).click();
	@FindBy(css="[routerlink*='cart']")
	WebElement addToKrt;
	
	//button[@routerlink='/dashboard/myorders']
	@FindBy(css="[routerlink*='myorders']")
	WebElement orderPage;
	
	public AbctractComponent(WebDriver d) {
		
		this.d=d;
		PageFactory.initElements(d, this);
	}
	

	public void goToCart()
	{
		addToKrt.click();
	}
	
	public void goToOrderPaget()
	{
		orderPage.click();
	}
	
	
	public WebElement elementToBePresent(By toBePresent)
	{
		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
		return wait.until(ExpectedConditions.presenceOfElementLocated(toBePresent));
	}
	

	public void elementToVissible(By FindBy) 
	{
		
	WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));
	
	}
	
	public void WebElementToVissible(WebElement FindBy) 
	{
		
	WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(FindBy));
	
	}
	
	public void elementToDissAppear(By dissAppaer) throws InterruptedException
	{
		Thread.sleep(1000);
	}
	
	public void elementToInVissible(By inVissib) throws InterruptedException
	{
		
		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(inVissib));
	}

}
