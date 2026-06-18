package stepDef;

import SauceDemoPages.LogoutButton;
import Utils.baseClass;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import sauceDemoPracticePages.*;

public class sauceDemoPractice extends baseClass {

    LoginPage lp;
    addToCartBtn atcb;
    CartList cl;
    SideNavbar sn;
    logOutBtn lob;

    // LOGIN PAGE
    @Given("User is on SauceDemo Login page")
    public void loginPage(){
        Browser("chrome");
        driver.get("https://www.saucedemo.com/");
        System.out.println("Opened SauceDemo Login Page");
    }

    // ENTER CREDENTIALS
    @When("User enters username as {string} and {string}")
    public void loginCredentials(String name, String password){
        lp = new LoginPage(driver);
        lp.userName(name);
        lp.password(password);
        System.out.println("Entered username and password");
    }

    // CLICK LOGIN
    @And("Click login button")
    public void loginBtn(){
        lp.submit();
        System.out.println("Clicked Login Button");
    }

    // LOGIN VALIDATION
    @Then("User should be logged in")
    public void dashboard() throws InterruptedException {
        String expectedURL = "inventory";
        boolean isLoggedIn = driver.getCurrentUrl().contains(expectedURL);

        Assert.assertTrue(isLoggedIn);
        System.out.println(" Login Successful");
        Thread.sleep(2000);
    }

    // ADD TO CART Button
    @And("User adds products to cart")
    public void addProducts() throws InterruptedException {
        atcb = new addToCartBtn(driver);

        atcb.addToCart("sauce-labs-backpack").click();
        atcb.addToCart("sauce-labs-bolt-t-shirt").click();

        Thread.sleep(2000);
        System.out.println(" Products added to cart");
    }

    // Cart button clicking
    @And("User clicks on cart")
    public void openCart() throws InterruptedException {
        cl = new CartList(driver);
        cl.shoppingCartLink().click();

        Thread.sleep(2000);
        System.out.println(" Opened Cart Page");
    }

    // SideNavbar opening
    @And("User opens side menu")
    public void openMenu() throws InterruptedException {
        sn = new SideNavbar(driver);
        sn.hamburger().click();

        Thread.sleep(2000);
        System.out.println(" Opened Side Menu");
    }

    // Logout Button
    @And("User clicks logout")
    public void logout(){
        lob = new logOutBtn(driver);
        lob.logoutBtn();
        System.out.println(" Logged out");
    }

    // FINAL VALIDATION
    @Then("User should be on login page")
    public void backToLogin(){
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo"));
        System.out.println("Back to Login Page");

        driver.quit();
    }
}