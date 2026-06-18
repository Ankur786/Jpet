package sauceDemoPracticePages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class logOutBtn {
    WebDriver driver;

    // targeting logout button now
    By logoutBtn = By.id("logout_sidebar_link");
    public logOutBtn(WebDriver driver) {
        this.driver = driver;
    }
    public WebElement logoutBtn(){
        return driver.findElement(logoutBtn);
    }
}
