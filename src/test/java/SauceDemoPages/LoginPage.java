package SauceDemoPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    By userName = By.id("user-name");
    By password = By.id("password");

    public WebElement userName(){
        return driver.findElement(userName);
    }

    public WebElement password(){
        return driver.findElement(this.password);
    }
}
