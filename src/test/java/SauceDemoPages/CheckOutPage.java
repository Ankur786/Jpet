package SauceDemoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckOutPage {
    WebDriver driver;

    By firstName = By.name("firstName");
    By lastName = By.name("lastName");
    By zipCode = By.id("postal-code");
    By continueBtn = By.name("continue");

    public CheckOutPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getFirstName() {
        return driver.findElement(firstName);
    }

    public WebElement getLastName(){
        return driver.findElement(lastName);
    }

    public WebElement getZipCode(){
        return driver.findElement(zipCode);
    }

    public WebElement Continue(){
        return driver.findElement(continueBtn);
    }
}
