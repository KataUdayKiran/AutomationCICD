package udayacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	
	WebDriver driver;
	WebDriverWait wait;
	
	By cartButton = By.cssSelector("button[routerlink*='cart']");
	
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	
	
	public void waitUntilTheElementVisible(By find) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(find));
		
	}
	
	public void waitUntilTheWebElementVisible(WebElement find) {
		wait.until(ExpectedConditions.visibilityOf(find));
		
	}
	
	public void waitUntilTheElementInVisible(By find) {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(find));
		
	}
	
	public void waitUntilTheElementIsClickable(By find) {
		wait.until(ExpectedConditions.elementToBeClickable(find));
		
	}
	
	public void waitUntilTheWebElementIsClickable(WebElement find) {
		wait.until(ExpectedConditions.elementToBeClickable(find));
		
	}
	
	public void goToCart() {
		// Locate and wait for the cart button	and click
		waitUntilTheElementIsClickable(cartButton);
        WebElement element = driver.findElement(cartButton);
		element.click();
	}

}
