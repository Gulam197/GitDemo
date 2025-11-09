package WebFramework.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import WebFramework.testComponent.BaseTest;
import WebTesting.pageobjects.cartPage;
import WebTesting.pageobjects.checkOutPage;
import WebTesting.pageobjects.confirmationPage;
import WebTesting.pageobjects.orderPage;
import WebTesting.pageobjects.productCatalogue;

public class StandAlonePageobjectTest extends BaseTest {

	String prodName = "ZARA COAT 3";

	@Test(dataProvider="getData" , groups="dataProviderTest")
	//by using object creation
//	public void StandAloneTest(String email,String password,String prodName) throws IOException, InterruptedException 
	//using HashMap
	public void StandAloneTest(HashMap<String,String>input) throws IOException, InterruptedException
	{

//		LandingPage lp = launchApplication();
//		lp.loginApplication(email, password);//using object creation
		lp.loginApplication(input.get("email"), input.get("password"));//using HashMap

		productCatalogue pcl = new productCatalogue(d);
//		pcl.getProdByName(prodName);//using object creation
		
		pcl.getProdByName(input.get("prodName"));//using hashmap
		pcl.goToCart();

		cartPage cp = new cartPage(d);
		boolean productFound1 = cp.kartlist(input.get("prodName")); // capture the result
		Assert.assertTrue(productFound1, "❌ Product '" + prodName + "' not found in cart!");

		checkOutPage cop = new checkOutPage(d);
		cop.checkOut();

		confirmationPage cfmp = new confirmationPage(d);
		String cnfrmsg = cfmp.cnfrmPage(input.get("prodName"));
		Assert.assertTrue(cnfrmsg.equalsIgnoreCase("Thankyou for the order."));

	}

	// validate the product in order history page

	@Test(dependsOnMethods = { "StandAloneTest" })
	public void ValidateOrderHistory() {
		lp.loginApplication("razababu@gmail.com", "Razababu@123");
		orderPage op = new orderPage(d);
		op.goToOrderPaget();
		boolean prodFound = op.Orderlist(prodName);
		Assert.assertTrue(prodFound, prodName);

	}

//	@DataProvider
//	public Object[][] getData() {
//				
//		// by using HashMap
//		HashMap<String,String> map=new HashMap<>();
//				
//		map.put("email", "razababu@gmail.com");
//		map.put("password", "Razababu@123");
//		map.put("prodName","ZARA COAT 3");
//				
//		HashMap<String,String> map1=new HashMap<>();
//		map1.put("email", "sonatawatch@gmail.com");
//		map1.put("password", "Sonata@123");
//		map1.put("prodName","ADIDAS ORIGINAL");
//		
//		HashMap<String,String> map2=new HashMap<>();
//		map2.put("email", "razababu@gmail.com");
//		map2.put("password", "Razababu@123");
//		map2.put("prodName","IPHONE 13 PRO");
//		
//		return new Object[][] {{map},{map1},{map2}};
//	}
	

//	@DataProvider
//	public Object[][] getData() {
//		
//        // by creating object
//		return new Object[][] { { "razababu@gmail.com", "Razababu@123", "ZARA COAT 3" },
//				{ "sonatawatch@gmail.com", "Sonata@123", "ADIDAS ORIGINAL" } };
//			
//		
//	}

	
	@DataProvider
	public Object[][] getData() throws IOException {
		
        // by using JsonFile
		List<HashMap<String, String>> data= GetJsonDataToMap(System.getProperty("user.dir")+
				"\\src\\test\\java\\WebFramework\\data\\DataProvider.json");//json->file path
		
		return new Object[][] {{data.get(0)},{data.get(1)}};
		
	}
	
	


}
