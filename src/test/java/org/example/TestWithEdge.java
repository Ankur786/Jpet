package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class TestWithEdge {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new EdgeDriver();


        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com");

        Thread.sleep(2000);

        WebElement search = driver.findElement(By.name("q"));
        search.sendKeys("Google");
        System.out.println("Typed Google is there...");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']//li")));

        List<WebElement> searchSuggestion = driver.findElements(By.xpath("//ul[@role='listbox']//li"));
        System.out.println("All Suggestions are: " + searchSuggestion);
        for(WebElement i : searchSuggestion){
            String texts = i.getText();
            System.out.println(texts);

        }
    }
}
