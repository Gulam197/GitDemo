package WebFramework.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
    	WebDriver d = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(d, Duration.ofSeconds(5));
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		d.manage().window().maximize();
		d.get("https://rahulshettyacademy.com/client");
		
		d.findElement(By.id("userEmail")).sendKeys("razababu@gmail.com");
		d.findElement(By.id("userPassword")).sendKeys("Razababu@123");
		d.findElement(By.id("login")).click();

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
	    List<WebElement> prodList = d.findElements(By.cssSelector(".mb-3"));
        String userInp="IPHONE 13 PRO";
		// Iterate through each product block
        
		for (WebElement list : prodList) {
		String nameList = list.findElement(By.cssSelector("b")).getText();
			if (nameList.contains(userInp)) {
				
				list.findElement(By.xpath(".//button[contains(text(),'Add To Cart')]")).click();

				wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
				wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
				
			}
		}
		
		// Navigate to cart after adding product
		d.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement> cartList = d.findElements(By.cssSelector(".cartSection h3"));
		for(WebElement cl:cartList) {
			String cl1 = cl.getText();
			if(cl1.equalsIgnoreCase(userInp)) {
				System.out.println("item matched in cartSection");
			}
			else
				System.out.println("item not matched in cartSection");
		//	Assert.assertEquals(cl1, "userInp");			

		}    
		 //Proceed to checkout
		
        WebElement checkoutBtn = wait.until(
        	    ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(text(),'Checkout')]"))
        	);
        	((JavascriptExecutor) d).executeScript("arguments[0].click();", checkoutBtn);
      	
	        	d.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");
	       
	        	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results")));
	        	List<WebElement> counList = d.findElements(By.cssSelector(".ta-item"));
	        	for (WebElement EleClist : counList) {
	        	    if (EleClist.getText().trim().contains("India")) {
	        	        EleClist.click();
	        	        break;
	        	    }
	        	}

	        	
	        	WebElement submitBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".action__submit")));
	        	((JavascriptExecutor) d).executeScript("arguments[0].click();", submitBtn);
	        	System.out.println("✅ Order placed successfully");
                String cnfrmsg = d.findElement(By.cssSelector(".hero-primary")).getText();
                Assert.assertTrue(cnfrmsg.equalsIgnoreCase("Thankyou for the order."));
                d.quit();
		
		
		// validate the product in order page
		//tr td:nth-child(3)
		d.findElement(By.cssSelector("[routerlink*='myorders']")).click();
		List<WebElement> orderList = d.findElements(By.cssSelector("tr td:nth-child(3)"));
		for(WebElement olist:orderList)
		{
			String namelist = olist.getText();
			System.out.println(namelist);
		}
		
		
		
	}
}
