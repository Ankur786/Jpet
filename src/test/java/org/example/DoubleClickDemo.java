package org.example;
import java.io.IOException;
import java.time.Duration;

import Utils.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DoubleClickDemo extends baseClass {

    public static void main(String[] args) throws InterruptedException, IOException {
        // TODO Auto-generated method stub
        invokeBrowser("chrome");
        driver.get("https://demoqa.com/buttons");
        Actions act = new Actions(driver);
        Thread.sleep(2000);
        WebElement btnElmt = driver.findElement(By.id("doubleClickBtn"));
        act.doubleClick(btnElmt).perform();
        Thread.sleep(2000);
        screenShot();

        WebElement btnRightClick = driver.findElement(By.id("rightClickBtn"));
        act.contextClick(btnRightClick).perform();
        screenShot();

        Thread.sleep(2000);

//        WebElement btnClick = driver.findElement(By.id("3nUZM"));
//        act.contextClick(btnClick).perform();
//        screenShot();

        //drag and drop demo
        driver.get("https://jqueryui.com/droppable/");
//      Step 1: Switch to iframe
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));
//      Step 2: Locate elements
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));
//      Step 3: Create Actions object
        Actions act1 = new Actions(driver);
//      Step 4: Perform Drag & Drop
        act1.clickAndHold(source).moveToElement(target).release().perform();

//        This is for Closing the browser
//        closeBrowser();
    }

}