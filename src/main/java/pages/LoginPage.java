package pages;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class LoginPage  {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By emailField = By.name("email");
	
	public void enterEmail(String email) {
		driver.findElement(emailField).sendKeys(email);
		}
	
	By PasswordField = By.name("password");
	
	public void enterPassword(String password) {
		driver.findElement(PasswordField).sendKeys(password);
	}
	
	By loginButton = By.cssSelector("[data-qa='login-button']");
	public void clickLogin() {
		driver.findElement(loginButton).click();
	}
	
	By logoutButton = By.xpath("//a [@href = '/logout']");
	public void clickLogout() {
		driver.findElement(By.linkText("Logout")).click();
	}
	
	By loggedInMessage = By.xpath(" //a[contains(.,'Logged in as')] ");
	
	public boolean isLoggedIn() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    return wait.until(
	        ExpectedConditions.visibilityOfElementLocated(loggedInMessage)
	    ).isDisplayed();
	}
		
	
	
	public String getLoginErroMessage() {
	return	driver.findElement(By.xpath("//p[contains(text(),'Your email or password is incorrect!')]")).getText();
	}
	
    By signupName = By.cssSelector("[data-qa='signup-name']");
     public void enterSignupName (String name) {
    	 driver.findElement(signupName).sendKeys(name);
     }
     By signupEmail = By.cssSelector("[data-qa='signup-email']");
      public void enterSignupEmail (String email) {
    	  driver.findElement(signupEmail).sendKeys(email);
    	  
      }
      By signupButton = By.cssSelector("[data-qa='signup-button']");
       public void clickSignUp() {
    	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    	WebElement button =   wait.until(ExpectedConditions.elementToBeClickable(signupButton));
    	   button.click();
       }
       
       By accountInfoHeading = By.xpath("//b[text()='Enter Account Information']");
        public boolean isAccountInfoHeadingDisplayed() {
        	return driver.findElement(accountInfoHeading).isDisplayed();
        	
        }
       By titleMr = By.id("id_gender1");
        public void selectTitleMr() {
         WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
         wait.until(ExpectedConditions.elementToBeClickable(titleMr)).click();
        }
        By accountPassword = By.id("password");
         public void enterAccountPassword (String password) {
        	 driver.findElement(accountPassword).sendKeys(password);
         }
         By dayDropdown = By.id("days");
          public void selectDay(String day) {
        	  Select daySelect = new Select(driver.findElement(dayDropdown));
        	  daySelect.selectByVisibleText(day);
          }
         By monthDropdown = By.id("months");
          public void selectMonth(String month) {
        	  Select monthSelect = new Select (driver.findElement(monthDropdown));
        	  monthSelect.selectByVisibleText(month);
          }
          By yearDropdown = By.id("years");
           public void selectYear(String year) {
        	   Select yearSelect = new Select(driver.findElement(yearDropdown));
        	   yearSelect.selectByVisibleText(year);
           }
          By newsletterCheckbox = By.id("newsletter");
           public void selectNewsletter() {
        	    driver.findElement(newsletterCheckbox).click();    
           }
           By offersCheckbox = By.id("optin");
            public void selectoffersCheckbox() {
            	driver.findElement(offersCheckbox).click();
            	
            }
            By firstName = By.id("first_name");
             public void enterFirstName (String name) {
            	 driver.findElement(firstName).sendKeys(name);
             }
            
            By lastName = By.id("last_name");
             public void enterLastName (String name) {
            	 driver.findElement(lastName).sendKeys(name);
             }
             By company = By.id("company");
              public void enterCompany(String Companyname) {
            	  driver.findElement(company).sendKeys(Companyname);
              }
            	By address = By.id("address1");
            	 public void enterAddress(String addressText) {
            		 driver.findElement(address).sendKeys(addressText);
            	 }
             By country = By.id("country");
              public void selectCountry (String countryName) {
               Select countrySelect = new Select(driver.findElement(country));
                countrySelect.selectByVisibleText(countryName);
              }

              By state = By.id("state");
               public void enterState (String stateName) {
            	   driver.findElement(state).sendKeys(stateName);
               }
              By city = By.id("city");
               public void enterCity (String cityName) {
            	   driver.findElement(city).sendKeys(cityName);
               }
              By zipcode = By.id("zipcode");
               public void enterZipcode (String zip) {
            	   driver.findElement(zipcode).sendKeys(zip);
               }
              By mobileNumber = By.id("mobile_number");
               public void enterMobile (String mobile) {
            	   driver.findElement(mobileNumber).sendKeys(mobile);
               }
              
              By createAccountButton = By.cssSelector("[data-qa='create-account']");
               public void clickCreateAccountButton() {
            	   driver.findElement(createAccountButton).click();
               }
              	
               By accountCreatedHeading = By.cssSelector("[data-qa='account-created']");
                public boolean isAccountCreated() {
                	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                	return wait.until(ExpectedConditions.visibilityOfElementLocated(accountCreatedHeading)).isDisplayed();
                }
              By clickContinueButton = By.cssSelector("[data-qa='continue-button']");
               public void clickContinue() {
            	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
            	    wait.until(ExpectedConditions.elementToBeClickable(clickContinueButton)).click();
               }
                
               
                
                
}              
               