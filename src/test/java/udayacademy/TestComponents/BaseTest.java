package udayacademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import udayacademy.pageClass.LandingPage;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage landing;
	
	
	public  WebDriver intializeDriver() throws IOException {
		
		Properties prop = new Properties();
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\udayacademy\\resources\\GlobalData.properties");
		prop.load(file);
		
		String browser =System.getProperty("browser")!=null?System.getProperty("browser").toLowerCase(): prop.getProperty("browser").toLowerCase();
		
		if (browser.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			if (browser.contains("headless")) {
			options.addArguments("headless");
			}
		    driver = new ChromeDriver(options);
		    driver.manage().window().setSize(new Dimension(1440,900)); //full screen in headless useful for headless execution
		    
		}
		else if (browser.contains("edge")) {
		    driver = new EdgeDriver();
		}
		else if (browser.contains("firefox")) {
		    driver = new FirefoxDriver();
		}
		else if (browser.contains("safari")) {
		    driver = new SafariDriver();
		}
		else {
		    throw new IllegalArgumentException("Invalid browser: " + browser);
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	
	@BeforeMethod(alwaysRun=true)
	public WebDriver goToLandingPage() throws IOException {
		intializeDriver();
		landing = new LandingPage(driver);
		landing.goToWebsite();
		return driver;
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		driver.quit();
	}
	
	 public List<HashMap<String, String>> getJsonDataToMap(String Filepath)
	            throws IOException {

	        // Read JSON file into String
	        String jsonContent = FileUtils.readFileToString(
	            new File(Filepath),
	            StandardCharsets.UTF_8
	        );

	        // Convert JSON String into List of HashMaps
	        ObjectMapper mapper = new ObjectMapper();

	        List<HashMap<String, String>> data = mapper.readValue(
	            jsonContent,
	            new TypeReference<List<HashMap<String, String>>>() {}
	        );

	        return data;
	    }
	 
		public String getScreenShotAs(String testcasename, WebDriver driver) throws IOException {
			
			TakesScreenshot ts =(TakesScreenshot) driver;
			File source =ts.getScreenshotAs(OutputType.FILE);
			File destination = new File(System.getProperty("user.dir")+"\\reports"+testcasename+".png");
			FileUtils.copyFile(source, destination);
			return System.getProperty("user.dir")+"\\reports"+testcasename+".png";
		}


}
