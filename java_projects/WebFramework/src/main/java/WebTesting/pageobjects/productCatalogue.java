package WebTesting.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import WebTesting.AbstractComponent.AbctractComponent;

public class productCatalogue extends AbctractComponent {

	WebDriver d;

	public productCatalogue(WebDriver d) {
		super(d);
		this.d = d;
		PageFactory.initElements(d, this);
	}

	@FindBy(css = ".mb-3")
	List<WebElement> prodList;

	By prodBy = By.cssSelector(".mb-3");
	By tostCont = By.cssSelector("#toast-container");
	By dissAppaer = By.cssSelector(".ng-animating");

	By addToCart = By.xpath(".//button[contains(text(),'Add To Cart')]");

	public List<WebElement> getProdList() {
		elementToVissible(prodBy);
		return prodList;
	}

	public void getProdByName(String prodName) throws InterruptedException {
		for (WebElement list : prodList) {
			String nameList = list.findElement(By.cssSelector("b")).getText();
			if (nameList.contains(prodName)) {

				list.findElement(addToCart).click();
				elementToVissible(tostCont);
				elementToDissAppear(dissAppaer);

			}
		}

	}

}
