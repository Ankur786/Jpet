package sauceDemoPracticePages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SideNavbar {
    WebDriver driver;

    // Identify Hamburger button
    By hamburger = By.id("react-burger-menu-btn");

    public SideNavbar(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement hamburger(){
        return driver.findElement(hamburger);
    }
}
