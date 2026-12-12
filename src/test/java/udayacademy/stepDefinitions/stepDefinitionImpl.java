package udayacademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import udayacademy.TestComponents.BaseTest;
import udayacademy.pageClass.Cart;
import udayacademy.pageClass.CheckoutPage;
import udayacademy.pageClass.LandingPage;
import udayacademy.pageClass.ProductCatalogue;

public class stepDefinitionImpl extends BaseTest {
	
	WebDriver driver;
	ProductCatalogue pro;
	CheckoutPage check;
	
	@Given("I Landed on Ecommerce Page")
	public void I_Landed_on_Ecommerce_Page() throws IOException {
		driver =goToLandingPage();
		 pro = new ProductCatalogue(driver);
	        check = new CheckoutPage(driver);
	}

	@Given("^Login with username (.+) and password (.+)$")
	public void login_username_and_password(String username,String password) {
        landing.loginApplication(username,password);	
		
	}
	
	@When("^I add product (.+) to cart$")
	public void add_product_tocart(String productName) {		
        List<WebElement> elements = pro.getProducts();		
		pro.addToCart(productName);
	}
	
	@When("^Checkout product (.+) and submit order$")
	public void checkout_and_submitorder(String productName) {
		pro.goToCart();	
		Cart cart = new Cart(driver);
		boolean match =cart.verifyProductDisplay(productName);
		Assert.assertTrue(match);		
		cart.goToCheckout();				
		check.selectCountry("India");		
        check.placeOrder();
	}
	
	@Then("{string} message is displayed on Confirmation page")
	public void message_is_displayed(String message) {
		Assert.assertEquals(check.getConfirmationMessage(), message);
		driver.close();
	}
	
	@Then("{string} message is displayed")
	public void something_message_is_displayed(String message) {
		Assert.assertEquals("Incorrect email or password.", message);
		driver.close();
	}
}
