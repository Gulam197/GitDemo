package WebTesting.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import WebTesting.AbstractComponent.AbctractComponent;

public class cartPage extends AbctractComponent {
	
	WebDriver d;

	public cartPage(WebDriver d) {
		super(d);
		this.d=d;
		PageFactory.initElements(d, this);
			
	}
	

	@FindBy(css=".cartSection h3")
	List<WebElement> cartSection;
	
	
	public boolean kartlist(String prodName)
	{
		List<WebElement> cartList = cartSection;		
		for(WebElement cl:cartList) {
			String cl1 = cl.getText();
			if(cl1.equalsIgnoreCase(prodName)) {
				System.out.println("item matched in cartSection");
				return true;
			}
			else
				System.out.println("item not matched in cartSection");
					
		}
		return false;

	}

	
}
