package org.example;

import Utils.baseClass;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class MouseHover extends baseClass {

    public static void main(String[] args) throws InterruptedException {

        invokeBrowser("edge");
        driver.manage().window().maximize();

        // ✅ FIXED URL
        driver.navigate().to("https://demoqa.com/tool-tips");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ✅ Wait button
        WebElement button = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("toolTipButton"))
        );

        // ✅ Hover properly
        Actions act = new Actions(driver);
        act.moveToElement(button).build().perform();

        // ✅ Small wait (let tooltip load)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {}

        // ✅ Wait for tooltip
        WebElement tooltip = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.className("tooltip-inner"))
        );

        String toolTipText = tooltip.getText();
        System.out.println("Tooltip Text: " + toolTipText);

        if (toolTipText.equals("You hovered over the Button")) {
            System.out.println("✅ Tooltip verified");
        } else {
            System.out.println("❌ Tooltip verification failed");
        }

        closeBrowser();
    }
}