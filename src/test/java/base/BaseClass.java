package base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	public WebDriver driver;
	
	@BeforeMethod
	 public void setup() {
		driver = new ChromeDriver();
		driver.get(("https://automationexercise.com/login"));
		driver.manage().window().maximize();
	
	}
   @AfterMethod
   
    public void tearDown() {
	   if (driver != null) {
		   driver.quit();
	   }
   }


}
