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

public class StandAloneTest {
	
	public static void main(String [] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		String product = "ZARA COAT 3";
		
		driver.get("https://rahulshettyacademy.com/client/");
		
		driver.findElement(By.xpath("//input[@formcontrolname='userEmail']")).sendKeys("uk12345@gmail.com");
		
		driver.findElement(By.xpath("//input[@formcontrolname='userPassword']")).sendKeys("Hello@630");
		
		driver.findElement(By.xpath("//input[@name='login']")).click();
		
		List<WebElement> elements = driver.findElements(By.xpath("//div[contains(@class,'mb-3')]"));
		
		WebElement ele =elements.stream().filter(products -> products.findElement(By.cssSelector("b")).getText().equals(product)).findFirst().orElse(null);
		ele.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		// Wait until the toast disappears
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		    By.cssSelector("#toast-container .toast")
		));

		// Wait until Angular animation finishes
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		    By.cssSelector(".ng-animating")
		));

		// Locate and wait for the cart button
		By cartButton = By.cssSelector("button[routerlink*='cart']");

		WebElement element = wait.until(
		    ExpectedConditions.elementToBeClickable(cartButton)
		);

		element.click();
		
		List<WebElement> cartItems = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
		
		
		boolean match =cartItems.stream().anyMatch(item->item.getText().equalsIgnoreCase(product));
		Assert.assertTrue(match);
		
		driver.findElement(By.xpath("//button[text()='Checkout']")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("Ind");
		
		List<WebElement> countries = driver.findElements(By.cssSelector("button[class*='ta-item list-group-item']"));
		
		WebElement india =countries.stream().filter(count -> count.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
		
		india.click();
		
		// Wait for the country dropdown to disappear
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		    By.cssSelector(".ta-results")
		));

		By placeOrder = By.xpath("//a[contains(normalize-space(),'Place Order')]");

		WebElement orderButton = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(placeOrder)
		);

		// Scroll to the button
		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].scrollIntoView({block:'center'});",
		    orderButton
		);

		// Wait until clickable
		wait.until(ExpectedConditions.elementToBeClickable(placeOrder));

		// Normal Selenium click
		driver.findElement(placeOrder).click();
		
	}

}
