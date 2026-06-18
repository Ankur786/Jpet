package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikiPediaFooter {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://www.wikipedia.org/");
        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//footer//a")));
        System.out.println("All the Footer Links:- ");
        List<WebElement> footerLinks = driver.findElements(By.xpath("//footer//a"));
        for(WebElement link: footerLinks){
            String text = link.getText();
            System.out.println("Text: " + text);
            System.out.println("------------------------");

        }
//        Thread.sleep(2000);
//        driver.quit();
    }
}
