package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.IOException;
import java.time.Duration;
import static Utils.baseClass.*;

public  class LoginCheck{

    public static void main(String[] args) throws InterruptedException, IOException {
        invokeBrowser("edge");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Correct credentials Hardcoded (Saucedemo)
        String username = "Admin";
        String password = "admin123";

        // Correct locators
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
        screenShot();
        System.out.println("UserId and Password is inserted...");

        // Click login button and then take the screenshot
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
        Thread.sleep(2000);
        screenShot();
        System.out.println("Login button is clicked...");

        // wait for clicking the Burger Menu
        wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn"))).click();
//        Thread.sleep(2000);
        System.out.println("React-Burger-Menu-Btn is clicked...");

        // Click the Logout Button and then take screenshot
        wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link"))).click();
//        Thread.sleep(2000);
        screenShot();
        System.out.println("Logout button is clicked...");

        // Now Closing the Browser
        closeBrowser();
        System.out.println("Now browser is closed...");
    }
}