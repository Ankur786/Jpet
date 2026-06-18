package SauceDemoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddToCartButton {
    WebDriver driver;

    public AddToCartButton(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement addToCart (String ProudctName){
        return driver.findElement(By.id("add-to-cart-"+ProudctName));
    }
}
