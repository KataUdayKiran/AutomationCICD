package udayacademy.SeleniumFrameworkDesign1;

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

import udayacademy.pageClass.Cart;
import udayacademy.pageClass.CheckoutPage;
import udayacademy.pageClass.LandingPage;
import udayacademy.pageClass.ProductCatalogue;

public class StandAloneTest1 {
	
	public static void main(String [] args) throws InterruptedException {

//Testing github use webhook to trigger jenkins
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		String product = "ZARA COAT 3";
		
		LandingPage landing = new LandingPage(driver);
		landing.goToWebsite();
		landing.loginApplication("uk12345@gmail.com", "Hello@630");
		
		ProductCatalogue pro = new ProductCatalogue(driver);
		
		List<WebElement> elements = pro.getProducts();
		
		pro.addToCart(product);
		
		pro.goToCart();	

		Cart cart = new Cart(driver);
		boolean match =cart.verifyProductDisplay(product);
		Assert.assertTrue(match);
		
		cart.goToCheckout();
		
		CheckoutPage check = new CheckoutPage(driver);
		
		check.selectCountry("India");
		
        check.placeOrder();
        
        driver.quit();
		
	}

}
