package udayacademy.SeleniumFrameworkDesign1;

import java.io.IOException;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.testng.Assert;
import org.testng.annotations.Test;


import udayacademy.TestComponents.BaseTest;
import udayacademy.TestComponents.Retry;
import udayacademy.pageClass.Cart;
import udayacademy.pageClass.CheckoutPage;
import udayacademy.pageClass.LandingPage;
import udayacademy.pageClass.ProductCatalogue;

public class ErrorValidation extends BaseTest{
	
	@Test (groups= {"Error"} )
	public void loginError() throws IOException {		
	
		String product = "ZARA COAT 3";	
		landing.loginApplication("uk12345@gmail.com", "Helll@630");
		String error = landing.getErrorMessage();
		Assert.assertEquals("Incorrect email or password.", error);
		
		
      
	}

	
	@Test (groups= {"Error"},retryAnalyzer=Retry.class)
	public void loginError2() throws IOException {		
	
		String product = "ZARA COAT 3";	
		landing.loginApplication("uk12345@gmail.com", "Helll@630");
		String error = landing.getErrorMessage();
		Assert.assertEquals("Incorrect email or password", error);
		
		
      
	}

}
