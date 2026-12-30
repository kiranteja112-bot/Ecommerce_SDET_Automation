
package tests;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.ProductsPage;
import utilities.ScreenshotListener;

@Listeners(ScreenshotListener.class)
public class LaunchBrowserTest extends BaseClass {

    @Test (enabled=false)
    public void verifyHomePageLogo() {

        HomePage home = new HomePage(driver);

        boolean logoStatus = home.isLogoDisplayed();

        System.out.println("Home Page Logo Displayed: " + logoStatus);

        Assert.assertTrue(logoStatus, "Home page logo is not displayed");

    }
    @Test (enabled =false)
     public void VerifyLogin() {
     LoginPage login = new LoginPage(driver);
     driver.get("https://automationexercise.com/login");

     login.enterEmail("teja500@gmail.com");
     login.enterPassword("teja500@");
     login.clickLogin();

     boolean status = login.isLoggedIn();
     System.out.println("Login successful :" + status);
     Assert.assertTrue(status, "Login failed");
     
    }
     @Test (enabled =false)
     public void VerifyLogout() {
    	 driver.get("https://automationexercise.com/login");
     LoginPage login = new LoginPage(driver);
     
     login.enterEmail("teja500@gmail.com");
     login.enterPassword("teja500@");
     login.clickLogin();
     
     login.clickLogout();
     System.out.println("Logged out successfully");
     }
     @Test (enabled =false)
      public void VerifyInvalidLogin() {
    	 driver.get("https://automationexercise.com/login");
    	 LoginPage login = new LoginPage(driver);
    	 
    	 login.enterEmail("Wrong@123gmail.com");
    	 login.enterPassword("werong@password");
    	 login.clickLogin();
    	 
    	 String errorMessage = login.getLoginErroMessage();
    	 System.out.println("Error message " + errorMessage);
    	 Assert.assertTrue(errorMessage.contains("Your email or password is incorrect!"),"invalid login error message was not displayed");
    	 
     }
     
     @Test (enabled=false)
      public void VerifySignup() {
    	 driver.get("https://automationexercise.com/login");
    	 LoginPage login = new LoginPage(driver);
    	 login.enterSignupName("TejaTest");
    	 login.enterSignupEmail("kt10000@gmail.com");
    	 login.clickSignUp();
    	 
    	 login.selectDay("10");
    	 login.selectMonth("May");
    	 login.selectYear("1998");
    	 
    	 
    	 
     }
     @Test (enabled=false)
      public void VerifyAccountInfo() {
    	 driver.get("https://automationexercise.com/login");
    	 LoginPage login = new LoginPage(driver);
    	 login.enterSignupName("TejaTest");
    	 login.enterSignupEmail("eja_test_20261229@gmail.com");
    	 login.clickSignUp();
    	 
    	 boolean status = login.isAccountInfoHeadingDisplayed();
    	 System.out.println("Account page is Displayed : " + status);
    	 Assert.assertTrue(status, "...........Account page was not displayed..........");
    	 
    	 
     }
     @Test
      public void VerifyCompleteSignUP() throws InterruptedException {
    	 driver.get("https://automationexercise.com/login");
    	 LoginPage login = new LoginPage (driver);
    	 login.enterSignupName("TejaTest");
    	 login.enterSignupEmail("john.1999999@gmail.com");
    	 login.clickSignUp();
    	 
    	 login.selectTitleMr();
    	 
    	 login.enterAccountPassword("teja123400@");
    	 
    	 login.selectDay("10");
    	 
    	 login.selectMonth("May");
    	 
    	 login.selectYear("1998");
    	 
    	 login.selectNewsletter();
    	 
    	 login.selectoffersCheckbox();
    	 
    	 login.enterFirstName("Teja");
    	 
    	 login.enterLastName("Test");
    	 
    	 login.enterCompany("ABC Company");
    	 
    	 login.enterAddress("Hyderabad");
    	 
    	 login.selectCountry("India");
    	 
    	 login.enterState("Telangana");
    	 
    	 login.enterCity("Hyderabad");
    	 
    	 login.enterZipcode("500060");
    	 
    	 login.enterMobile("9123456789");
    	 
    	 login.clickCreateAccountButton();
    	 
    	
    	 
    	 boolean accountCreated = login.isAccountCreated();
    	 System.out.println("Account created status :" + accountCreated);
    	 Assert.assertTrue(accountCreated, "........Account creation failed........");
    	 
    	 login.clickContinue();
    	 boolean loginStatus = login.isLoggedIn();
    	 System.out.println("login status is :" + loginStatus);
    	 Assert.assertTrue(loginStatus, ".......Login was faileld.....");
    	 
     }
     @Test
      public void VerifyProductsPage() {
    	 ProductsPage products = new ProductsPage(driver);
    	 products.clickProducts();
    	 Assert.assertTrue(driver.getCurrentUrl().contains("/products"), "products page was not opened");
    	 
    	 int count = products.getProductCount();
    	 System.out.println("Total Products displayed :" + count);
    	 Assert.assertTrue(count>0, "No products are displayed on the products page");
    	 
     } 
    	@Test
    	 public void VerifyProductSearch() {
    	    driver.get("https://automationexercise.com/products");
           ProductsPage products = new ProductsPage(driver);
           products.enterProductName("Blue Top");
           
           products.clickSearch();
           
        boolean status =   products.isProductDisplayed();
        System.out.println("Products heading is displayed :" + status);
        Assert.assertTrue(status, "products heading is not displayed");
           
        	   
       boolean productStatus = products.isSearchedProductDisplayed();
       System.out.println("Blue Top is product Displayed :" + productStatus);
        Assert.assertTrue(productStatus,"Blue Top was not Displayed");
       	
    	}
         @Test
          public void VerifyViewProduct() {
        	    driver.get("https://automationexercise.com/products");
                ProductsPage products = new ProductsPage(driver);
        	    products.clickProductLink();
        	    
        	 boolean status =   products.isProductsDisplayed();
        	 System.out.println("Products details are displayed :" + status);
        	 Assert.assertTrue(status,"Products details are not showing");
    	    
         }
         @Test
         public void VerifyAddToCart() {

             driver.get("https://automationexercise.com/product_details/1");

             ProductsPage products = new ProductsPage(driver);

             products.clickAddToCart();

             products.clickViewCart();
         }
         
         @Test
          public void VerifyProductInCart() {
        	    driver.get("https://automationexercise.com/product_details/1");
        	    
        	    ProductsPage products = new ProductsPage(driver);
        	    
        	    products.clickAddToCart();
        	    products.clickViewCart();
        	    
        	  boolean status =   products.isCartProductDisplayed();
        	  System.out.println("Cart product is displayed :" + status);
        	  Assert.assertTrue(status, "Cart product is not Displayed");

         }
         
         @Test
          public void VerifyProductQuanityInCart() {
        	 ProductsPage products = new ProductsPage(driver);
        	 products.clickProducts();
        	  products.enterProductName("Blue Top");
        	  products.clickSearch();
        	  products.clickProductLink();
        	  products.clickAddToCart();
      	    products.clickViewCart();
      	  int actualQuantity =   products.getProductQuantity();
      	 Assert.assertEquals(actualQuantity,1);
         }
         @Test
          public void VerifyProductPriceInCart() {
        	  ProductsPage products = new ProductsPage(driver);
        	  products.clickProducts();
        	  products.enterProductName("Blue Top");
        	  products.clickSearch();
        	  products.clickProductLink();
        	  products.clickAddToCart();
      	    products.clickViewCart();
        int actualPrice = 	 products.getCartProductPrice();
        Assert.assertEquals(actualPrice, 500);
        	 
        	 
         }
         @Test
          public void VerifyRemoveProductFromCart() {
       	  ProductsPage products = new ProductsPage(driver);
       	  products.clickProducts();
       	  products.enterProductName("Blue Top");
       	  products.clickSearch();
       	  products.clickProductLink();
       	  products.clickAddToCart();
     	    products.clickViewCart();
     	   products.removeProductFromCart();
     	 Assert.assertTrue(products.isCartEmpty());
        	 
  }
    @Test
     public void VerifyCheckoutProcess() {
                LoginPage login = new LoginPage(driver);
         	  ProductsPage products = new ProductsPage(driver);
         	  
         	 login.enterEmail("teja500@gmail.com");
        	 login.enterPassword("teja500@");
        	 login.clickLogin();
        	 
        	 
         	  products.clickProducts();
         	  products.enterProductName("Blue Top");
         	  products.clickSearch();
         	  products.clickProductLink();
         	  products.clickAddToCart();
       	    products.clickViewCart();
       	    products.clickProceedToCheckout();
       	 
       	    Assert.assertTrue(driver.getCurrentUrl().contains("checkout"));
       	 products.clickPlaceOrder();
    }
         
    @Test
    public void VerifyOrderPlacement() {
               LoginPage login = new LoginPage(driver);
        	  ProductsPage products = new ProductsPage(driver);
        	  
        	 login.enterEmail("teja500@gmail.com");
       	 login.enterPassword("teja500@");
       	 login.clickLogin();
       	 
       	 
        	  products.clickProducts();
        	  products.enterProductName("Blue Top");
        	  products.clickSearch();
        	  products.clickProductLink();
        	  products.clickAddToCart();
      	    products.clickViewCart();
      	    products.clickProceedToCheckout();
      	  products.clickPlaceOrder();
        
           products.enterNameOnCard("John smith");
           products.enterCardNumber("12345678");
           products.enterCvc("887");
           products.enterExpiryMonth("June");
           products.enterExpiryYear("1997");
           products.clickPayAndOrder();
         Assert.assertTrue(products.isOrderPlacedDisplayed());
    }
         
         @Test
         public void verifyScreenshotCapture() {

             Assert.fail("Intentional failure to test screenshot capture");

         
         
      
 
}   }
