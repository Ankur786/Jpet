package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import Utils.baseClass;

public class ScrollDownDemo extends baseClass{

    public static void main(String[] args) throws InterruptedException {
        // TODO Auto-generated method stub
        invokeBrowser("edge");
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        JavascriptExecutor js = (JavascriptExecutor)driver;

        //scroll down by pixels - 2000
        js.executeScript("window.scrollBy(0,2000)");
        System.out.println("Scrolled down");
        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("REST")).click();
    }
}
