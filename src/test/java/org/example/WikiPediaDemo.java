package org.example;

import Utils.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.List;

public class WikiPediaDemo extends baseClass {
    public static void main(String[] args) throws InterruptedException {
        try {
            invokeBrowser("chrome");
            driver.navigate().to("https://www.wikipedia.org/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            List<WebElement> NavLinks = driver.findElements(By.xpath("//a[contains(@class,'link-box')]"));


            System.out.println("---- ALL NAV LINKS ----");
            for (WebElement link : NavLinks) {
                String text = link.getText().trim();
                if (!text.isEmpty()) {
                    System.out.println(text);
                    System.out.println("-------------");
                }
            }

            // Click English separately
            for (WebElement link : NavLinks) {
                if (link.getText().contains("English")) {
                    wait.until(ExpectedConditions.elementToBeClickable(link)).click();
                    System.out.println("✅ English Link clicked...");
                    screenShot();
                    System.out.println("✅ Screenshots done...");
                    break;
                }
            }
        }
        catch (Exception e){
            System.out.println("Did not click on English link");
            closeBrowser();
        }
        finally {
            System.out.println("Finally we are out to try/catch ...");
            closeBrowser();
        }
    }
}
