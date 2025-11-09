package WebTesting.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import WebTesting.AbstractComponent.AbctractComponent;

public class orderPage extends AbctractComponent{
	
	WebDriver d;
	public orderPage(WebDriver d)
	
	{
		super(d);
		this.d=d;
		PageFactory.initElements(d, this);
	}
	
//	tr td:nth-child(3)
	
	@FindBy(css="tr td:nth-child(3)")
	List<WebElement> OrderList;
	
	public boolean Orderlist(String prodName)
	{
		List<WebElement> oderList = OrderList;		
		for(WebElement cl:oderList) {
			String cl1 = cl.getText();
			if(cl1.equalsIgnoreCase(prodName)) {
				System.out.println("item matched in orderList");
				
				return true;
				
			}
			else
				System.out.println("item not matched in OrderList");
					
		}
		return false;

	}

}
