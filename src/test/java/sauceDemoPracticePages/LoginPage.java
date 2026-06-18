package sauceDemoPracticePages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LoginPage {
    WebDriver driver;
    //Login page - object
    By userName = By.name("user-name");
    By password = By.name("password");
    By login = By.id("login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    //Methods
    public void userName(String name) {
        //Identify and pass the value
        driver.findElement(userName).sendKeys(name);
    }

    public void password(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void submit() {
        driver.findElement(login).click();
    }


}