package WebFramework.tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;

import WebFramework.testComponent.BaseTest;
import WebFramework.testComponent.Retry;
import WebTesting.pageobjects.LandingPage;
import WebTesting.pageobjects.cartPage;
import WebTesting.pageobjects.productCatalogue;

public class ErrorValidationTest extends BaseTest  {
	
	
    @Test(retryAnalyzer=Retry.class,groups= {"ErrorHandling"})
	public void StandAloneTest() throws IOException, InterruptedException {
	
		
		LandingPage lp = launchApplication();
		lp.loginApplication("razababu@gmail.com", "Razababu@193");//give wrong credential
		String errormsg = lp.getErrorMsg();
		Assert.assertEquals("Incorrect email or password.", errormsg);//Incorrect email or password.
		
	
	}
    
    @Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
	
		String prodName ="ZARA COAT 3";//try to give wrong credential
		
//		LandingPage lp = launchApplication();
		lp.loginApplication("razababu@gmail.com", "Razababu@123");

		productCatalogue pcl = new productCatalogue(d);		
		pcl.getProdByName(prodName);
		pcl.goToCart();
				
		cartPage cp = new cartPage(d);
		boolean productFound1 = cp.kartlist(prodName); // capture the result
		Assert.assertTrue(productFound1, "❌ Product '" + prodName + "' not found in cart!");
		
//		checkOutPage cop = new checkOutPage(d);
//		cop.checkOut();
//		
//		confirmationPage cfmp = new confirmationPage(d);
//		String cnfrmsg = cfmp.cnfrmPage(prodName);
//		 Assert.assertTrue(cnfrmsg.equalsIgnoreCase("Thankyou for the order."));
//		        
	}
    
    
}

