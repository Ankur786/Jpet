package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class NewTest {

    public static void main(String[] args) throws InterruptedException {
        // ✅ Step 1: Launch Chrome Browser
        WebDriver driver = new ChromeDriver();

        // ✅ Step 2: Maximize the browser window
        driver.manage().window().maximize();

        // ✅ Step 3: Open Google using navigate()
        driver.navigate().to("https://www.google.com");

        // ✅ Optional wait (just for visibility - not recommended in real projects)
        Thread.sleep(2000);

        // ✅ Step 4: Locate search box and enter text
        WebElement search = driver.findElement(By.name("q"));
        search.sendKeys("Practice Page");

        // ✅ Step 5: Apply Explicit Wait (best practice 🔥)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        // ✅ Wait until suggestions list becomes visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[@role='listbox']//li")
        ));

        // ✅ Step 6: Fetch all suggestions into a List
        List<WebElement> suggestions = driver.findElements(
                By.xpath("//ul[@role='listbox']//li")
        );

        // ✅ Step 7: Print all suggestions in console
        System.out.println("All Suggestions:");
        for (WebElement ops : suggestions) {
            String text = ops.getText();
            System.out.println(text);
        }

        // ✅ Step 8: Access specific suggestion (6th element → index 5)
        if (suggestions.size() >= 2) {
            String text = suggestions.get(1).getText();
            System.out.println("The size of Suggestion section is: "+suggestions.size());
            System.out.println("The Suggestion is: " + text);
            suggestions.get(1).click();
        } else {
            System.out.println("Less than 5 suggestions available.");
        }

        // ✅ Optional wait to observe result
//        Thread.sleep(4000);

        // ✅ Step 9: Close the browser
//        driver.quit();
    }
}