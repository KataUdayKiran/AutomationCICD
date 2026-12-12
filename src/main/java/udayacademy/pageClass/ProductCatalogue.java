package udayacademy.pageClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import udayacademy.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[contains(@class,'mb-3')]")
	List<WebElement> products;

	By productsBy = By.cssSelector(".mb-3");

	By addToCartbutton = By.cssSelector(".card-body button:last-of-type");

	By toast = By.cssSelector("#toast-container .toast");
	By animation = By.cssSelector(".ng-animating");

	public List<WebElement> getProducts() {
		waitUntilTheElementVisible(productsBy);
		return products;
	}

	public WebElement getProductByName(String prodname) {
		WebElement prod = getProducts().stream()
				.filter(products -> products.findElement(By.cssSelector("b")).getText().equals(prodname)).findFirst()
				.orElse(null);
		return prod;

	}

	public void addToCart(String prodname) {
		WebElement prod = getProductByName(prodname);
		prod.findElement(addToCartbutton).click();

		// Wait until the toast disappears
		waitUntilTheElementInVisible(toast);

		// Wait until Angular animation finishes
		waitUntilTheElementInVisible(animation);
	}

}
