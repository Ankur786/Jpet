package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test1 {
    public static void main(String[] args) throws InterruptedException {

        // Launch Chrome Browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser window
        driver.manage().window().maximize();
        System.out.println("Browser Maximized");

        // Open Google website
        driver.navigate().to("https://www.google.com");
        System.out.println("Navigated to Google");

        // Wait for 2 seconds
        Thread.sleep(2000);

        // Locate search box using name locator (q)
        WebElement search = driver.findElement(By.name("q"));

        // Type 'selenium' into search box
        search.sendKeys("selenium");
        System.out.println("Searching for Selenium");

        // Wait for 2 seconds
        Thread.sleep(2000);

        // Navigate to another website
        driver.navigate().to("https://rahulshettyacademy.com/AutomationPractice/");
        System.out.println("Navigated to Automation Practice Page");

        Thread.sleep(2000);

        // Go back to previous page (Google)
        driver.navigate().back();
        System.out.println("Navigated Back to Google");

        Thread.sleep(2000);

        // Go forward again
        driver.navigate().forward();
        System.out.println("Navigated Forward to Practice Page");

        Thread.sleep(2000);

        // Minimize the browser window
        driver.manage().window().minimize();
        System.out.println("Browser Minimized");

        // Optional: Close the browser
        // driver.quit();
    }
}