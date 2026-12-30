
# Ecommerce SDET Automation Framework  

## Project Overview

This project is an Ecommerce web application automation testing framework developed using Java, Selenium WebDriver, TestNG, and Maven.

The framework follows the Page Object Model (POM) design pattern to improve code reusability, readability, and maintainability.

The project covers important ecommerce functionalities such as login, signup, product search, cart management, checkout, and order placement.

## Technologies Used

- **Programming Language:** Java 21
- **Automation Tool:** Selenium WebDriver 4.27.0
- **Testing Framework:** TestNG 7.10.2
- **Build Tool:** Maven
- **Design Pattern:** Page Object Model (POM)
- **IDE:** Eclipse
- **Version Control:** Git
- **Code Hosting:** GitHub
- **Browser:** Google Chrome

## Project Structure

```text
Ecommerce_SDET_Automation
├── src/main/java
│   ├── base
│   ├── pages
│   │   ├── HomePage.java
│   │   ├── LoginPage.java
│   │   └── ProductsPage.java
│   └── utilities
├── src/test/java
│   ├── base
│   │   └── BaseClass.java
│   ├── tests
│   │   └── LaunchBrowserTest.java
│   └── utilities
├── screenshots
├── pom.xml
├── .gitignore
└── README.md
```

## Test Scenarios Covered

### 1. Login and Signup
- Verify valid login
- Verify invalid login
- Verify logout
- Verify new user signup
- Verify account creation

### 2. Products
- Verify Products page navigation
- Verify product listing
- Verify product search
- Verify product details

### 3. Shopping Cart
- Verify adding products to cart
- Verify product details in cart
- Verify cart quantity
- Verify product price
- Verify removing products from cart

### 4. Checkout and Order
- Verify checkout process
- Verify order placement
- Verify order confirmation message

## How to Run the Tests

### Prerequisites
- Java JDK 21
- Eclipse IDE
- Google Chrome
- Maven
- Git

### Execution using Eclipse

1. Clone or import the project into Eclipse.
2. Update Maven dependencies.
3. Open `LaunchBrowserTest.java`.
4. Right-click the test class.
5. Select Run As → TestNG Test.
6. Check the execution results in the TestNG Results tab.

### Execution using Maven

Run the following command from the project directory:

```bash
mvn clean test
```

## Test Results

TestNG is used to execute test cases and display passed, failed, and skipped results.

## GitHub Repository

[View Ecommerce SDET Automation Framework](https://github.com/kiranteja112-bot/Ecommerce_SDET_Automation)
