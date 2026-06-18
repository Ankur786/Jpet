package org.example;
import Utils.baseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.IOException;
import java.time.Duration;

public class toolTipConcept extends baseClass {
    public static void main(String[] args) throws InterruptedException, IOException {
        //Q3 Tooltip concept
        invokeBrowser("chrome");
        driver.manage().window().maximize();
        // open url
        driver.get("https://jqueryui.com/tooltip/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement frame = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("demo-frame")));

        // we are scrolling page little bit to capture screenshot
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,300)");
        System.out.println("Scrolling down");
        Thread.sleep(2000);

        // switching from main frame to iframe where we have to use tooltip
        driver.switchTo().frame(frame);

        WebElement inputBox = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("age")));
        // Hover using Actions
        Actions act = new Actions(driver);
        act.moveToElement(inputBox).perform();
        // getting tooltip
        WebElement toolTip = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("ui-tooltip")));
        String toolTipText = toolTip.getText();
        System.out.println("Tootltip text: " + toolTipText);

        // Validation
        if(toolTipText.contains("age")){
            System.out.println("Tooltip verified");
            screenShot();
        }
        else{
            System.out.println("Tooltip not verified");
        }
        Thread.sleep(2000);
        driver.switchTo().defaultContent();
//        closeBrowser();
    }
}
