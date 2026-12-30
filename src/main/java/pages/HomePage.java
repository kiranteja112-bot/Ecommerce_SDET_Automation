package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
	}
      By logo = By.xpath ("//img[@alt='Website for automation practice']");

  public boolean isLogoDisplayed() {
	  WebElement logoElement = driver.findElement(logo);
	  return logoElement.isDisplayed();
  }}