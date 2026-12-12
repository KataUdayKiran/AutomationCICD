package udayacademy.pageClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import udayacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
    // old way
	//WebElement username = driver.findElement(By.xpath("//input[@formcontrolname='userEmail']"));
	
	//new way using pageFactory
	@FindBy(xpath="//input[@formcontrolname='userEmail']")
	WebElement username;
	
	@FindBy(xpath="//input[@formcontrolname='userPassword']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='login']")
	WebElement submit;
	
	@FindBy(xpath="//div[contains(@class,'mb-3')]")
	List<WebElement> products;
	
	@FindBy(xpath="//div[@aria-label='Incorrect email or password.']")
	WebElement errorMessage;
	
	public void loginApplication(String name,String pass) {
		username.sendKeys(name);
		password.sendKeys(pass);
		waitUntilTheWebElementIsClickable(submit);
		submit.click();
	}
	
	public void goToWebsite() {
		driver.get("https://rahulshettyacademy.com/client/");
	}

	public String getErrorMessage() {
		waitUntilTheWebElementVisible(errorMessage);
		return errorMessage.getText();
	}
}
