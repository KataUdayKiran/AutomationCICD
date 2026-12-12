package udayacademy.SeleniumFrameworkDesign1;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import udayacademy.TestComponents.BaseTest;
import udayacademy.pageClass.Cart;
import udayacademy.pageClass.CheckoutPage;
import udayacademy.pageClass.OrdersPage;
import udayacademy.pageClass.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{
	String product = "ZARA COAT 3";	
	@Test (dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException {		
	
		
		landing.loginApplication(input.get("email"),input.get("password"));
		
		ProductCatalogue pro = new ProductCatalogue(driver);
		
		List<WebElement> elements = pro.getProducts();
		
		pro.addToCart(input.get("product"));
		
		pro.goToCart();	

		Cart cart = new Cart(driver);
		boolean match =cart.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		
		cart.goToCheckout();
		
		CheckoutPage check = new CheckoutPage(driver);
		
		check.selectCountry("India");
		
        check.placeOrder();
        
        Assert.assertEquals(check.getConfirmationMessage(), "THANKYOU FOR THE ORDER.");
      
	}
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() {
		landing.loginApplication("uk12345@gmail.com", "Hello@630");
		CheckoutPage check = new CheckoutPage(driver);
		check.clickOnOrders();
		OrdersPage order = new OrdersPage(driver);
		boolean match =order.verifyProductDisplayedByName(product);
		Assert.assertTrue(match);
	}
	
	@DataProvider
	public Object[][] getData() throws IOException{
//		HashMap<String,String> map = new HashMap<>();
//		map.put("email", "uk12345@gmail.com");
//		map.put("password", "Hello@630");
//		map.put("product","ZARA COAT 3" );
//		
//		HashMap<String,String> map1 = new HashMap<>();
//		map1.put("email", "uk12345@gmail.com");
//		map1.put("password", "Hello@630");
//		map1.put("product","ADIDAS ORIGINAL" );
		List<HashMap<String, String>> data =getJsonDataToMap(System.getProperty("user.dir")+ "\\src\\test\\java\\udayacademy\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)}, {data.get(1)}};
//		return new Object[][] {{map}, {map1}};
		//return new Object[][] {{"uk12345@gmail.com", "Hello@630","ZARA COAT 3"}, {"uk12345@gmail.com", "Hello@630","ZARA COAT 3"}};
	}
	
	

	

}
