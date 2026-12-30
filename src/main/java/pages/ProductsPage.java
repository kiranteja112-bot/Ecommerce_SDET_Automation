package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
	WebDriver driver;
	
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By productsLink =By.xpath("//a[@href='/products']");
	 public void clickProducts() {
		 driver.findElement(productsLink).click();
	 }
	
	By allProductsHeading = By.xpath("//h2[text()='All Products']");
	 public boolean isAllProductsDisplayed() {
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	 return wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsHeading)).isDisplayed();
	 }
	
	By productList = By.cssSelector(".single-products");
	 public int getProductCount() {
		return driver.findElements(productList).size();
	 }
	
	By searchProductField = By.id("search_product");
	 public void enterProductName (String productName) {
	  driver.findElement(searchProductField).sendKeys(productName);
	 
	 }
	 By searchButton = By.id("submit_search");
	  public void clickSearch() {
		  driver.findElement(searchButton).click();
	  }
	
	  By searchedProducts = By.xpath("//h2[text()='Searched Products']");
	   public boolean isProductDisplayed() {
		   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		   return wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProducts)).isDisplayed();
	   }
	 By searchedProductName = By.xpath("//p[text()='Blue Top']");
	  public boolean isSearchedProductDisplayed() {
		  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		  return wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProductName)).isDisplayed();
	  }
     By viewProductLink = By.cssSelector("a[href='/product_details/1']");
      public  void clickProductLink() {
    	  driver.findElement(viewProductLink).click();
      }
	  
	  By VerifyProductsDetailsName = By.xpath("//div[@class='product-information']/h2");
	   public boolean isProductsDisplayed() {
		   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		   return wait.until(ExpectedConditions.visibilityOfElementLocated(VerifyProductsDetailsName)).isDisplayed();
	   }
	  
	   By addToCartButton =  By.cssSelector("button.btn.btn-default.cart");
	   public void clickAddToCart() {
		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		   
		    wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartButton));

		    wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
		   
	   }
	   By viewCartLink = By.xpath("//div[@id='cartModal']//a[@href='/view_cart']");

	   public void clickViewCart() {

	       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	       wait.until(ExpectedConditions.visibilityOfElementLocated(viewCartLink));

	       wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
	   }
	   
	   By viewCartProduct = By.xpath("//tr[@id='product-1']//td[@class='cart_description']//a");
	    public boolean isCartProductDisplayed() {
	    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    	return wait.until(ExpectedConditions.visibilityOfElementLocated(viewCartProduct)).isDisplayed();
	    }
	   
	   By cartProductQuantity = By.xpath("//tr[@id='product-1']//td[@class='cart_quantity']//button");	
	    public int getProductQuantity(){
	    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    	String quantity = wait.until(ExpectedConditions.visibilityOfElementLocated(cartProductQuantity)).getText();
	    	return Integer.parseInt(quantity);
	    	
	    }
	   
	    By cartProductPrice = By.xpath("//tr[@id='product-1']//td[@class='cart_price']//p");
	     public int getCartProductPrice() {
	    	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    	String price = wait.until(ExpectedConditions.visibilityOfElementLocated(cartProductPrice)).getText();
	    return Integer.parseInt(price.replace("Rs.","").trim());
	     }
	   
	     By removeProductButton = By.xpath("//tr[@id='product-1']//td[@class='cart_delete']//a");
	      public void removeProductFromCart() {
	    	  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    	  wait.until(ExpectedConditions.elementToBeClickable(removeProductButton)).click();
	      }
	      By emptyCartMessage = By.id("empty_cart");
	       public boolean isCartEmpty() {
	    	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    	  return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).isDisplayed();
	       }
	      
	      By proceedToCheckoutButton = By.cssSelector("a.check_out");
	       public void clickProceedToCheckout() {
	    	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    	   wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckoutButton)).click();
	       }
	       
	       By placeOrderButton = By.cssSelector("a[href='/payment'].check_out");
	        public void clickPlaceOrder() {
	        	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	        	wait.until(ExpectedConditions.elementToBeClickable(placeOrderButton)).click();
	        	
	        }
	       
	        By nameOnCard = By.name("name_on_card");
	         public void enterNameOnCard (String name) {
	        	 driver.findElement(nameOnCard).sendKeys(name);
	         }
	         By CardNumber = By.name("card_number");
	          public void enterCardNumber(String Number) {
	        	  driver.findElement(CardNumber).sendKeys(Number);
	          }
	          By cvc = By.name("cvc");
	           public void enterCvc(String cvcNumber) {
	        	   driver.findElement(cvc).sendKeys(cvcNumber);
	           }
	           By expiryMonth = By.name("expiry_month");
	            public void enterExpiryMonth(String month) {
	            	driver.findElement(expiryMonth).sendKeys(month);
	            }
	           
	           By expiryYear =By.name("expiry_year");
	            public void enterExpiryYear(String year) {
	            	driver.findElement(expiryYear).sendKeys(year);
	            }
	           
	            By payAndConfirmButton = By.id("submit");
	             public void clickPayAndOrder() {
	            	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	            	  wait.until(ExpectedConditions.elementToBeClickable(payAndConfirmButton)).click();
	             }
	            
	            By orderPlacedMessage = By.cssSelector("[data-qa='order-placed']");
	             public boolean isOrderPlacedDisplayed() {
	            	 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	            	 return wait.until(ExpectedConditions.visibilityOfElementLocated(orderPlacedMessage)).isDisplayed();
	             }
	            
	            
	            
	    }
	  
	  
	  
	  

