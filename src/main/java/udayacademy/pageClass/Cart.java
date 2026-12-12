package udayacademy.pageClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import udayacademy.AbstractComponents.AbstractComponent;

public class Cart extends AbstractComponent{
	
	WebDriver driver;

	public Cart(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='cartSection']/h3")
	List<WebElement> cartItems;

	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement checkout;

	public List<WebElement> getCartProducts() {		
		return cartItems;
	}

	public boolean verifyProductDisplay(String prodname) {
		boolean match =getCartProducts().stream().anyMatch(item->item.getText().equalsIgnoreCase(prodname));
		return match;

	}
	
	public void goToCheckout() {
		checkout.click();
	}



}
