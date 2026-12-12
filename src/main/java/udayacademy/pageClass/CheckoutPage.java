package udayacademy.pageClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import udayacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	WebElement countryDropdown;
	
	@FindBy(css = "button[class*='ta-item list-group-item']")
	List<WebElement> countries;

	@FindBy(xpath = "//button[text()='Checkout']")
	WebElement checkout;
	
	By countryDropdownvalues = By.cssSelector(".ta-results");
	
	By placeOrder = By.xpath("//a[contains(normalize-space(),'Place Order')]");	
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement Orders;
	
	@FindBy(xpath="//h1[contains(text(),'Thankyou for the order. ')]")
	WebElement confirmationMessage;
	

	public List<WebElement> getCountriesListFromDropdown() {		
		return countries;
	}
	
	public void selectCountry(String Country) {
		countryDropdown.sendKeys(Country);		
		List<WebElement> countries = getCountriesListFromDropdown();		
		WebElement india =countries.stream().filter(count -> count.getText().equalsIgnoreCase(Country)).findFirst().orElse(null);		
		india.click();		
		// Wait for the country dropdown to disappear
		waitUntilTheElementInVisible(countryDropdownvalues);
	}
	
	public void placeOrder() {		

		WebElement orderButton = driver.findElement(placeOrder);
		waitUntilTheElementVisible(placeOrder);		

		// Scroll to the button
		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].scrollIntoView({block:'center'});",
		    orderButton
		);

		// Wait until clickable
		waitUntilTheElementIsClickable(placeOrder);

		// Normal Selenium click
		orderButton.click();
	}
	
	public void clickOnOrders() {
		Orders.click();
	}
	
	public String getConfirmationMessage() {
		return confirmationMessage.getText();
	}

}
