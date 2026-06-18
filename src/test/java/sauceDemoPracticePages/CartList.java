package sauceDemoPracticePages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartList {
    WebDriver driver;

    public CartList(WebDriver driver) {
        this.driver = driver;
    }
    public void checkOut(WebDriver driver){
        this.driver = driver;
    }

    // Targeting shopping Cart Link
    public WebElement shoppingCartLink(){
        return driver.findElement(By.className("shopping_cart_link"));
    }

    // Targeting Checkout button and Continue Shopping link
    public WebElement checkOut(){
        return driver.findElement(By.name("checkout"));
    }
}
